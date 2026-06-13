import axios from '../utils/axios'

// ==================报修单管理=============================
/**
 * 报修单分页（管理员）
 * @param {*} params
 * @returns
 */
export function repairPage(params) {
    return axios.get('/tansci/repair/page', { params: params });
}

/**
 * 我的报修单（学生）
 * @param {*} params
 * @returns
 */
export function myRepair(params) {
    return axios.get('/tansci/repair/my', { params: params });
}

/**
 * 报修单详情
 * @param {*} params
 * @returns
 */
export function repairDetail(id) {
    return axios.get('/tansci/repair/detail/' + id);
}

/**
 * 提交报修单
 * @param {*} params
 * @returns
 */
export function saveRepair(params) {
    return axios.post('/tansci/repair/save', params);
}

/**
 * 修改报修单
 * @param {*} params
 * @returns
 */
export function updateRepair(params) {
    return axios.post('/tansci/repair/update', params);
}

/**
 * 修改报修单状态
 * @param {*} params
 * @returns
 */
export function updateRepairStatus(params) {
    return axios.post('/tansci/repair/status', params);
}

/**
 * 删除报修单
 * @param {*} params
 * @returns
 */
export function delRepair(params) {
    return axios.get('/tansci/repair/del', { params: params });
}
