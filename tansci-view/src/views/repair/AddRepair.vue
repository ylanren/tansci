<template>
    <div class="add-repair">
        <el-card>
            <div style="max-width: 700px; margin: 0 auto;">
                <div style="font-size:18px;font-weight:700;text-align:center;padding-bottom:2rem;">提交报修单</div>
                <el-form :model="form" :rules="rules" ref="formRef" status-icon label-width="100px">
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="宿舍" prop="dormitoryId" :rules="[{required: true, message: '请选择宿舍', trigger: 'change'}]">
                                <el-select v-model="form.dormitoryId" placeholder="请选择宿舍" style="width:100%" filterable>
                                    <el-option v-for="item in dormitoryListData" :key="item.id" :label="item.buildingNo + '-' + item.roomNo" :value="item.id"></el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="联系电话" prop="contactPhone" :rules="[
                                {required: true, message: '请输入联系电话', trigger: 'blur'},
                                {pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur'}]">
                                <el-input v-model="form.contactPhone" placeholder="请输入联系电话"></el-input>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <el-form-item label="报修类型" prop="repairType" :rules="[{required: true, message: '请选择报修类型', trigger: 'change'}]">
                                <el-select v-model="form.repairType" placeholder="请选择" style="width:100%">
                                    <el-option label="水电" value="水电"></el-option>
                                    <el-option label="门窗" value="门窗"></el-option>
                                    <el-option label="家具" value="家具"></el-option>
                                    <el-option label="空调" value="空调"></el-option>
                                    <el-option label="网络" value="网络"></el-option>
                                    <el-option label="其他" value="其他"></el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="紧急程度" prop="urgency">
                                <el-radio-group v-model="form.urgency">
                                    <el-radio :label="0">普通</el-radio>
                                    <el-radio :label="1">紧急</el-radio>
                                </el-radio-group>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <el-form-item label="报修标题" prop="title" :rules="[{required: true, message: '请输入报修标题', trigger: 'blur'}]">
                        <el-input v-model="form.title" placeholder="请输入报修标题"></el-input>
                    </el-form-item>
                    <el-form-item label="问题描述" prop="description">
                        <el-input v-model="form.description" type="textarea" :rows="4" placeholder="请详细描述问题情况"></el-input>
                    </el-form-item>
                    <el-form-item>
                        <el-button type="primary" @click="onSubmit" :loading="submitLoading" style="width:100%">提交报修</el-button>
                    </el-form-item>
                </el-form>
            </div>
        </el-card>
    </div>
</template>

<script setup>
    import {onMounted, reactive, ref, toRefs, unref} from 'vue'
    import {ElMessage} from 'element-plus'
    import {saveRepair} from '../../api/repairApi.js'
    import {dormitoryList as fetchDormitoryList} from '../../api/dormitoryApi.js'

    const formRef = ref(null)
    const state = reactive({
        dormitoryList: [],
        submitLoading: false,
        form: {
            dormitoryId: null,
            title: '',
            repairType: '',
            description: '',
            contactPhone: '',
            urgency: 0,
        },
        rules: {}
    })
    const {dormitoryList: dormitoryListData, submitLoading, form, rules} = toRefs(state)

    onMounted(() => {
        loadDormitoryList()
        // 尝试从用户信息中获取手机号
        const userInfo = JSON.parse(sessionStorage.getItem('userInfo') || '{}')
        if (userInfo.phone) {
            state.form.contactPhone = userInfo.phone
        }
    })

    const loadDormitoryList = () => {
        fetchDormitoryList({status: 0}).then(res => {
            state.dormitoryList = res.result || []
        })
    }

    const onSubmit = async () => {
        const form = unref(formRef)
        if (!form) return
        await form.validate()

        state.submitLoading = true
        saveRepair(state.form).then(res => {
            state.submitLoading = false
            if (res) {
                ElMessage.success('报修提交成功！')
                state.form = {
                    dormitoryId: null,
                    title: '',
                    repairType: '',
                    description: '',
                    contactPhone: '',
                    urgency: 0,
                }
                formRef.value.resetFields()
            }
        }).catch(() => {
            state.submitLoading = false
        })
    }
</script>

<style lang="scss" scoped>
</style>
