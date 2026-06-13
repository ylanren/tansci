<template>
    <div class="repair-order">
        <el-card>
            <Table :data="tableData" :column="tableTitle" :operation="true" :page="page" :loading="loading"
                @onSizeChange="onSizeChange" @onCurrentChange="onCurrentChange" @setCellColor="setCellColor">
                <template #search>
                    <div><el-input v-model="searchForm.title" placeholder="报修标题" style="width:140px"></el-input></div>
                    <div>
                        <el-select v-model="searchForm.repairType" placeholder="报修类型" clearable style="width:120px">
                            <el-option label="水电" value="水电"></el-option>
                            <el-option label="门窗" value="门窗"></el-option>
                            <el-option label="家具" value="家具"></el-option>
                            <el-option label="空调" value="空调"></el-option>
                            <el-option label="网络" value="网络"></el-option>
                            <el-option label="其他" value="其他"></el-option>
                        </el-select>
                    </div>
                    <div>
                        <el-select v-model="searchForm.status" placeholder="报修状态" clearable style="width:120px">
                            <el-option label="待处理" :value="0"></el-option>
                            <el-option label="处理中" :value="1"></el-option>
                            <el-option label="已完成" :value="2"></el-option>
                            <el-option label="已取消" :value="3"></el-option>
                        </el-select>
                    </div>
                    <div><el-input v-model="searchForm.buildingNo" placeholder="宿舍楼号" style="width:120px"></el-input></div>
                    <div><el-button @click="onRefresh" icon="RefreshRight" circle></el-button></div>
                    <div><el-button @click="onSearch" type="primary" icon="Search">查询</el-button></div>
                </template>
                <template #column="scope">
                    <el-button @click="onDetail(scope)" type="text" style="color:var(--theme)">详情</el-button>
                    <el-button @click="onHandle(scope)" type="text" style="color:var(--role)" v-if="scope.column.row.status == 0 || scope.column.row.status == 1">处理</el-button>
                    <el-button @click="onDelete(scope)" type="text" style="color:var(--delete)">删除</el-button>
                </template>
            </Table>

            <!-- 详情弹窗 -->
            <el-dialog title="报修单详情" v-model="detailVisible" width="50%" :show-close="false">
                <el-descriptions :column="2" border>
                    <el-descriptions-item label="报修编号" :span="2">{{ detailData.orderNo }}</el-descriptions-item>
                    <el-descriptions-item label="报修标题" :span="2">{{ detailData.title }}</el-descriptions-item>
                    <el-descriptions-item label="报修人">{{ detailData.userName }}</el-descriptions-item>
                    <el-descriptions-item label="联系电话">{{ detailData.contactPhone }}</el-descriptions-item>
                    <el-descriptions-item label="宿舍楼号">{{ detailData.buildingNo }}</el-descriptions-item>
                    <el-descriptions-item label="宿舍号">{{ detailData.roomNo }}</el-descriptions-item>
                    <el-descriptions-item label="报修类型">{{ detailData.repairType }}</el-descriptions-item>
                    <el-descriptions-item label="紧急程度">{{ detailData.urgency == 0 ? '普通' : '紧急' }}</el-descriptions-item>
                    <el-descriptions-item label="报修状态" :span="2">
                        <el-tag :type="statusType(detailData.status)">{{ statusLabel(detailData.status) }}</el-tag>
                    </el-descriptions-item>
                    <el-descriptions-item label="问题描述" :span="2">{{ detailData.description }}</el-descriptions-item>
                    <el-descriptions-item label="处理结果" :span="2">{{ detailData.handleResult || '暂无' }}</el-descriptions-item>
                    <el-descriptions-item label="处理时间">{{ detailData.handleTime || '暂无' }}</el-descriptions-item>
                    <el-descriptions-item label="创建时间">{{ detailData.createTime }}</el-descriptions-item>
                </el-descriptions>
                <template #footer>
                    <el-button @click="detailVisible = false">关闭</el-button>
                </template>
            </el-dialog>

            <!-- 处理弹窗 -->
            <el-dialog title="处理报修单" v-model="handleVisible" width="40%" :show-close="false">
                <el-form :model="handleForm" label-width="100px">
                    <el-form-item label="报修标题">
                        <el-input disabled :model-value="handleForm.title"></el-input>
                    </el-form-item>
                    <el-form-item label="当前状态">
                        <el-tag :type="statusType(handleForm.status)">{{ statusLabel(handleForm.status) }}</el-tag>
                    </el-form-item>
                    <el-form-item label="变更状态" prop="status">
                        <el-select v-model="handleForm.status" placeholder="请选择状态" style="width:100%">
                            <el-option label="待处理" :value="0" :disabled="handleForm.status == 0"></el-option>
                            <el-option label="处理中" :value="1" :disabled="handleForm.status == 1"></el-option>
                            <el-option label="已完成" :value="2"></el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="处理结果" prop="handleResult" v-if="handleForm.status == 2">
                        <el-input v-model="handleForm.handleResult" type="textarea" :rows="3" placeholder="请输入处理结果"></el-input>
                    </el-form-item>
                </el-form>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="handleVisible = false">取消</el-button>
                        <el-button type="primary" @click="onSubmitHandle" :loading="handleLoading">确定</el-button>
                    </span>
                </template>
            </el-dialog>
        </el-card>
    </div>
</template>

<script setup>
    import {onMounted, reactive, ref, toRefs} from 'vue'
    import {ElMessage, ElMessageBox} from 'element-plus'
    import Table from '../../components/Table.vue'
    import {repairPage, updateRepairStatus, delRepair} from '../../api/repairApi.js'

    const state = reactive({
        searchForm: {
            title: null,
            repairType: null,
            status: null,
            buildingNo: null,
        },
        loading: false,
        page: {
            current: 1,
            size: 10,
            total: 1,
        },
        tableTitle: [
            {prop:'orderNo',label:'报修编号',width:170},
            {prop:'title',label:'报修标题'},
            {prop:'userName',label:'报修人'},
            {prop:'buildingNo',label:'楼号'},
            {prop:'roomNo',label:'宿舍号'},
            {prop:'repairType',label:'报修类型'},
            {prop:'urgency',label:'紧急程度'},
            {prop:'status',label:'报修状态'},
            {prop:'createTime',label:'创建时间',width:170},
        ],
        tableData: [],
        detailVisible: false,
        detailData: {},
        handleVisible: false,
        handleLoading: false,
        handleForm: {
            id: null,
            title: '',
            status: null,
            handleResult: '',
        },
    })
    const {searchForm, loading, page, tableTitle, tableData, detailVisible, detailData, handleVisible, handleLoading, handleForm} = toRefs(state)

    onMounted(() => {
        onPage()
    })

    const onPage = () => {
        state.loading = true
        repairPage(Object.assign({}, state.page, state.searchForm)).then(res => {
            state.loading = false
            state.tableData = (res.result.records || []).map(item => {
                item.urgencyName = item.urgency == 0 ? '普通' : '紧急'
                return item
            })
            state.page.current = res.result.current
            state.page.size = res.result.size
            state.page.total = res.result.total
        })
    }

    const onSizeChange = (e) => {
        state.page.size = e
        onPage()
    }

    const onCurrentChange = (e) => {
        state.page.current = e
        onPage()
    }

    const onRefresh = () => {
        state.searchForm = {
            title: null,
            repairType: null,
            status: null,
            buildingNo: null,
        }
        onPage()
    }

    const onSearch = () => {
        onPage()
    }

    const statusLabel = (val) => {
        const map = {0: '待处理', 1: '处理中', 2: '已完成', 3: '已取消'}
        return map[val] || '未知'
    }

    const statusType = (val) => {
        const map = {0: 'danger', 1: 'warning', 2: 'success', 3: 'info'}
        return map[val] || ''
    }

    const onDetail = (val) => {
        state.detailVisible = true
        state.detailData = val.column.row
    }

    const onHandle = (val) => {
        state.handleForm = {
            id: val.column.row.id,
            title: val.column.row.title,
            status: val.column.row.status,
            handleResult: val.column.row.handleResult || '',
        }
        state.handleVisible = true
    }

    const onSubmitHandle = () => {
        if (state.handleForm.status == 2 && !state.handleForm.handleResult) {
            ElMessage.warning('请填写处理结果')
            return
        }
        state.handleLoading = true
        updateRepairStatus({
            id: state.handleForm.id,
            status: state.handleForm.status,
            handleResult: state.handleForm.handleResult,
        }).then(res => {
            state.handleLoading = false
            if (res) {
                ElMessage.success('处理成功！')
                state.handleVisible = false
                onPage()
            }
        }).catch(() => {
            state.handleLoading = false
        })
    }

    const onDelete = (val) => {
        ElMessageBox.confirm('此操作将永久删除该报修单, 是否继续?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }).then(() => {
            delRepair({id: val.column.row.id}).then(res => {
                if (res) {
                    ElMessage.success('删除成功!')
                    onPage()
                }
            })
        }).catch(e => {
            console.log(e)
        })
    }

    const setCellColor = (e, callback) => {
        if (e.column.property === 'status') {
            const map = {
                0: {color: '#F56C6C', fontWeight: '700'},
                1: {color: '#E6A23C', fontWeight: '700'},
                2: {color: '#67C23A', fontWeight: '700'},
                3: {color: '#909399', fontWeight: '700'},
            }
            callback(map[e.row.status] || {})
        } else if (e.column.property === 'urgency') {
            if (e.row.urgency == 1) {
                callback({color: '#F56C6C', fontWeight: '700'})
            } else {
                callback({})
            }
        } else {
            callback({})
        }
    }
</script>

<style lang="scss" scoped>
</style>
