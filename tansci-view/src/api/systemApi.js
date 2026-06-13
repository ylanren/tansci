import axios from '../utils/axios'

// ==================登录=============================
export function login(params) {
    return axios.post('/tansci/user/login', params);
}

export function wxLogin(params) {
    return axios.post('/tansci/auth/wxLogin', params);
}

export function wxCallback(params) {
    return axios.post('/tansci/auth/wxCallback', params);
}

export function logout(params) {
    return axios.post('/tansci/user/logout', params);
}

// =================数据字典============================
export function getGroupNameByList(params) {
    return axios.get('/tansci/dic/getGroupNameByList', { params: params });
}

// =================用户信息===========================
export function userPage(params) {
    return axios.get('/tansci/user/page', { params: params });
}

export function addUser(params) {
    return axios.post('/tansci/user/save', params);
}

export function updateUser(params) {
    return axios.post('/tansci/user/update', params);
}

export function dicUser(params) {
    return axios.get('/tansci/user/del', { params: params });
}

export function modifyPass(params) {
    return axios.post('/tansci/user/modifyPass', params);
}

// =====================菜单管理==================================
export function menuList(params) {
    return axios.get('/tansci/menu/list', { params: params });
}

// =================角色管理============================
export function rolePage(params) {
    return axios.get('/tansci/role/page', { params: params });
}

export function roleList(params) {
    return axios.get('/tansci/role/list', { params: params });
}

export function delRole(params) {
    return axios.get('/tansci/role/del', { params: params });
}

export function saveRole(params) {
    return axios.post('/tansci/role/save', params);
}

export function updateRole(params) {
    return axios.post('/tansci/role/update', params);
}

export function menuRoleList(params) {
    return axios.get('/tansci/role/menuRoleList', { params: params });
}

export function menuRoleAdd(params) {
    return axios.post('/tansci/role/menuRoleAdd', params);
}

export function userRoleInfo(params) {
    return axios.get('/tansci/role/userRoleInfo', { params: params });
}

export function userRoleAdd(params) {
    return axios.post('/tansci/role/userRoleAdd', params);
}

// ====================组织机构=========================
export function orgList(params) {
    return axios.get('/tansci/org/list', { params: params });
}