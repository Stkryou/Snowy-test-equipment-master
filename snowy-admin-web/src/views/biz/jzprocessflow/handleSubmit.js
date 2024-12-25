export function handleSubmitInfo() {
    let that = this
    
    
    let data = this.graph.toJSON().cells
    
    let startNum = 0 //开始个数
    let endNum = 0 //结束个数
    let startId = '' //开始节点信息
    let endtId = '' //结束节点信息
    let edgesInfo = [] //连接边的node信息({source:xx:target:xx})
    let edgeInfo = [] //连接边的node信息(数组)
    let nodesId = [] //node信息{id:xx}
    let nodeId = [] //node信息(数组)
    let edgeInfoByFilter = [] //node信息
    let newData = [] //新数据
    let nodeInfoBysort = [] //根据顺序排序的节点ID
    const {
        form: { validateFields },
    } = this
    if (data) {
        data.map((item) => {
            if (item.shape == 'flow-chart-rect') {
                nodesId.push({ id: item.id, targetNum: 0, sourceNum: 0 })
                if (item.attrs.text.textWrap.text == '开始') {
                    startNum++
                    startId = item.id
                }
                if (item.attrs.text.textWrap.text == '结束') {
                    endNum++
                    endtId = item.id
                }
            }
            if (item.shape == 'edge') {
                // debugger
                edgesInfo.push({ source: item.source.cell, target: item.target.cell })
            } else {
                newData.push({ id: item.id, name: item.attrs.text.textWrap.text })
            }
        })
    }
    if (startNum > 1) {
        this.$message.error('只能有一个开始')
    }
    if (startNum == 0) {
        this.$message.error('需要一个开始节点')
    }
    if (endNum > 1) {
        this.$message.error('只能有一个结束')
    }
    if (endNum == 0) {
        this.$message.error('需要一个结束节点')
    }
    if (edgesInfo) {
        let starEdgeNum = '0' //开始的边
        let endEdgeNum = '0' //结束的边
        edgesInfo.find((item) => {
            if (item.target == startId) {
                this.$message.error('开始项的箭头方向有误')
            }
            if (item.source === endtId) {
                this.$message.error('结束项的箭头方向有误')
            }
        })
        edgesInfo.map((item) => {
            edgeInfo.push(item.source, item.target)
            if (startId == item.source) {
                starEdgeNum++
            }
            if (endtId === item.target) {
                endEdgeNum++
            }
        })
        if (starEdgeNum > 1) {
            this.$message.error('开始节点只有一条边')
        }
        if (endEdgeNum > 1) {
            this.$message.error('结束节点只有一条边')
        }
    } else {
        this.$message.error('需要连接线构成完整的流程图')
    }
    for (let node of nodesId) {
        edgesInfo.map((item) => {
            if (node.id === item.source) {
                node.sourceNum++
            }
            if (node.id === item.target) {
                node.targetNum++
            }
        })
    }
    nodesId.map((item) => {
        nodeId.push(item.id)
        if (item.id !== startId || item.id !== endtId) {
            if (item.sourceNum > 1) {
                this.$message.error('每个节点只有一个起点')
            }
            if (item.targetNum > 1) {
                this.$message.error('每个节点只有一个终点')
            }
        }
    })
    edgeInfoByFilter = edgeInfo.filter((item, index) => edgeInfo.indexOf(item) === index)
    if (!(edgeInfoByFilter.sort().toString() == nodeId.sort().toString())) {
        this.$message.error('需要连接线构成完整的流程图')
    }
    // this.destroy()
    
    // let edgeInfoNoStartEnd = JSON.parse(JSON.stringify(edgeInfoByFilter))
    // edgeInfoNoStartEnd.shift()
    // edgeInfoNoStartEnd.pop()
    // 
    // 
    const nodeRoot = this.graph.getRootNodes()[0] //根节点
    nodeInfoBysort.push(nodeRoot.id)
    if (data.length) {
        // const nodeRoot = data.filter((item) => item.isRootNode())
        const cells = this.graph.getSuccessors(nodeRoot)
        cells.map((item) => {
            nodeInfoBysort.push(item.id)
        })
    }
    if (nodeInfoBysort && nodeInfoBysort.length >= 3) {
        nodeInfoBysort.shift()
        nodeInfoBysort.pop()
    }
    let edgeInfoNoStartEndObj = []
    if (nodeInfoBysort && nodeInfoBysort.length >= 1) {
        nodeInfoBysort.map((item, index) => {
            edgeInfoNoStartEndObj.push({ id: item, processSort: index + 1 })
        })
        for (let edgeInfo of edgeInfoNoStartEndObj) {
            newData.map((item) => {
                if (edgeInfo.id === item.id) {
                    edgeInfo.name = item.name
                }
            })
        }
        for (let edgeInfo of edgeInfoNoStartEndObj) {
            that.processInfo.map((item) => {
                if (edgeInfo.name === item.processName) {
                    edgeInfo.processCode = item.processCode
                }
            })
        }
    }
    edgeInfoNoStartEndObj.forEach((item) => {
        delete item['id']
        delete item['name']
    })
    
    // 
    // for (process in this.processInfo) {
    //   data.map((item) => {
    //     if (item.shape == 'edge') {
    //     }
    //   })
    // }
    validateFields((errors, values) => {
        console
        if (!errors) {
            for (const key in values) {
                if (typeof values[key] === 'object' && values[key] != null) {
                    values[key] = JSON.stringify(values[key])
                }
            }
            jzProcessFlowAdd({
                cells: data,
                process: edgeInfoNoStartEndObj,
                flowName: values.flowName,
                comment: values.comment ? values.comment : '',
            })
                .then((res) => {
                    if (res.success) {
                        this.$message.success('新增成功')
                        this.confirmLoading = false
                        this.$emit('ok', values)
                        this.visible = false
                        this.form.resetFields()
                        this.destroy()
                    } else {
                        this.$message.error(res.message)
                    }
                })
                .finally((err) => {
                    this.confirmLoading = false
                })
        } else {
            this.confirmLoading = false
        }
    })
}