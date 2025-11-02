/**
 * CustomerDetails Tab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 11-07-2017
 */
Ext.define('PSAFS.view.customer.CustomerDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	stores: {},

	formulas: {

		customerDeletionBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerDeletionPermissionLevel.name
		),

		customerReportBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerReportPermissionLevel.name
		),


		isCustomerPhoneHidden: function (get) {
			/** @type{PSAFS.customer.CustomerDetailOTO} */
			const customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewCustomerPhonePermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},

		isCustomerMainPersonHidden: function (get) {
			/** @type{PSAFS.customer.CustomerDetailOTO} */
			const customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewCustomerMainCustomerPersonPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},

		customerCareTypeBehavior: function (get) {
			const context = get('mandantContext'),
				viewCustomerCareDataPermissionLevel = Ext.isObject(get('customerDetailData')) ?
					get('customerDetailData').viewCustomerCareDataPermissionLevel : null;

			return viewCustomerCareDataPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name ? BC.utils.BehaviorUtils.behaviors.HIDDEN :
				context === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode ? BC.utils.BehaviorUtils.behaviors.HIDDEN : BC.utils.BehaviorUtils.behaviors.ENABLED
		},

		customerDetailTitle: function (get) {
			const customerNumber = get('customerNumber'),
				customerName = get('customerDetailData.customerLegalName');

			return Ext.isEmpty(customerNumber) ? customerName : customerNumber;
		},

		isRemainingValidityCounterHidden: function (get) {
			/** @type{PSAFS.customer.CustomerDetailOTO} */
			const customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewCustomerProtocolStatistics === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},
	},

	data: {
		customerId: null,
		marketId: null,
		customerPersonId: null,
		defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProtocolListPermissionLevel.name,
		//for Bonus Payment Browse Sub tab---------------
		protocolId: null,
		bonusId: null,

		//private ------------------------------------------------
		activeTab: 0,
		customerDetailData: null,
		customerNumber: null,
		otherMandantCustomerLink: null,

		dialogMode: BC.utils.BehaviorUtils.modes.edit,
		//-----------
		applicationAdvertisingSubsidyId: null,
		contactPersonDlgOnShow: false
	}
});
