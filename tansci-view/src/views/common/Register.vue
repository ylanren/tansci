<template>
    <div class="register" :style="registerStyle">
        <el-card shadow="always">
            <div class="register-main">
                <div class="register-logo">
                    <el-image :src="registerLogo" style="width: 100%; height: 100%;"></el-image>
                </div>
                <div class="register-form">
                    <el-form :model="registerForm" :rules="rules" ref="registerRuleForm">
                        <div class="register-form-title">用户注册</div>
                        <el-form-item prop="username" :rules="[
                            {required: true,message: '请输入用户名',trigger: 'blur'},
                            {pattern: /^[a-zA-Z]\w{4,17}$/,message: '用户名格式有误（字母开头，5~18位）',trigger: 'blur'}]">
                            <el-input v-model="state.registerForm.username" prefix-icon="Avatar" placeholder="请输入用户名称" style="width:100%"></el-input>
                        </el-form-item>
                        <el-form-item prop="password" :rules="[
                            {required: true,message: '请输入密码',trigger: 'blur'},
                            {pattern: /^[a-zA-Z]\w{5,17}$/,message: '密码格式有误（字母开头，6~18位）',trigger: 'blur'}]">
                            <el-input type="password" v-model="registerForm.password" prefix-icon="Lock" show-password placeholder="请输入密码" style="width:100%"></el-input>
                        </el-form-item>
                        <el-form-item prop="rePassword" :rules="[
                            {required: true,message: '请确认密码',trigger: 'blur'},
                            {validator: validatePass, trigger: 'blur'}]">
                            <el-input type="password" v-model="registerForm.rePassword" prefix-icon="Lock" show-password placeholder="请确认密码" style="width:100%"></el-input>
                        </el-form-item>
                        <el-form-item prop="nickname" :rules="[{required: true,message: '请输入昵称',trigger: 'blur'}]">
                            <el-input v-model="registerForm.nickname" prefix-icon="User" placeholder="请输入昵称（如：张三）" style="width:100%"></el-input>
                        </el-form-item>
                        <el-form-item prop="phone">
                            <el-input v-model="registerForm.phone" prefix-icon="Phone" placeholder="请输入联系电话（选填）" style="width:100%"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <el-button type="primary" round @click="submit" style="width:100%">立即注册</el-button>
                        </el-form-item>
                        <el-form-item>
                            <el-button @click="goLogin" type="text" style="width:100%">已有账号？返回登录</el-button>
                        </el-form-item>
                    </el-form>
                </div>
            </div>
        </el-card>
    </div>
</template>
<script setup>
    import {onBeforeMount,reactive,ref,toRefs,unref} from "vue"
    import {ElMessage} from 'element-plus'
    import {useRouter} from 'vue-router'
    import {addUser} from '@/api/systemApi'
    import SlidingVerify from '@/components/SlidingVerify.vue'

    const router = useRouter()
    let registerRuleForm = ref(null)
    const registerLogo = new URL('../../assets/image/login-left.png', import.meta.url).href

    const state = reactive({
        registerStyle: {
            height: '',
        },
        registerForm: {
            username: '',
            password: '',
            rePassword: '',
            nickname: '',
            phone: '',
        },
    })
    const {registerStyle,registerForm} = toRefs(state)

    onBeforeMount(() => {
        state.registerStyle.height = (document.body.clientHeight || document.documentElement.clientHeight) + "px"
    })

    const validatePass = (rule, value, callback) => {
        if (value === '') {
            callback(new Error('请再次输入密码'));
        } else if (value !== state.registerForm.password) {
            callback(new Error('两次输入密码不一致'))
        } else {
            callback()
        }
    }

    const submit = async () => {
        const form = unref(registerRuleForm)
        if (!form) return;
        await form.validate();

        let param = {
            username: state.registerForm.username,
            password: state.registerForm.password,
            nickname: state.registerForm.nickname,
            phone: state.registerForm.phone || undefined,
            type: 2,
        }
        addUser(param).then(res=>{
            if(res){
                ElMessage.success('注册成功，请登录！')
                router.push({path: '/login'});
            }
        })
    }

    const goLogin = () => {
        router.push({path: '/login'})
    }
</script>
<style lang="scss" scoped="scoped">
    .register {
        background-image: url('../../assets/image/login-bg.svg');
        background-size: 100% 100%;
        height: 100%;
        width: 100%;
        display: flex;
        flex-wrap: wrap;
        justify-content: center;
        align-items: center;
        .el-card__body{
            padding: 0;
        }
        .register-main{
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            .register-logo{
                background: var(--theme);
                width: 20rem;
                padding: 8rem 5rem;
                border-top-right-radius: 38px;
                border-bottom-right-radius: 38px;
            }
            .register-form{
                width: 20rem;
                padding: 5rem 5rem;
                .register-form-title{
                    font-size: 18px;
                    font-weight: 700;
                    text-align: center;
                    padding-bottom: 1.5rem;
                }
            }
        }
    }
</style>
