/**
 * Customer Car Bonus Application Detail Dialog ViewModel
 *
 * @author adam.dressler
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCarBonusApplicationDetailDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.LocalGridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel',
		'PSAFS.modelGen.system.ExternalBankProductOTOModel'
	],

	data: {
		carBonusApplicationId: null,
		carBonusRecord: {
			dealer: {
				id: null
			}
		},
		dealerId: null,
		carBonusDlgMode: BC.utils.BehaviorUtils.modes.view,
		isSalesContractDateValid: false,
		minimalDiscount: null,
		workflowData: null,
		externalCarValidationPending: false,
		doSaveAfterSuccessfulExternalCarValidation: false,
		viewExternalBankProductListPermissionLevel: null
	},

	stores: {
		dealerComboStore: {
			type: 'bcKeyValueStore',
			url: 'car/readCarBonusApplicationDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					query: null,
					mandantContext: '{mandantContext}'
				}
			}
		},
		financingTypeStore: {
			type: 'bcKeyValueStore',
			proxy: undefined,
			queryMode: 'local'
		},
		carBonusApplicationOrdersStore: {
			type: 'bcKeyValueStore',
			url: 'car/findCarBonusApplicationOrders.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					searchPattern: null,
					customerId: '{customerId}',
					mandantContext: '{mandantContext}',
					dealerId: '{carBonusRecord.dealer.id}'
				}
			}
		},
		bankProductStore: {
			type: 'bcLocalGridStore',
			model: 'PSAFS.modelGen.system.ExternalBankProductOTOModel'
		}
	},

	formulas: {
		recalculatePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.carBonusApplicationRecalculationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		carBonusEditPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.carBonusApplicationModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		carOrderPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.carOrderModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			null
		),
		carBonusDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.carBonusApplicationDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		carBonusDealerModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.dealerModificationPermissionLevel.name, // view
			BC.utils.BehaviorUtils.behaviors.DISABLED, // edit
			null, // create
			null
		),
		externalBankProductListPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.viewExternalBankProductListPermissionLevel.name
		),

		bonusListContainerHeight: {
			bind: '{externalBankProductListPermission}',
			get: function (permission) {
				return permission.name === BC.utils.BehaviorUtils.behaviors.HIDDEN.name ? 250 : 120
			}
		},

		isCustomerSpecialBonusHidden: {
			bind: '{carBonusRecord.customerContractSpecialBonusSupported}',
			get: function (isSpecialBonusSupported) {
				return !isSpecialBonusSupported
			}
		},
		dealerComboModeBehavior: {
			bind: {
				behavior: '{carBonusDealerModificationPermission}',
				carOrder: '{carBonusRecord.carOrder}',
				mode: '{carBonusDlgMode}'
			},
			get: function (data) {
				return data.carOrder ? BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.DISABLED.name) : data.behavior
			}
		},
		customerContractCarModelComboDisabled: {
			bind: {
				mode: '{carBonusDlgMode}',
				isSalesContractDateValid: '{isSalesContractDateValid}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return true
				}

				return !data.isSalesContractDateValid
			}
		},
		discountFieldDisabled: {
			bind: {
				mode: '{carBonusDlgMode}',
				customerContractCarModel: '{carBonusRecord.customerContractCarModel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return true
				}

				return Ext.isEmpty(data.customerContractCarModel)
			}
		}
	}
});