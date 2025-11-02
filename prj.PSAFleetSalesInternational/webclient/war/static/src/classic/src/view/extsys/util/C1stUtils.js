/**
 * @author adam.dressler
 * @since 29.03.2018
 */

Ext.define('PSAFS.view.extsys.util.C1stUtils', {

	requires: [
		'BC.utils.MessageUtils',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	singleton: true,

	// call function to create config for each possible C1st workflow
	/**
	 *
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	resolveC1stWorkFlowType: function (workflowData) {
		const me = this,
			workflowType = workflowData.workflowType;

		let workflowFunction;
		if (Ext.isFunction(this[workflowType])) {
			workflowFunction = this[workflowType];
		} else {
			console.log('workflow type ' + workflowType + ' is not a function')
			workflowFunction = Ext.emptyFn;
		}

		if (workflowData.message) {
			Ext.get('loading').fadeOut({
				duration: 100
			});

			BC.utils.MessageUtils.showMsgBox(
				{
					msg: workflowData.message.text,
					type: workflowData.message.messageType
				}, workflowFunction.bind(me, workflowData));
		} else {
			workflowFunction(workflowData);
		}

	},

	initCustomerDetailWorkflow: function (customerId, defaultActiveTabPermissionName) {
		const config = {},
			startTab = PSAFS.MainTabPanel.openCustomerDetailTab.bind(this, customerId, defaultActiveTabPermissionName);
		config.callbacks = [startTab];

		return config
	},

	/**
	 * @link {PSAFS.EnumMetadata.extsys.C1stWorkflowType.constants.HOME} the function name has to be equal to the enum-item-name
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	HOME: function (workflowData) {
		Ext.create('PSAFS.view.main.Main');
	},

	/**
	 * @link {PSAFS.EnumMetadata.extsys.C1stWorkflowType.constants.CUSTOMER_PROTOCOLS} the function name has to be equal to the enum-item-name
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	CUSTOMER_PROTOCOLS: function (workflowData) {
		Ext.create('PSAFS.view.main.Main');
		PSAFS.MainTabPanel.openCustomerDetailTab(workflowData.customerId, PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProtocolListPermissionLevel.name);
	},

	/**
	 * @link {PSAFS.EnumMetadata.extsys.C1stWorkflowType.constants.LOGOUT} the function name has to be equal to the enum-item-name
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	LOGOUT: function (workflowData) {
		BC.utils.RequestUtils
			.ajax({
				url: 'login/logout.json',
				method: 'GET'
			})
			.then(function (result) {
				if (result.success) {
					//location.reload();
				}
			})
			.done();
	},

	/**
	 * @link {PSAFS.EnumMetadata.extsys.C1stWorkflowType.constants.PROTOCOL} the function name has to be equal to the enum-item-name
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	PROTOCOL: function (workflowData) {
		Ext.create('PSAFS.view.main.Main');
		PSAFS.MainTabPanel.openProtocolDetailTab(workflowData.protocolId);
	},

	/**
	 * @link {PSAFS.EnumMetadata.extsys.C1stWorkflowType.constants.PROTOCOL} the function name has to be equal to the enum-item-name
	 * @param {PSAFS.extsys.C1stWorkflowDataOTO} workflowData
	 */
	PROTOCOL_SOLICITATION: function (workflowData) {
		Ext.create('PSAFS.view.main.Main');
		PSAFS.MainTabPanel.openProtocolSolicitationDetailTab(workflowData.customerId, workflowData.dealerId, BC.utils.BehaviorUtils.modes.create);
	}

});