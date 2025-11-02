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
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel',
		'PSAFS.modelGen.customer.CustomerDvlaOTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {
		customerCountryStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCountryList.json'
		},

		customerOriginListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerOriginList.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					customerCareType: '{selectedCustomerCareType.' + BC.ToMetadata.KeyValueOTO.fields.id.name + '}'
				}
			}
		},

		customerBusinessTypeStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerBusinessTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					customerCareType: '{selectedCustomerCareType.' + BC.ToMetadata.KeyValueOTO.fields.id.name + '}'
				}
			}
		},

		customerTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		},
		customerCareTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		},
		customerDvlaStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.CustomerDvlaOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		languageStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableLanguageList.json'
		},
	},

	formulas: {


		customerCareTypeModificationButtonMb: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			var customerAddressData = get('customerAddressData'),
				customerTypeModificationPermissionLevel = Ext.isObject(customerAddressData) ? customerAddressData.customerCareTypeModificationPermissionLevel : null;

			return customerTypeModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name ?
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		},

		customerOriginListModeBehavior: function (get) {
			/**
			 * @type{PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			const customerAddressData = get('customerAddressData');
			const selectedCareType = get('selectedCustomerCareType'),
				customerOriginModificationPermissionLevel = Ext.isObject(customerAddressData) ? customerAddressData.customerOriginFieldPermissionLevel : null;

			return customerOriginModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name && selectedCareType
				? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
		},

		customerBusinessTypeModeBehavior: function (get) {
			const selectedCareType = get('selectedCustomerCareType');
			return selectedCareType ? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
		},

		leaserModeBehavior: function (get) {
			const customerBusinessType = get('selectedCustomerBusinessType');
			const r = (customerBusinessType)
				? (BC.utils.BehaviorUtils.isEnabled(customerBusinessType.get('leaserFieldPermissionLevel')))
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
				: (BC.utils.BehaviorUtils.isEnabled(get('customerAddressData.isLeaserFieldPermissionLevel')))
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
			return r;
		},
		leaserTypeModeBehavior: function (get) {
			const isLeaser = get('customerAddressData.leaser')
			return isLeaser ? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		},
		tcoCodeModeBehavior: function (get) {
			const isLeaser = get('customerAddressData.leaser'),
				tcoCodeFieldPermissionLevel = get('customerAddressData.tcoCodeFieldPermissionLevel');
			return isLeaser ?
				BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(
					tcoCodeFieldPermissionLevel,
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly)
				: BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(
					tcoCodeFieldPermissionLevel,
					BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		},

		customerDvlaFieldPermissionLevel: function (get) {
			/** @type{PSAFS.customer.CustomerAddressDataOTO} customerAddressData */
			const customerAddressData = get('customerAddressData');
			const permission = (customerAddressData) ? customerAddressData.customerDvlaListFieldPermissionLevel : null;
			return (!permission || permission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
				? BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
				: BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
		},

		customerDvlaModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerDvlaListFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		customerDvlaRemoveBtnModeBehaviour: function (get) {
			const customerDvlaModeBehavior = get('customerDvlaModeBehavior'),
				customerDvlaGridSelection = get('customerDvlaGridSelection');
			if (Ext.isEmpty(customerDvlaGridSelection)) {
				return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
			} else {
				return customerDvlaModeBehavior;
			}
		}
	},

	data: {
		selectedCustomerCareType: null,
		selectedCustomerBusinessType: null,
		selectedCustomerOrigin: null,
		selectedCustomerCountry: null,
		customerDvlaGridSelection: null,
		customerDvlaDialogRecord: null
	}
});