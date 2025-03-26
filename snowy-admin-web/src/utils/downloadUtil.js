/**
 *  Copyright [2022] [https://www.xiaonuo.vip]
 *	Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *	1.请不要删除和修改根目录下的LICENSE文件。
 *	2.请不要删除和修改Snowy源码头部的版权声明。
 *	3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 *	4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 *	5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 *	6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
import { message } from 'ant-design-vue'

export default {
	/**
	 * 处理并下载响应内容
	 * @param {Object} res - 响应对象，包含data和headers
	 * @param {string} [defaultFileName='download'] - 默认文件名
	 */
	resultDownload(res, defaultFileName = 'download') {
		if (!res || !res.data) {
			message.error('下载失败：响应数据为空')
			return
		}

		try {
			// 检查是否为错误响应（JSON格式）
			if (res.data.type === 'application/json') {
				const reader = new FileReader()
				reader.onload = () => {
					try {
						const result = JSON.parse(reader.result)
						message.error(result.msg || '下载失败')
					} catch (e) {
						message.error('解析错误信息失败')
					}
				}
				reader.onerror = () => message.error('读取错误信息失败')
				reader.readAsText(res.data)
				return
			}

			// 创建下载的Blob对象
			const blob = new Blob([res.data], { type: res.headers?.['content-type'] || 'application/octet-stream' })

			// 从响应头中提取文件名
			let filename = defaultFileName
			const contentDisposition = res.headers?.['content-disposition']
			if (contentDisposition) {
				// 支持更多文件名格式，包括带引号的情况
				const filenameRegex = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/i
				const matches = filenameRegex.exec(contentDisposition)
				if (matches && matches[1]) {
					filename = matches[1].replace(/['"]/g, '')
					filename = decodeURIComponent(filename)
				}
			}

			// 使用URL.createObjectURL创建Blob URL
			const blobUrl = URL.createObjectURL(blob)

			// 创建并点击下载链接
			const link = document.createElement('a')
			link.style.display = 'none'
			link.href = blobUrl
			link.download = filename

			// 添加到DOM、触发点击并清理
			document.body.appendChild(link)
			link.click()

			// 使用setTimeout确保下载开始后再清理
			setTimeout(() => {
				document.body.removeChild(link)
				URL.revokeObjectURL(blobUrl)
			}, 100)
		} catch (error) {
			message.error('下载文件失败，请稍后重试')
		}
	}
}
