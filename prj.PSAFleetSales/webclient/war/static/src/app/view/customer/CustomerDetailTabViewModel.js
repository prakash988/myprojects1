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
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.modelGen.customer.CustomerKeyValueOTOModel'
	],

	stores: {
		customerStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomersByMandant.json',
			model: 'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					mandant: '{mandant}'
				}
			}
		},

		customerStore2: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomersByMandant.json',
			model: 'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					mandant: '{mandant2}'
				}
			}
		}
	},

	formulas: {

		customerDeletionBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerDeletionPermissionLevel.name
		),

		customerLinkBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOtherMandantLinkingPermissionLevel.name
		),

		carBonusLinkBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.carBonusApplicationCreationPermissionLevel.name
		),

		customerUnlinkBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOtherMandantUnlinkingPermissionLevel.name
		),

		isCustomerPhoneHidden: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			var customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewCustomerPhonePermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},

		isCustomerMainPersonHidden: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			var customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewCustomerMainCustomerPersonPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},

		isLinkedMandantCustomerHidden: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			var customerDetailData = get('customerDetailData'),
				/**
				 *
				 * @type {PSAFS.common.OtherMandantDataLinkOTO} otherMandantCustomerLink
				 */
				otherMandantCustomerLinks = Ext.isObject(customerDetailData) ? customerDetailData.otherMandantCustomerLinks : null;

			return Ext.isObject(otherMandantCustomerLinks) ?
				otherMandantCustomerLinks.dataLinkPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : false
		},

		responsibleSalesAreaUserLabel: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			var customerDetailData = get('customerDetailData');

			return Ext.isObject(customerDetailData) ?
				customerDetailData.viewResponsibleSalesAreaB2bUserPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name ?
					PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER + '/' + PSAFS.i18n.text.common.field.label.B2B_USER :
					PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER : null
		},

		customerCareTypeBehavior: function (get) {
			var context = get('mandantContext'),
				viewCustomerCareDataPermissionLevel = Ext.isObject(get('customerDetailData')) ?
					get('customerDetailData').viewCustomerCareDataPermissionLevel : null;

			return viewCustomerCareDataPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name ? BC.utils.BehaviorUtils.behaviors.HIDDEN :
				context === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode ? BC.utils.BehaviorUtils.behaviors.HIDDEN : BC.utils.BehaviorUtils.behaviors.ENABLED
		},

		customerDetailTitle: function (get) {
			var customerNumber = get('customerNumber'),
				customerName = get('customerDetailData.customerName');

			return Ext.isEmpty(customerNumber) ? customerName : customerNumber;
		},

		customerNumberAndNationalIdent: {
			bind: '{customerDetailData}',
			get: function (customerDetailData) {
				let outputString = "";
				if (!Ext.isEmpty(customerDetailData)) {
					if(!Ext.isEmpty(customerDetailData[PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.businessCustomerNumber.name])){
						outputString = customerDetailData[PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.businessCustomerNumber.name];
					}
					if(!Ext.isEmpty(customerDetailData[PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerNationalIdent.name])){
						outputString += " / ";
						outputString += customerDetailData[PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerNationalIdent.name];
					}
				}
				return outputString;
			}
		}
	},

	data: {
		customerId: null,
		customerPersonId: null,
		defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContactListPermissionLevel.name,

		//private ------------------------------------------------
		activeTab: 0,
		selectedCustomerByMandant: null,
		customerDetailData: null,
		customerNumber: null,
		otherMandantCustomerLink: null,

		dialogMode: BC.utils.BehaviorUtils.modes.edit,
		//-----------
		carBonusApplicationId: null,
		applicationAdvertisingSubsidyId: null,
		isOPV: false,
		contactPersonDlgOnShow: false
	}
});
