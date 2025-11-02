/**
 * CustomerAddressBodyViewModel
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.address.CustomerAddressBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerAddressBodyViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel'
	],

	stores: {
		customerOriginGroupStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerOriginGroupList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'

				}
			}
		},

		customerOriginListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerOriginList.json',
			proxy: {
				extraParams: {
					customerOriginGroupId: '{selectedCustomerGroup.' + BC.ToMetadata.KeyValueOTO.fields.id.name + '}',
					mandantContext: '{mandantContext}'
				}
			}
		},

		customerTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		},

		emailSupportTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		customerOriginGroupModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerOriginGroupModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		customerFaxModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.viewCustomerFaxPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		customerEmailModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.viewCustomerEmailPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		customerPhoneModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.viewCustomerPhonePermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		// customerTypeModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
		// 	'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerTypeModificationPermissionLevel.name,
		// 	BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		// ),

		customerTypeModeBehavior: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			var customerAddressData = get('customerAddressData'),
				customerTypeModificationPermissionLevel = Ext.isObject(customerAddressData) ? customerAddressData.customerTypeModificationPermissionLevel : null;

			return customerTypeModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name  ?
				BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
		},

		customerOriginListModeBehavior: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			var customerAddressData = get('customerAddressData'),
				selectedCustomerGroup = get('selectedCustomerGroup'),
				customerOriginModificationPermissionLevel = Ext.isObject(customerAddressData) ? customerAddressData.customerOriginModificationPermissionLevel : null;

			return customerOriginModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name && selectedCustomerGroup ?
				BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
		},

		noEmailReasonModeBehavior: {
			bind: '{customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.email.name + '}',
			get: function (email) {
				return Ext.isEmpty(email) ? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		},

		emailSupportTypeModeBehavior: {
			bind: '{customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.email.name + '}',
			get: function (email) {
				return Ext.isEmpty(email) ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
			}
		},

		fieldDescriptorList: {
			bind: '{customerAddressData}',
			/**
			 * @param{PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			get:function (customerAddressData) {
				return Ext.isObject(customerAddressData) ? customerAddressData.fieldDescriptorList : null;
			}
		}
	},

	data: {
		selectedCustomerGroup: null,
		selectedCustomerOrigin: null
	}
});