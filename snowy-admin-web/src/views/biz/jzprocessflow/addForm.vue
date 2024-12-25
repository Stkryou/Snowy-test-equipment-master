<template>
  <!-- 新增工艺 -->
  <a-modal
    title="新增工艺流程"
    class="flow-model"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleSubmit"
    @cancel="handleCancel"
  >
    <div class="flow-content">
      <a-spin :spinning="confirmLoading" class="flow-info">
        <a-form :form="form">
          <a-form-item label="工艺名称" has-feedback class="comment-margin">
            <a-input
              placeholder="请输入工艺名称"
              v-decorator="['flowName', { rules: [{ required: true, message: '请输入工艺名称！' }] }]"
            />
          </a-form-item>

          <a-form-item label="备注" has-feedback class="comment-margin">
            <a-textarea
              placeholder="请输入备注"
              v-decorator="['comment', { rules: [{ required: false }] }]"
              :auto-size="{ minRows: 3, maxRows: 5 }"
            />
          </a-form-item>
        </a-form>
      </a-spin>
      <div id="app-stencil" ref="stencilContainer"></div>
      <div id="app-content" ref="container"></div>
    </div>
    <!-- 节点/线邮件操作栏 -->
    <div class="toolBar" :style="nodeStyle" v-show="nodeIsShow">
      <div class="delete del" @click="nodeClick">删除</div>
    </div>
  </a-modal>
  <!-- //新增工艺 -->
</template>

<script>
import { Graph, Shape, Addon, FunctionExt } from '@antv/x6'
import './flow/graph/shape'
import { jzProcessList } from '@/api/modular/main/jzprocess/jzProcessManage'
import { jzProcessFlowAdd } from '@/api/modular/main/jzprocessflow/jzProcessFlowManage'
export default {
  components: {
    // ConfigPanel,
  },
  data() {
    return {
      labelCol: {
        xs: { span: 12 },
        sm: { span: 6 },
      },
      wrapperCol: {
        xs: { span: 24 },
        sm: { span: 16 },
      },
      visible: false,
      confirmLoading: false,
      form: this.$form.createForm(this),
      visible: false,
      isReady: false,
      confirmLoading: false,
      graph: null,
      processInfo: null, //工序信息
      selectIsShow: false, //是否选中
      nodeIsShow: false, //节点/线操作
      nodeStyle: {
        left: '0px',
        top: '0px',
      },
      style: {
        left: '0px',
        top: '0px',
      },
    }
  },
  created() {
    this.getProcessInFo()
  },
  methods: {
    // 初始化方法
    add(record) {
      // this.visible = true
      this.showDrawer()
    },
    showDrawer() {
      setTimeout(() => {
        this.init()
      }, 100)

      this.visible = true
    },
    getProcessInFo() {
      jzProcessList()
        .then((res) => {
          if (res.success && res.data && res.data != []) {
            this.processInfo = res.data
          }
        })
        .finally((err) => {})
    },
    handleSubmit() {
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
        return
      }
      if (startNum == 0) {
        this.$message.error('需要一个开始节点')
        return
      }
      if (endNum > 1) {
        this.$message.error('只能有一个结束')
        return
      }

      if (endNum == 0) {
        this.$message.error('需要一个结束节点')
        return
      }
      if (edgesInfo) {
        let starEdgeNum = '0' //开始的边
        let endEdgeNum = '0' //结束的边
        edgesInfo.find((item) => {
          if (item.target == startId) {
            this.$message.error('开始项的箭头方向有误')
            return
          }
          if (item.source === endtId) {
            this.$message.error('结束项的箭头方向有误')
            return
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
          return
        }
        if (endEdgeNum > 1) {
          this.$message.error('结束节点只有一条边')
          return
        }
      } else {
        this.$message.error('需要连接线构成完整的流程图')
        return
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
            return
          }
          if (item.targetNum > 1) {
            this.$message.error('每个节点只有一个终点')
            return
          }
        }
      })
      edgeInfoByFilter = edgeInfo.filter((item, index) => edgeInfo.indexOf(item) === index)
      if (!(edgeInfoByFilter.sort().toString() == nodeId.sort().toString())) {
        this.$message.error('需要连接线构成完整的流程图')
        return
      }
      // this.destroy()

      // let edgeInfoNoStartEnd = JSON.parse(JSON.stringify(edgeInfoByFilter))
      // edgeInfoNoStartEnd.shift()
      // edgeInfoNoStartEnd.pop()
      //
      //

      const nodeRoot = this.graph.getRootNodes()[0] //根节点
      if (nodeRoot) {
        nodeInfoBysort.push(nodeRoot.id)
      }

      if (data.length && nodeRoot) {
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
            id: values.id,
            flowId: values.flowId,
            comment: values.comment ? values.comment : '',
          })
            .then((res) => {
              if (res.success) {
                this.$message.success('修改成功')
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
    },
    handleCancel() {
      this.visible = false
      this.form.resetFields()
      this.destroy()
    },
    //获取工序信息
    getProcessInFo() {
      jzProcessList()
        .then((res) => {
          if (res.success && res.data && res.data != []) {
            this.processInfo = res.data
          }
        })
        .finally((err) => {})
    },
    // 初始化
    init() {
      const graph = new Graph({
        container: this.$refs.container,
        grid: true,
        snapline: {
          enabled: true,
          sharp: true,
        },
        // scroller: {
        //   enabled: true,
        //   pageVisible: false,
        //   pageBreak: false,
        //   pannable: false,
        // },
        selecting: {
          enabled: true,
          multiple: true,
          rubberband: true,
          movable: true,
          showNodeSelectionBox: true,
        },
        mousewheel: {
          enabled: true,
          modifiers: ['ctrl', 'meta'],
          minScale: 0.5,
          maxScale: 2,
        },
        translating: {
          restrict: true,
        },
        connecting: {
          anchor: 'center',
          connectionPoint: 'anchor',
          allowBlank: false,
          highlight: true,
          snap: true,
          createEdge() {
            return new Shape.Edge({
              attrs: {
                line: {
                  stroke: '#5F95FF',
                  strokeWidth: 1,
                  targetMarker: {
                    name: 'classic',
                    size: 8,
                  },
                },
              },
              router: {
                name: 'manhattan',
              },
              zIndex: 0,
            })
          },
          validateConnection({ sourceView, targetView, sourceMagnet, targetMagnet }) {
            if (sourceView === targetView) {
              return false
            }
            if (!sourceMagnet) {
              return false
            }
            if (!targetMagnet) {
              return false
            }
            return true
          },
        },
        highlighting: {
          magnetAvailable: {
            name: 'stroke',
            args: {
              padding: 4,
              attrs: {
                strokeWidth: 4,
                stroke: 'rgba(223,234,255)',
              },
            },
          },
        },
        snapline: true,
        history: true,
        clipboard: {
          enabled: true,
        },
        keyboard: {
          enabled: true,
        },
        embedding: {
          enabled: true,
          findParent({ node }) {
            const bbox = node.getBBox()
            return this.getNodes().filter((node) => {
              // 只有 data.parent 为 true 的节点才是父节点
              const data = node.getData()
              if (data && data.parent) {
                const targetBBox = node.getBBox()
                return bbox.isIntersectWithRect(targetBBox)
              }
              return false
            })
          },
        },
      })

      graph.centerContent()

      const stencil = new Addon.Stencil({
        title: 'Components',
        target: graph,
        // search: true,
        // search(cell, keyword) {
        //   return cell.shape.indexOf(keyword) !== -1
        // },
        collapsable: false,
        stencilGraphWidth: 200,
        stencilGraphHeight: 480,
        groups: [
          {
            name: 'group1',
            title: '节点集合',
          },
        ],
        layoutOptions: {
          columns: 2, //区域容器每行显示的节点数量
          columnWidth: 100, //区域容器的行宽
          rowHeight: 50, //区域容器的行高
        },
      })

      this.$refs.stencilContainer.appendChild(stencil.container)
      let processInfo = this.processInfo

      // const nodeInfo = processInfo.map((item) =>
      //   graph.createNode({
      //     shape: 'flow-chart-rect',
      //     // label: item.processName,
      //     attrs: {
      //       text: {
      //         textWrap: {
      //           text: item.processName,
      //         },
      //       },
      //     },
      //   })
      // )
      let nodeInfo = []
      if (processInfo) {
        nodeInfo = processInfo.map((item) =>
          graph.createNode({
            shape: 'flow-chart-rect',
            // label: item.processName,
            attrs: {
              text: {
                textWrap: {
                  text: item.processName,
                },
              },
            },
          })
        )
      }
      const r1 = graph.createNode({
        shape: 'flow-chart-rect',
        attrs: {
          body: {
            rx: 24,
            ry: 24,
          },
          text: {
            textWrap: {
              text: '开始',
            },
          },
        },
      })
      const r2 = graph.createNode({
        shape: 'flow-chart-rect',
        attrs: {
          text: {
            textWrap: {
              text: '打磨',
            },
          },
        },
      })
      const r3 = graph.createNode({
        shape: 'flow-chart-rect',
        attrs: {
          text: {
            textWrap: {
              text: '焊接',
            },
          },
        },
      })
      const r4 = graph.createNode({
        shape: 'flow-chart-rect',
        attrs: {
          text: {
            textWrap: {
              text: '抛光',
            },
          },
        },
      })

      const r5 = graph.createNode({
        shape: 'flow-chart-rect',

        attrs: {
          body: {
            rx: 24,
            ry: 24,
          },
          text: {
            textWrap: {
              text: '结束',
            },
          },
        },
      })

      // stencil.load([r, c, c2, r2.clone()], 'group1')
      stencil.load([r1, ...nodeInfo, r5], 'group1')
      this.graph = graph
      this.initEvent()
    },
    showPorts(ports, show) {
      for (let i = 0, len = ports.length; i < len; i = i + 1) {
        ports[i].style.visibility = show ? 'visible' : 'hidden'
      }
    },
    initEvent() {
      const { graph } = this
      const container = document.getElementById('app-content')

      graph.on('cell:click', ({ cell }) => {
        this.selectIsShow = true
      })
      // 右键节点或者线
      graph.on('cell:contextmenu', ({ e, cell }) => {
        //不单击选中不出现弹窗
        if (this.selectIsShow) {
          this.nodeStyle.left = e.clientX + 10 + 'px'
          this.nodeStyle.top = e.clientY + 10 + 'px'

          this.nodeIsShow = true
          this.nodeCell = cell
        }
      })
      // 右键空白区域弹出弹窗
      graph.on('blank:contextmenu', ({ e }) => {
        this.style.left = e.clientX + 'px'
        this.style.top = e.clientY + 'px'

        this.nodeIsShow = false
      })
      graph.on(
        'node:mouseenter',
        FunctionExt.debounce(() => {
          const ports = container.querySelectorAll('.x6-port-body')
          this.showPorts(ports, true)
        }),
        500

        // ({node})=>{
        //     node.attr('body',{
        //       stroke:'orange',
        //       fill:'orange'
        //     })
        // }
      )
      graph.on('node:mouseleave', () => {
        const ports = container.querySelectorAll('.x6-port-body')
        this.showPorts(ports, false)
      })
      // graph.on('node:added', () => {
      //
      // })
      graph.on('node:collapse', ({ node, e }) => {
        e.stopPropagation()
        node.toggleCollapse()
        const collapsed = node.isCollapsed()
        const cells = node.getDescendants()
        cells.forEach((n) => {
          if (collapsed) {
            n.hide()
          } else {
            n.show()
          }
        })
      })

      graph.bindKey(['backspace', 'delete'], () => {
        const cells = graph.getSelectedCells()
        if (cells.length) {
          graph.removeCells(cells)
        }
      })
    },
    // 节点操作栏
    nodeClick() {
      this.nodeCell.remove() //删除
      this.nodeIsShow = false
    },

    // 销毁
    destroy() {
      this.graph.dispose()
    },

    // createNodeInfo() {
    //   let processInfo = this.processInfo
    //   if (processInfo) {
    //   }
    // },
  },
}
</script>

<style  lang="less">
.flow-model {
  width: 70% !important;
  min-width: 900px;
}
.flow-content {
  display: flex;
  flex-direction: row;
  justify-content: flex-start;
}
.flow-info {
  width: 300px;
}
#app-stencil {
  width: 250px;
  height: 520px;

  border: 1px solid #f0f0f0;
  position: relative;
}

#app-content {
  flex: 1;
  height: 520px;
  margin-left: 8px;
  margin-right: 8px;
  box-shadow: 0 0 10px 1px #e9e9e9;
  // left: 218px !important;
  // top: 188px !important;
}

.x6-graph-scroller {
  width: auto !important;
  border: 1px solid #f0f0f0;
  margin-left: -1px;
}
.toolBar {
  position: fixed;
  width: 60px;
  height: 30px;
  background-color: #d4cfcf;
  // border-radius: 10px;

  .delete {
    width: 100%;
    height: 30px;
    line-height: 30px;
    font-size: 15px;
    cursor: pointer;
    text-align: center;
  }
  .delete:hover {
    color: #5f95ff;
  }
  .del:hover {
    color: red;
  }
}
.comment-margin {
  margin-right: 15px !important;
}
</style>
