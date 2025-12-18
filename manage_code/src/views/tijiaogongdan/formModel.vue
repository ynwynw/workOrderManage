<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="60%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="12">
						<el-form-item label="工单编号" prop="gongdanbianhao">
							<el-input class="list_inp" v-model="form.gongdanbianhao" placeholder="工单编号"
                                type="text"
								:readonly="!isAdd||disabledForm.gongdanbianhao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="标题" prop="biaoti">
							<el-input class="list_inp" v-model="form.biaoti" placeholder="标题"
                                type="text"
								:readonly="!isAdd||disabledForm.biaoti?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="状态" prop="zhuangtai2">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.zhuangtai2?true:false"
								v-model="form.zhuangtai2" 
								placeholder="请选择状态"
								>
								<el-option v-for="(item,index) in zhuangtai2Lists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="优先级" prop="youxianji">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.youxianji?true:false"
								v-model="form.youxianji" 
								placeholder="请选择优先级"
								>
								<el-option v-for="(item,index) in youxianjiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="创建时间" prop="chuangjianshijian">
							<el-date-picker
								class="list_date"
								v-model="form.chuangjianshijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.chuangjianshijian?true:false"
								placeholder="请选择创建时间" />
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="更新时间" prop="gengxinshijian">
							<el-date-picker
								class="list_date"
								v-model="form.gengxinshijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.gengxinshijian?true:false"
								placeholder="请选择更新时间" />
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="关闭时间" prop="guanbishijian">
							<el-date-picker
								class="list_date"
								v-model="form.guanbishijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.guanbishijian?true:false"
								placeholder="请选择关闭时间" />
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="用户" prop="yonghu">
							<el-input class="list_inp" v-model="form.yonghu" placeholder="用户"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="部门" prop="bumen">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.bumen?true:false"
								v-model="form.bumen" 
								placeholder="请选择部门"
								>
								<el-option v-for="(item,index) in bumenLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="描述" prop="miaoshu">
							<el-input v-model="form.miaoshu" placeholder="描述" type="textarea"
							:readonly="!isAdd||disabledForm.miaoshu?true:false"
							/>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'tijiaogongdan'
	const formName = '提交工单'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        gongdanbianhao : false,
        biaoti : false,
        miaoshu : false,
        zhuangtai2 : false,
        youxianji : false,
        chuangjianshijian : false,
        gengxinshijian : false,
        guanbishijian : false,
        yonghu : false,
        bumen : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		gongdanbianhao: [
		],
		biaoti: [
		],
		miaoshu: [
		],
		zhuangtai2: [
		],
		youxianji: [
		],
		chuangjianshijian: [
		],
		gengxinshijian: [
		],
		guanbishijian: [
		],
		yonghu: [
		],
		bumen: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//状态列表
	const zhuangtai2Lists = ref([])
	//优先级列表
	const youxianjiLists = ref([])
	//部门列表
	const bumenLists = ref([])

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			gongdanbianhao: '',
			biaoti: '',
			miaoshu: '',
			zhuangtai2: '处理中',
			youxianji: '',
			chuangjianshijian: '',
			gengxinshijian: '',
			guanbishijian: '',
			yonghu: '',
			bumen: '',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
			form.value.chuangjianshijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='gongdanbianhao'){
					form.value.gongdanbianhao = row[x];
					disabledForm.value.gongdanbianhao = true;
					continue;
				}
				if(x=='biaoti'){
					form.value.biaoti = row[x];
					disabledForm.value.biaoti = true;
					continue;
				}
				if(x=='miaoshu'){
					form.value.miaoshu = row[x];
					disabledForm.value.miaoshu = true;
					continue;
				}
				if(x=='zhuangtai2'){
					form.value.zhuangtai2 = row[x];
					disabledForm.value.zhuangtai2 = true;
					continue;
				}
				if(x=='youxianji'){
					form.value.youxianji = row[x];
					disabledForm.value.youxianji = true;
					continue;
				}
				if(x=='chuangjianshijian'){
					form.value.chuangjianshijian = row[x];
					disabledForm.value.chuangjianshijian = true;
					continue;
				}
				if(x=='gengxinshijian'){
					form.value.gengxinshijian = row[x];
					disabledForm.value.gengxinshijian = true;
					continue;
				}
				if(x=='guanbishijian'){
					form.value.guanbishijian = row[x];
					disabledForm.value.guanbishijian = true;
					continue;
				}
				if(x=='yonghu'){
					form.value.yonghu = row[x];
					disabledForm.value.yonghu = true;
					continue;
				}
				if(x=='bumen'){
					form.value.bumen = row[x];
					disabledForm.value.bumen = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			form.value.zhuangtai2='处理中'
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('yonghu')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghu = json.yonghu
				disabledForm.value.yonghu = true;
			}
			if(json.hasOwnProperty('bumen')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.bumen = json.bumen
				disabledForm.value.bumen = true;
			}
		})
		zhuangtai2Lists.value = "已关闭,处理中".split(',')
		youxianjiLists.value = "低,中,高".split(',')
		context?.$http({
			url: `option/bumen/bumen`,
			method: 'get'
		}).then(res=>{
			bumenLists.value = res.data.data
		})
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {
				}
				//日期选择器
				.list_date {
				}
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
				// 长文本
				.el-textarea__inner {
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
