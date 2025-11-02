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
		'BC.EnumMetadata',
		'BC.data.Store',
		'BC.store.PrimitiveValueStore',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolSegmentItemOTOModel',
		'PSAFS.modelGen.customer.CustomerKeyValueOTOModel'
	],

	uses: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n'
	],

	stores: {
		customerCurrencyStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCurrencyList.json'
		},

		customerFinancingTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'system/readFinancingTypeList.json'
		},

		vehicleSegmentStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.CustomerCarPoolSegmentItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		yearComboStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory'
			}
		},

		carPoolProfileLeaserStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel',
			proxy: {
				type: 'memory'
			},
			listeners: {
				datachanged: 'carPoolProfileLeaserRecalculateTotal'
			}
		},

		leaserLegalNameStore: {
			type: 'bcKeyValueStore',
			url: 'customer/findLeasers.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
			proxy: {
				extraParams: {
					customerId: '{customerProfileData.customerId}',
					excludedCustomerIdList: '{leaserExcludedCustomerIdList}',
				}
			}
		},

		leaserPersonNameStore: {
			type: 'bcKeyValueStore',
			url: 'customer/findLeaserPersons.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerProfileData.customerId}',
					leaserId: '{leaserLegalNameDialogSelect.id}',
				}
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

		customerCarPoolProfileDisabled: {
			bind: {
				mode: '{profileSlaveTabMode}',
				profileData: '{customerCarPoolProfileData}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				} else {
					return (data.profileData.customerCarPoolProfileDataModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
				}
			}
		},

		totalExactValue: {
			bind: {
				totalExactSum: '{totalExactSum}',
				totalEstimatedSum: '{totalEstimatedSum}'
			},
			get: function (data) {
				if (data.totalExactSum && !data.totalEstimatedSum) {
					return data.totalExactSum;
				} else {
					return '';
				}
			}
		},

		totalEstimatedValue: {
			bind: {
				totalExactSum: '{totalExactSum}',
				totalEstimatedSum: '{totalEstimatedSum}'
			},
			get: function (data) {
				let r;
				if (data.totalEstimatedSum) {
					if (data.totalExactSum) {
						r = data.totalEstimatedSum + data.totalExactSum;
					} else {
						r = data.totalEstimatedSum;
					}
					this.set('initialTotalEstimated', null);
				} else {
					r = (data.totalExactSum) ? null : this.get('initialTotalEstimated');
				}
				return (r) ? r : '';
			}
		},

		estimatedTotalCountModeBehaviorTotal: {
			bind: {
				totalExactSum: '{totalExactSum}',
				totalEstimatedSum: '{totalEstimatedSum}'
			},
			get: function (data) {
				if ((data.totalEstimatedSum == null || data.totalEstimatedSum === 0) && (data.totalExactSum == null || data.totalExactSum === 0)) {
					return BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
				} else {
					return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}
			}
		},

		leaserGridRemoveBtnBehaviour: {
			bind: {
				carPoolProfileLeaserSelection: '{carPoolProfileLeaserSelection}',
				mode: '{profileSlaveTabMode}',
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				return Ext.isEmpty(data.carPoolProfileLeaserSelection) ? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},

		carPoolProfileLeaserMB: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.customerCarPoolProfileLeaserPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		)
	},

	data: {
		customerProfileData: null,
		fieldDescriptorList: null,

		customerCarPoolProfileData: null,
		customerCarPoolProfileFieldDescriptorList: null,

		yearComboSelect: null,

		totalExactSum: null,
		totalEstimatedSum: null,
		initialTotalEstimated: null,

		customerProfileChangeInfo: null,
		selectedFinancingType: null,
		selectedCurrency: null,

		carPoolProfileLeaserSelection: null,
		carPoolProfileLeaserSelectionDialog: null,
		leaserLegalNameDialogSelect: null,
		leaserPersonNameDialogSelect: null,
		leaserExcludedCustomerIdList: null,
		carPoolProfileLeaserGridTotalCarCount: null,

		isScoringInfoFieldsetRendered: null,
	}
});