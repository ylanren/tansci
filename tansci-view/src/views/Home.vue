<template>
	<div class="home">
		<el-card :shadow="shadow">
			<div class="home-header">
				<div class="home-header-greetings">
					<div class="greetings-text">您好 {{username}} ！祝您新的一天工作愉快。</div>
					<div class="greetings-weather">欢迎使用宿舍报修管理系统</div>
				</div>
				<div class="home-header-todo">
					<div v-for="todo in todoList" :key="todo">
						<div class="todo-title">
							<el-icon :color="todo.color" style="vertical-align: middle;">
								<component :is="todo.icon"></component>
							</el-icon>
							<span style="vertical-align: middle;">{{todo.name}}</span>
						</div>
						<div class="todo-num">{{todo.untreated}}/{{todo.total}}</div>
					</div>
				</div>
			</div>
		</el-card>
		<div class="home-main">
			<div class="home-main-card">
				<el-card :shadow="shadow" style="flex:1;padding:2rem 0;">
					<div class="main-card-value">
						<el-icon color="#409EFF" style="vertical-align: middle;"><HomeFilled/></el-icon>
						<span class="card-value-num">{{stats.dormitoryCount}}</span>
					</div>
					<div class="main-card-text">宿舍总数</div>
				</el-card>
				<el-card :shadow="shadow" style="flex:1;padding:2rem 0;margin-left:0.3rem;">
					<div class="main-card-value">
						<el-icon color="#F56C6C" style="vertical-align: middle;"><WarningFilled/></el-icon>
						<span class="card-value-num">{{stats.pendingCount}}</span>
					</div>
					<div class="main-card-text">待处理报修</div>
				</el-card>
				<el-card :shadow="shadow" style="flex:1;padding:2rem 0;margin-left:0.3rem;">
					<div class="main-card-value">
						<el-icon color="#E6A23C" style="vertical-align: middle;"><Clock/></el-icon>
						<span class="card-value-num">{{stats.processingCount}}</span>
					</div>
					<div class="main-card-text">处理中报修</div>
				</el-card>
				<el-card :shadow="shadow" style="flex:1;padding:2rem 0;margin-left:0.3rem;">
					<div class="main-card-value">
						<el-icon color="#67C23A" style="vertical-align: middle;"><CircleCheckFilled/></el-icon>
						<span class="card-value-num">{{stats.completedCount}}</span>
					</div>
					<div class="main-card-text">已完成报修</div>
				</el-card>
			</div>
			<div class="home-main-chart">
				<div class="chart-left">
					<el-card :shadow="shadow">
						<div id="myColumnar" style="height:500px;"></div>
					</el-card>
				</div>
				<div class="chart-right">
					<el-card :shadow="shadow">
						<div id="myPie" style="height:500px;"></div>
					</el-card>
				</div>
			</div>
		</div>
	</div>
</template>
<script setup>
	import {onMounted,reactive,toRefs} from 'vue'
	import * as echarts from 'echarts'
	import {useUserStore} from '../store/settings'
	import {dormitoryList} from '../api/dormitoryApi.js'
	import {repairPage} from '../api/repairApi.js'

	const userStore = useUserStore();
	const state = reactive({
		username: userStore.getUser.username == null ? '未登录':userStore.getUser.username,
		shadow: 'always',
		stats: { dormitoryCount: 0, pendingCount: 0, processingCount: 0, completedCount: 0 },
		todoList: [],
	})

	const {
		username,shadow,stats,todoList
	} = toRefs(state)

	onMounted(() => {
		loadStats();
		loadTodoList();
		noColumnar();
		noPie();
	})

	const loadStats = () => {
		dormitoryList({}).then(res => { state.stats.dormitoryCount = (res.result || []).length; })
		repairPage({current:1, size:9999}).then(res => {
			const r = res.result.records || [];
			state.stats.pendingCount = r.filter(x => x.status == 0).length;
			state.stats.processingCount = r.filter(x => x.status == 1).length;
			state.stats.completedCount = r.filter(x => x.status == 2).length;
		}).catch(() => {})
	}

	const loadTodoList = () => {
		repairPage({current:1, size:9999}).then(res => {
			const r = res.result.records || [];
			const p = r.filter(x => x.status == 0).length;
			const q = r.filter(x => x.status == 1).length;
			state.todoList = [
				{name:'待处理', total: p+q, untreated: p, icon:'Bell', color:'#f56c6c'},
				{name:'处理中', total: p+q, untreated: q, icon:'ChatDotSquare', color:'#E6A23C'},
				{name:'已完成', total: r.length, untreated: r.filter(x => x.status == 2).length, icon:'CircleCheck', color:'#67C23A'},
			]
		}).catch(() => {
			state.todoList = [
				{name:'待处理', total:0, untreated:0, icon:'Bell', color:'#f56c6c'},
				{name:'处理中', total:0, untreated:0, icon:'ChatDotSquare', color:'#E6A23C'},
				{name:'已完成', total:0, untreated:0, icon:'CircleCheck', color:'#67C23A'},
			]
		})
	}

	const noColumnar = () =>{
		let myColumnar = echarts.init(document.getElementById("myColumnar"));
		myColumnar.setOption({
			legend: {},
			tooltip: {},
			color: ['#bdc3c7', '#2c3e50', '#242e42'],
			dataset: {
				dimensions: ['product', '2021', '2020', '2019'],
				source: [
					['1月', 43.3, 85.8, 93.7 ],
					['2月', 83.1, 73.4, 55.1 ],
					['3月', 86.4, 65.2, 82.5 ],
					['4月', 72.4, 53.9, 39.1 ],
					['5月', 72.4, 53.9, 39.1 ],
					['6月', 72.4, 53.9, 39.1 ],
					['7月', 72.4, 53.9, 39.1 ],
					['8月', 72.4, 53.9, 39.1 ],
					['9月', 72.4, 53.9, 39.1 ],
					['10月', 72.4, 53.9, 39.1 ],
					['11月', 72.4, 53.9, 39.1 ],
					['12月', 72.4, 53.9, 39.1 ],
				]
			},
			xAxis: { 
				type: 'category',
				axisTick: {
					show: false // 不显示坐标轴刻度线
				},
			},
			yAxis: {
				show: true, // 不显示坐标轴线、坐标轴刻度线和坐标轴上的文字
				axisTick: {
					show: false // 不显示坐标轴刻度线
				},
				axisLine: {
					show: false // 不显示坐标轴线
				},
				splitLine: {
					show: true // 不显示网格线
				},
			},
			series: [
				{type: 'bar'}, 
				{type: 'bar'}, 
				{type: 'bar'}
			]
		});
		window.onresize = function () {
			myColumnar.resize();
		};
	}

	const noPie = () =>{
		let myPie = echarts.init(document.getElementById("myPie"));
		myPie.setOption({
			title: {},
			legend: {},
			tooltip: {
				trigger: 'item',
                formatter: '{a} <br/>{b} : {c}￥ ({d}%)'
			},
			color: ['#94716B', '#6C5B7B', '#355C7D'],
			series: [
				{
					name: '渠道',
					type: 'pie',
					radius: '90%',
					avoidLabelOverlap: false,
                    roseType: 'radius',
					center: ['50%', '50%'],
					itemStyle: {
						borderRadius: 10,
						borderColor: '#fff',
						borderWidth: 2
					},
					label:{
						show: true,
						position: 'inner'
					},
					labelLine: {
						show:false
					},
					data: [
						{value: 335, name: '指标一'},
						{value: 310, name: '指标二'},
						{value: 274, name: '指标三'},
					].sort(function (a, b) {
						return a.value - b.value;
					})
				}
			]
		});
		window.onresize = function () {
			myPie.resize();
		};
	}

</script>
<style lang="scss" scoped>
	.home {
		.home-header{
			display: flex;
			justify-content: space-between;
			padding: 1rem 4rem;
			.home-header-greetings{
				.greetings-text{
					font-size: 18px;
					padding-bottom: 0.6rem;
				}
				.greetings-weather{
					font-size: 13px;
					color: var(--t6);
				}
			}
			.home-header-todo{
				display: flex;
				div{
					padding: 0 0.6rem;
					.todo-title{
						font-size: 14px;
						color: var(--t6);
						padding-bottom: 1rem;
						.el-icon{
							padding-right: 0.2rem;
						}
					}
					.todo-num{
						font-size: 18px;
						font-weight: 700;
						padding-left: 1.8rem;
					}
				}
			}
		}
		.home-main{
			.home-main-card{
				display: flex;
				flex-wrap: wrap;
				justify-content: space-between;
				text-align: center;
				padding: 0.3rem 0;
				.main-card-value{
					font-size: 20px;
					font-weight: 700;
					.card-value-num{
						padding: 0 0.4rem;
						vertical-align: middle;
					}
					.card-value-ratio{
						vertical-align: middle;
					}
				}
				.main-card-text{
					font-size: 14px;
					padding-top: 0.4rem;
					color: var(--t6);
				}
			}
			.home-main-chart{
				display: flex;
				justify-content: space-between;
				.chart-left{
					width: 70%;
					padding-right: 0.3rem;
				}
				.chart-right{
					width: 30%;
					padding-right: 0.3rem;
				}
			}
		}
	}
</style>
