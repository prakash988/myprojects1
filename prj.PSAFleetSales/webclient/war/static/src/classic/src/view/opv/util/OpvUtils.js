/**
 * @author adam.dressler
 * @since 29.03.2018
 */

Ext.define('PSAFS.view.opv.util.OpvUtils', {

	requires: [
		'BC.EnumMetadata',
		'BC.utils.MessageUtils',
		'Ext.window.MessageBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.opv.CustomerFlowSelectionDialog'
	],

	singleton: true,

	// call function to create config for each possible OPV workflow
	resolveOpvWorkFlowType: function (workflowData) {
		workflowData = workflowData || {};
		var workflowType = workflowData.externalData.workflowType;

		this.workflowData = workflowData;

		if (Ext.isFunction(this[workflowType])) {
			this[workflowType](workflowData);
		}else{
			console.log('workflow type ' +  workflowType + ' is not a function' )
		}
	},

	// execute OPV workflow based on config
	resolveOpvWorkFlow: function (config) {
		Ext.create('PSAFS.view.main.Main');

		if (config.startTab){
			PSAFS.view.main.MainTabPanel.openTab({
				xtype: config.startTab,
				viewModel: {
					data: config.data
				}
			})
		}

		if (config.dialog) {
			config.dialog.opvData = config.data;
			config.dialog.workflowData = this.workflowData;
			config.dialog.show();
		}
	},

	initCustomerDetailWorkflow: function (openCarBonusApplicationDlg, defaultActiveTabPermissionName, customerWorkflowCode) {
		var config = {},
			externalSystemParams = this.externalSystemParams;

		config.startTab = 'psafsCustomerDetailTab';
		config.data = {
			workflowData: this.workflowData,
			customerWorkflowCode: customerWorkflowCode || null,
			externalSystemParams: externalSystemParams || {},
			customerId: this.workflowData.externalData.customerId,
			customerContractId: this.workflowData.externalData.customerContractId,
			carBonusApplicationId: this.workflowData.externalData.carBonusApplicationId,
			mandantContext: BC.userContext,
			defaultActiveTabPermissionName: defaultActiveTabPermissionName || PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name,
			openCarBonusApplicationDlg: openCarBonusApplicationDlg
		};

		return config
	},

	UNKNOWN_OPV_CUSTOMER_IDENT: function (workflowData) {
		var opvConfig = {
			starTab: null,
			dialog: PSAFS.view.opv.CustomerFlowSelectionDialog,
			data: {
				workflowData: this.workflowData,
				customerCreation: workflowData.customerCreationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
				customerViewing: false
			}
		};

		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_EMPTY: function () {
		BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.opv.msg.OPVCUSTOMERIDENTFOUNDANDBUSINESSCUSTOMERNUMBEREMPTY, BC.userContext);
		var opvConfig = this.initCustomerDetailWorkflow();
		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_ALREADY_FILLED: function (workflowData) {
		BC.utils.MessageUtils.showWarning(
			Ext.String.format(PSAFS.i18n.text.opv.msg.OPVCUSTOMERIDENTFOUNDANDBUSINESSCUSTOMERNUMBERALREADYFILLED, workflowData.externalData.businessCustomerNumber)
		);

		var opvConfig = this.initCustomerDetailWorkflow();
		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_HAS_BEEN_DELETED: function (workflowData) {
		var opvConfig = {
			starTab: null,
			dialog: PSAFS.view.opv.CustomerFlowSelectionDialog,
			data: {
				customerCreation: workflowData.customerCreationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
				customerViewing: true,
				customerName: workflowData.customerName,
				businessCustomerNumber: workflowData.businessCustomerNumber
			}
		};

		BC.utils.MessageUtils.showInfo(
			Ext.String.format(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTINVALIDDEALER, workflowData.externalData.businessCustomerNumber)
		);

		this.resolveOpvWorkFlow(opvConfig)
	},

	UNKNOWN_OPV_BUSINESS_CUSTOMER_NUMBER: function (workflowData) {
		var opvConfig = {
			startTab: 'psafsCustomerBrowseTab'
		};

		BC.utils.MessageUtils.showInfo(
			Ext.String.format(PSAFS.i18n.text.opv.msg.UNKNOWNOPVBUSINESSCUSTOMERNUMBER, workflowData.externalData.opvBusinessCustomerNumber)
		);

		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_INVALID_DEALER: function (workflowData) {
		var opvConfig = {
			starTab: null
		};

		BC.utils.MessageUtils.showInfo(
			Ext.String.format(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTINVALIDDEALER, workflowData.externalData.businessCustomerNumber)
		);

		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND: function () {
		var opvConfig = this.initCustomerDetailWorkflow();
		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_CAR_BONUS_APPLICATION_ALREADY_EXISTS_FOR_ANOTHER_DEALER: function () {
		var opvConfig = {
			starTab:  null
		};

		BC.utils.MessageUtils.showInfo(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTCARBONUSAPPLICATIONALREADYEXISTSFORANOTHERDEALER, BC.userContext);
		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_CAR_BONUS_APPLICATION_ALREADY_EXISTS_FOR_ANOTHER_CUSTOMER: function (workflowData) {
		var opvConfig = {
			starTab: null
		};

		BC.utils.MessageUtils.showInfo(
			Ext.String.format(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTCARBONUSAPPLICATIONALREADYEXISTSFORANOTHERCUSTOMER, workflowData.externalData.businessCustomerNumber)
		);

		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_MORE_CAR_BONUS_APPLICATIONS: function () {
		var opvConfig = this.initCustomerDetailWorkflow(false, PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name, PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION.name);

		BC.utils.MessageUtils.showInfo(PSAFS.i18n.text.opv.msg.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_MORE_CAR_BONUS_APPLICATIONS, BC.userContext);

		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_AND_CAR_BONUS_APPLICATION_ALREADY_EXISTS: function () {
		var opvConfig = this.initCustomerDetailWorkflow(false, PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name, PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION.name);

		this.resolveOpvWorkFlow(opvConfig);
		BC.utils.MessageUtils.showInfo(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDANDCARBONUSAPPLICATIONALREADYEXISTS, BC.userContext);
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_NO_VALID_CUSTOMER_CONTRACT: function () {
		 var opvConfig = this.initCustomerDetailWorkflow(false, PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name, PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name);
		 this.resolveOpvWorkFlow(opvConfig);

		// Our BC utils cannot display more than one message boxes at once...
		var alert = Ext.create({
			xtype: 'messagebox'
		});

		alert.show({
			buttons:1,
			context:{mandantContext: BC.userContext},
			fn:undefined,
			icon:"x-message-box-info",
			modal:true,
			msg:PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTNOVALIDCUSTOMERCONTRACT,
			title:"Info"
		});
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_AND_CAR_BONUS_APPLICATION_CAN_BE_CREATED: function () {
		var opvConfig = this.initCustomerDetailWorkflow(true, PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name, PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name);
		this.resolveOpvWorkFlow(opvConfig)
	},

	OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_CAR_BONUS_APPLICATIONS_ARE_NOT_ACCESSIBLE: function () {
		var opvConfig = this.initCustomerDetailWorkflow();
		this.resolveOpvWorkFlow(opvConfig);
		BC.utils.MessageUtils.showInfo(PSAFS.i18n.text.opv.msg.OPVBUSINESSCUSTOMERNUMBERFOUNDBUTCARBONUSAPPLICATIONSARENOTACCESSIBLE, BC.userContext);
	}
});