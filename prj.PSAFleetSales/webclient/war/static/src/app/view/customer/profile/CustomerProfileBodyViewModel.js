/**
 * Customer Profile Body ViewModel
 *
 * @author petr.darbujan
 * @since 05.03.2018
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerProfileBodyViewModel',

	requires: [
		'PSAFS.EnumMetadata'
	],

	uses: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel'
	],

	stores: {
		customerBranchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerBranchList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			},
			listeners: {
				load: 'onBranchStoreLoad'
			}
		},

		customerFinancingTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'system/readFinancingTypeList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		customerFinancingProviderStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'system/readFinancingProviderList.json',
			proxy: {
				extraParams: {
					financingTypeId: '{financingTypeId}',
					mandantContext: '{mandantContext}'
				}
			}
		},

		vehicleSegmentStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		customerProfileChangeInfo: {
			bind: '{customerProfileData}',
			/**
			 * @param {PSAFS.customer.CustomerProfileDataOTO} data
			 * @returns {string}
			 */
			get: function (data) {
				return (data && data.customerProfileChangedAt && data.customerProfileChangedByUserName)
					? Ext.String.format('{0} {1}, {2}',
						PSAFS.i18n.text.customer.profile.field.value.LASTACTUALIZATION,
						data.customerProfileChangedAt.split(' ')[0],
						data.customerProfileChangedByUserName)
					: '';
			}
		},

		customerVehicleChangeInfo: {
			bind: '{customerProfileData}',
			/**
			 * @param {PSAFS.customer.CustomerProfileDataOTO} data
			 * @returns {string}
			 */
			get: function (data) {
				return (data && data.vehicleSegmentChangedAt && data.vehicleSegmentChangedByUserName)
					? Ext.String.format('{0} {1}, {2}',
						PSAFS.i18n.text.customer.profile.field.value.LASTACTUALIZATION,
						data.vehicleSegmentChangedAt.split(' ')[0],
						data.vehicleSegmentChangedByUserName)
					: '';
			}
		},

		userContextLabel: {
			bind: '{mandantContext}',
			get: function (mandantContext) {
				return (mandantContext === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode)
					? PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.name
					: (mandantContext === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode)
					? PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.name
					: PSAFS.EnumMetadata.system.Mandant.constants.DS.name;
			}
		},

		financingTypeId: {
			bind: '{selectedFinancingType}',
			get: function (selectedFinancingType) {
				return Ext.isObject(selectedFinancingType) ? selectedFinancingType.id : null;
			}
		},

		financingProviderModeBehavior: {
			bind: '{selectedFinancingType}',
			get: function (selectedFinancingType) {
				var selectedData = Ext.isEmpty(selectedFinancingType) ? null : selectedFinancingType.getData();

				return Ext.isEmpty(selectedFinancingType) ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					selectedData.cash ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
			}
		},

		cBranchComboModeBehavior: {
			bind: '{mandantContext}',
			get: function (context) {
				return (context === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode
					|| context === PSAFS.EnumMetadata.system.Mandant.constants.DS.itemCode)
					? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			}
		},

		pBranchComboModeBehavior: {
			bind: '{mandantContext}',
			get: function (context) {
				return context === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode ? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			}
		}
	},

	data: {
		customerProfileData: null,
		customerProfileChangeInfo: null,
		fieldDescriptorList: null,
		selectedFinancingType: null,
		selectedFinancingProvider: null,
		estimatedTotalCountModeBehavior: null,
		estimatedMandantCountModeBehavior: null
	}
});