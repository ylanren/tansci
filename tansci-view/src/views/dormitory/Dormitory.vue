<template>
    <div class="dormitory">
        <el-card>
            <Table :data="tableData" :column="tableTitle" :operation="true" :page="page" :loading="loading"
                @onSizeChange="onSizeChange" @onCurrentChange="onCurrentChange" @setCellColor="setCellColor">
                <template #search>
                    <div><el-button type="primary" @click="onAddDormitory">新增宿舍</el-button></div>
                    <div><el-input v-model="searchForm.buildingNo" placeholder="请输入楼号" style="width:140px"></el-input></div>
                    <div><el-input v-model="searchForm.roomNo" placeholder="请输入宿舍号" style="width:140px"></el-input></div>
                    <div>
                        <el-select v-model="searchForm.status" placeholder="宿舍状态" clearable style="width:120px">
                            <el-option label="正常" :value="0"></el-option>
                            <el-option label="维修中" :value="1"></el-option>
                            <el-option label="停用" :value="2"></el-option>
                        </el-select>
                    </div>
                    <div><el-button @click="onRefresh" icon="RefreshRight" circle></el-button></div>
                    <div><el-button @click="onSearch" type="primary" icon="Search">查询</el-button></div>
                </template>
                <template #column="scope">
                    <el-button @click="onEdit(scope)" type="text" style="color:var(--edit)">编辑</el-button>
                    <el-button @click="onDelete(scope)" type="text" style="color:var(--delete)">删除</el-button>
                </template>
            </Table>
            <el-dialog :title="dialogTitle" v-model="dialogVisible" width="45%" :show-close="false">
                <el-form :model="form" :rules="rules" ref="formRef" status-icon label-width="100px">
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="宿舍楼号" prop="buildingNo" :rules="[{required: true, message: '请输入宿舍楼号', trigger: 'blur'}]">
                                <el-input v-model="form.buildingNo" placeholder="请输入宿舍楼号"></el-input>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="宿舍号" prop="roomNo" :rules="[{required: true, message: '请输入宿舍号', trigger: 'blur'}]">
                                <el-input v-model="form.roomNo" placeholder="请输入宿舍号"></el-input>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="楼层" prop="floorNo">
                                <el-input-number v-model="form.floorNo" :min="1" :max="20" style="width:100%"></el-input-number>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="宿舍类型" prop="dormType" :rules="[{required: true, message: '请选择宿舍类型', trigger: 'change'}]">
                                <el-select v-model="form.dormType" placeholder="请选择" style="width:100%">
                                    <el-option label="男生宿舍" value="男生宿舍"></el-option>
                                    <el-option label="女生宿舍" value="女生宿舍"></el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="可住人数" prop="capacity">
                                <el-input-number v-model="form.capacity" :min="1" :max="12" style="width:100%"></el-input-number>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="已住人数" prop="currentCount">
                                <el-input-number v-model="form.currentCount" :min="0" :max="12" style="width:100%"></el-input-number>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="宿舍状态" prop="status">
                                <el-select v-model="form.status" placeholder="请选择" style="width:100%">
                                    <el-option label="正常" :value="0"></el-option>
                                    <el-option label="维修中" :value="1"></el-option>
                                    <el-option label="停用" :value="2"></el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="备注" prop="remark">
                                <el-input v-model="form.remark" placeholder="请输入备注"></el-input>
                            </el-form-item>
                        </el-col>
                    </el-row>
                </el-form>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dialogVisible = false">取消</el-button>
                        <el-button type="primary" @click="onSubmit" :loading="submitLoading">提交</el-button>
                    </span>
                </template>
            </el-dialog>
        </el-card>
    </div>
</template>

<script setup>
    import {onMounted, reactive, ref, toRefs, unref} from 'vue'
    import {ElMessage, ElMessageBox} from 'element-plus'
    import Table from '../../components/Table.vue'
    import {dormitoryPage, saveDormitory, updateDormitory, delDormitory} from '../../api/dormitoryApi.js'

    const formRef = ref(null)
    const state = reactive({
        searchForm: {
            buildingNo: null,
            roomNo: null,
            status: null,
        },
        loading: false,
        submitLoading: false,
        page: {
            current: 1,
            size: 10,
            total: 1,
        },
        tableTitle: [
            {prop:'buildingNo',label:'宿舍楼号'},
            {prop:'floorNo',label:'楼层'},
            {prop:'roomNo',label:'宿舍号'},
            {prop:'dormType',label:'宿舍类型'},
            {prop:'capacity',label:'可住人数'},
            {prop:'currentCount',label:'已住人数'},
            {prop:'status',label:'宿舍状态'},
            {prop:'remark',label:'备注'},
            {prop:'createTime',label:'创建时间',width:170},
        ],
        tableData: [],
        dialogTitle: '',
        dialogVisible: false,
        operate: 0,
        form: {
            id: null,
            buildingNo: '',
            floorNo: 1,
            roomNo: '',
            dormType: '',
            capacity: 4,
            currentCount: 0,
            status: 0,
            remark: '',
        },
        rules: {}
    })
    const {searchForm, loading, submitLoading, page, tableTitle, tableData, dialogTitle, dialogVisible, operate, form, rules} = toRefs(state)

    onMounted(() => {
        onPage()
    })

    const onPage = () => {
        state.loading = true
        dormitoryPage(Object.assign({}, state.page, state.searchForm)).then(res => {
            state.loading = false
            state.tableData = res.result.records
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
            buildingNo: null,
            roomNo: null,
            status: null,
        }
        onPage()
    }

    const onSearch = () => {
        onPage()
    }

    const onAddDormitory = () => {
        state.dialogTitle = '新增宿舍'
        state.operate = 0
        state.form = {
            id: null,
            buildingNo: '',
            floorNo: 1,
            roomNo: '',
            dormType: '',
            capacity: 4,
            currentCount: 0,
            status: 0,
            remark: '',
        }
        state.dialogVisible = true
    }

    const onEdit = (val) => {
        state.dialogTitle = '修改宿舍'
        state.operate = 1
        state.form = {
            id: val.column.row.id,
            buildingNo: val.column.row.buildingNo,
            floorNo: val.column.row.floorNo,
            roomNo: val.column.row.roomNo,
            dormType: val.column.row.dormType,
            capacity: val.column.row.capacity,
            currentCount: val.column.row.currentCount,
            status: val.column.row.status,
            remark: val.column.row.remark,
        }
        state.dialogVisible = true
    }

    const onDelete = (val) => {
        ElMessageBox.confirm('此操作将永久删除该宿舍信息, 是否继续?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }).then(() => {
            delDormitory({id: val.column.row.id}).then(res => {
                if (res) {
                    ElMessage.success('删除成功!')
                    onPage()
                }
            })
        }).catch(e => {
            console.log(e)
        })
    }

    const onSubmit = async () => {
        const form = unref(formRef)
        if (!form) return
        await form.validate()

        state.submitLoading = true
        if (state.operate == 0) {
            saveDormitory(state.form).then(res => {
                state.submitLoading = false
                if (res) {
                    ElMessage.success('添加成功！')
                    onPage()
                    state.dialogVisible = false
                }
            }).catch(() => {
                state.submitLoading = false
            })
        } else {
            updateDormitory(state.form).then(res => {
                state.submitLoading = false
                if (res) {
                    ElMessage.success('修改成功！')
                    onPage()
                    state.dialogVisible = false
                }
            }).catch(() => {
                state.submitLoading = false
            })
        }
    }

    const setCellColor = (e, callback) => {
        if (e.row.status === 0 && e.column.property === 'status') {
            callback({color: '#67C23A', fontWeight: '700'})
        } else if (e.row.status === 1 && e.column.property === 'status') {
            callback({color: '#E6A23C', fontWeight: '700'})
        } else if (e.row.status === 2 && e.column.property === 'status') {
            callback({color: '#f00', fontWeight: '700'})
        } else {
            callback({})
        }
    }
</script>

<style lang="scss" scoped>
</style>
