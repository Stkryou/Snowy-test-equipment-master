export const basicPorts = {
	groups: {
		top: {
			position: 'top',
			attrs: {
				portBody: {
					r: 4,
					magnet: true
					// stroke: '#5F95FF',
					// strokeWidth: 1,
					// fill: '#fff',
					// style: {
					//   visibility: 'hidden',
					// },
				}
			}
		},
		right: {
			position: 'right',
			attrs: {
				portBody: {
					r: 4,
					magnet: true
					// stroke: '#5F95FF',
					// strokeWidth: 1,
					// fill: '#fff',
					// style: {
					//   visibility: 'hidden',
					// },
				}
			}
		},
		bottom: {
			position: 'bottom',
			attrs: {
				portBody: {
					r: 4,
					magnet: true
					// stroke: '#5F95FF',
					// strokeWidth: 1,
					// fill: '#fff',
					// style: {
					//   visibility: 'hidden',
					// },
				}
			}
		},
		left: {
			position: 'left',
			attrs: {
				portBody: {
					r: 4,
					magnet: true
					// stroke: '#5F95FF',
					// strokeWidth: 1,
					// fill: '#fff',
					// style: {
					//   visibility: 'hidden',
					// },
				}
			}
		}
	},
	items: [
		{
			id: 'port-top',
			group: 'top',
			args: {
				x: '50%',
				y: '0%'
			}
		},
		{
			id: 'port-right',
			group: 'right',
			args: {
				x: '100%',
				y: '50%'
			}
		},
		{
			id: 'port-bottom',
			group: 'bottom',
			args: {
				x: '50%',
				y: '100%'
			}
		},
		{
			id: 'port-left',
			group: 'left',
			args: {
				x: '0%',
				y: '50%'
			}
		}
	]
	// position:'startendPort'
	// }
}
//开始结束节点
export const startEndPorts = {
	groups: {
		top: {
			position: {
				name: 'absolute'
			}
		},
		right: {
			position: {
				name: 'absolute'
			}
		},
		bottom: {
			position: {
				name: 'absolute'
			}
		},
		left: {
			position: {
				name: 'absolute'
			}
		}
	},
	items: [
		{
			id: 'port-top',
			group: 'top',
			// 通过 args 指定绝对位置
			args: {
				x: '50%',
				y: '0%'
			},
			attrs: {
				circle: {
					r: 3,
					magnet: true,
					stroke: '#5F95FF',
					strokeWidth: 1,
					fill: '#fff',
					style: {
						visibility: 'hidden'
					}
				}
			}
		},
		{
			id: 'port-right',
			group: 'right',
			args: {
				x: '100%',
				y: '50%'
			},
			attrs: {
				circle: {
					r: 3,
					magnet: true,
					stroke: '#5F95FF',
					strokeWidth: 1,
					fill: '#fff',
					style: {
						visibility: 'hidden'
					}
				}
			}
		},
		{
			id: 'port-bottom',
			group: 'bottom',
			args: {
				x: '50%',
				y: '90%'
			},
			attrs: {
				circle: {
					r: 3,
					magnet: true,
					stroke: '#5F95FF',
					strokeWidth: 1,
					fill: '#fff',
					style: {
						visibility: 'hidden'
					}
				}
			}
		},
		{
			id: 'port-left',
			group: 'left',
			args: {
				x: '0%',
				y: '50%'
			},
			attrs: {
				circle: {
					r: 3,
					magnet: true,
					stroke: '#5F95FF',
					strokeWidth: 1,
					fill: '#fff',
					style: {
						visibility: 'hidden'
					}
				}
			}
		}
	]
}
