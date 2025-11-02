/**
 * CustomerCarBonus FinancingData ViewModel
 *
 * @author petr.darbujan
 * @since 27.12.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingDataViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCarBonusFinancingDataViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata'
	],

	stores: {
		financingProvidersStore: {
			type: 'bcKeyValueStore',
			url: 'system/readFinancingProviders.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					financingProviderContext: PSAFS.EnumMetadata.system.FinancingProviderContext.constants.CAR_BONUS_APPLICATION.name,
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		noneTextHidden: function (get) {
			var financingData = get('financingData');
			return (financingData && financingData.financingType)
				? financingData.financingType.id !== PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.NONE.name
				: true;
		},

		firstRadioGroupValue: function (get) {
			var financingData = get('financingData'),
				r = null;

			if (financingData && financingData.financingType) {
				if (financingData.financingType.id === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.BANK_PRODUCT.name) {
					r = 'yes'
				}
				if (financingData.financingType.id === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name ||
					financingData.financingType.id === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name) {
					r = 'no'
				}
			}
			return r;
		},

		secondRadioGroupValue: function (get) {
			var financingType = get('financingType'),
				r = null;

			if (financingType === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name) {
				r = PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name
			}
			if (financingType === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name) {
				r = PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name
			}
			return r;
		},

		secondRadioGroupBehavior: function (get) {
			var financingType = get('financingType'),
				carBonusDlgMode = get('carBonusDlgMode'),
				cFinancingType = PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants;
			r = BC.utils.BehaviorUtils.behaviors.HIDDEN;

			if (financingType === cFinancingType.FINANCING_PROVIDER.name ||
				financingType === cFinancingType.OTHER.name ||
				financingType === 'none') {
				(carBonusDlgMode === BC.utils.BehaviorUtils.modes.view)
					? r = BC.utils.BehaviorUtils.behaviors.DISABLED
					: r = BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
			return r;
		},

		bankProductNumberBehavior: function (get) {
			var financingType = get('financingType'),
				carBonusDlgMode = get('carBonusDlgMode'),
				r = BC.utils.BehaviorUtils.behaviors.HIDDEN;

			if (financingType === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.BANK_PRODUCT.name) {
				(carBonusDlgMode === BC.utils.BehaviorUtils.modes.view)
					? r = BC.utils.BehaviorUtils.behaviors.DISABLED
					: r = BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
			return r;
		},

		originalBankProductNumberBehavior: function (get) {
			var financingType = get('financingType'),
				r = BC.utils.BehaviorUtils.behaviors.HIDDEN;

			if (financingType === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.BANK_PRODUCT.name) {
				r = BC.utils.BehaviorUtils.behaviors.ENABLED
			}
			return r;
		},


		financingProviderComboBehavior: function (get) {
			var financingType = get('financingType'),
				carBonusDlgMode = get('carBonusDlgMode'),
				r = BC.utils.BehaviorUtils.behaviors.HIDDEN;

			if (financingType === PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name) {
				(carBonusDlgMode === BC.utils.BehaviorUtils.modes.view)
					? r = BC.utils.BehaviorUtils.behaviors.DISABLED
					: r = BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
			return r;
		}
	},


	data: {

		/** @type {PSAFS.car.CarBonusApplicationFinancingDataOTO / null} */
		financingData: null,

		financingType: null,

		/** @type {boolean} */
		secondRadioGroupContainerHidden: true
	}
});