<template>
    <div class="my-repair">
        <el-card>
            <Table :data="tableData" :column="tableTitle" :operation="true" :page="page" :loading="loading"
                @onSizeChange="onSizeChange" @onCurrentChange="onCurrentChange" @setCellColor="setCellColor">
                <template #search>
                    <div>
                        <el-select v-model="searchForm.status" placeholder="报修状态" clearable style="width:120px">
                            <el-option label="待处理" :value="0"></el-option>
                            <el-option label="处理中" :value="1"></el-option>
                            <el-option label="已完成" :value="2"></el-option>
                            <el-option label="已取消" :value="3"></el-option>
                        </el-select>
                    </div>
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
                    <div><el-button @click="onRefresh" icon="RefreshRight" circle></el-button></div>
                </template>
                <template #column="scope">
                    <el-button @click="onDetail(scope)" type="text" style="color:var(--theme)">详情</el-button>
                    <el-button @click="onEdit(scope)" type="text" style="color:var(--edit)" v-if="scope.column.row.status == 0">编辑</el-button>
                    <el-button @click="onCancel(scope)" type="text" style="color:var(--delete)" v-if="scope.column.row.status == 0">取消</el-button>
                </template>
            </Table>

            <!-- 详情弹窗 -->
            <el-dialog title="报修详情" v-model="detailVisible" width="50%" :show-close="false">
                <el-descriptions :column="2" border>
                    <el-descriptions-item label="报修编号" :span="2">{{ detailData.orderNo }}</el-descriptions-item>
                    <el-descriptions-item label="报修标题" :span="2">{{ detailData.title }}</el-descriptions-item>
                    <el-descriptions-item label="报修类型">{{ detailData.repairType }}</el-descriptions-item>
                    <el-descriptions-item label="紧急程度">{{ detailData.urgency == 0 ? '普通' : '紧急' }}</el-descriptions-item>
                    <el-descriptions-item label="宿舍楼号">{{ detailData.buildingNo }}</el-descriptions-item>
                    <el-descriptions-item label="宿舍号">{{ detailData.roomNo }}</el-descriptions-item>
                    <el-descriptions-item label="联系电话">{{ detailData.contactPhone }}</el-descriptions-item>
                    <el-descriptions-item label="报修状态">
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

            <!-- 编辑弹窗 -->
            <el-dialog title="编辑报修单" v-model="editVisible" width="40%" :show-close="false">
                <el-form :model="editForm" label-width="100px">
                    <el-form-item label="报修标题" prop="title" :rules="[{required: true, message: '请输入报修标题', trigger: 'blur'}]">
                        <el-input v-model="editForm.title" placeholder="请输入报修标题"></el-input>
                    </el-form-item>
                    <el-form-item label="报修类型" prop="repairType">
                        <el-select v-model="editForm.repairType" placeholder="请选择" style="width:100%">
                            <el-option label="水电" value="水电"></el-option>
                            <el-option label="门窗" value="门窗"></el-option>
                            <el-option label="家具" value="家具"></el-option>
                            <el-option label="空调" value="空调"></el-option>
                            <el-option label="网络" value="网络"></el-option>
                            <el-option label="其他" value="其他"></el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="问题描述">
                        <el-input v-model="editForm.description" type="textarea" :rows="3"></el-input>
                    </el-form-item>
                </el-form>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="editVisible = false">取消</el-button>
                        <el-button type="primary" @click="onSubmitEdit" :loading="editLoading">保存</el-button>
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
    import {myRepair, updateRepair, updateRepairStatus} from '../../api/repairApi.js'

    const state = reactive({
        searchForm: {
            status: null,
            repairType: null,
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
            {prop:'repairType',label:'报修类型'},
            {prop:'buildingNo',label:'楼号'},
            {prop:'roomNo',label:'宿舍号'},
            {prop:'urgency',label:'紧急程度'},
            {prop:'status',label:'报修状态'},
            {prop:'createTime',label:'创建时间',width:170},
        ],
        tableData: [],
        detailVisible: false,
        detailData: {},
        editVisible: false,
        editLoading: false,
        editForm: {
            id: null,
            title: '',
            repairType: '',
            description: '',
        },
    })
    const {searchForm, loading, page, tableTitle, tableData, detailVisible, detailData, editVisible, editLoading, editForm} = toRefs(state)

    onMounted(() => {
        onPage()
    })

    const onPage = () => {
        state.loading = true
        myRepair(Object.assign({}, state.page, state.searchForm)).then(res => {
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
            status: null,
            repairType: null,
        }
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

    const onEdit = (val) => {
        state.editForm = {
            id: val.column.row.id,
            title: val.column.row.title,
            repairType: val.column.row.repairType,
            description: val.column.row.description || '',
        }
        state.editVisible = true
    }

    const onSubmitEdit = () => {
        if (!state.editForm.title) {
            ElMessage.warning('请输入报修标题')
            return
        }
        state.editLoading = true
        updateRepair({
            id: state.editForm.id,
            title: state.editForm.title,
            repairType: state.editForm.repairType,
            description: state.editForm.description,
        }).then(res => {
            state.editLoading = false
            if (res) {
                ElMessage.success('修改成功！')
                state.editVisible = false
                onPage()
            }
        }).catch(() => {
            state.editLoading = false
        })
    }

    const onCancel = (val) => {
        ElMessageBox.confirm('确定要取消该报修单吗？', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }).then(() => {
            updateRepairStatus({id: val.column.row.id, status: 3}).then(res => {
                if (res) {
                    ElMessage.success('已取消')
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
