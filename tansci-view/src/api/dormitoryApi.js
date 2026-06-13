import axios from '../utils/axios'

// ==================宿舍信息管理=============================
/**
 * 宿舍分页
 * @param {*} params
 * @returns
 */
export function dormitoryPage(params) {
    return axios.get('/tansci/dormitory/page', { params: params });
}

/**
 * 宿舍列表
 * @param {*} params
 * @returns
 */
export function dormitoryList(params) {
    return axios.get('/tansci/dormitory/list', { params: params });
}

/**
 * 添加宿舍
 * @param {*} params
 * @returns
 */
export function saveDormitory(params) {
    return axios.post('/tansci/dormitory/save', params);
}

/**
 * 修改宿舍
 * @param {*} params
 * @returns
 */
export function updateDormitory(params) {
    return axios.post('/tansci/dormitory/update', params);
}

/**
 * 删除宿舍
 * @param {*} params
 * @returns
 */
export function delDormitory(params) {
    return axios.get('/tansci/dormitory/del', { params: params });
}
