/**
 * Bonus Configuration Sub Tab View Model
 *
 * @author bretislav.kindl
 * @since 12.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusConfigurationSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel',
		'PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel'
	],

	stores: {
		calculationTypeStore: {
			type: 'bcKeyValueStore',
			url: 'bonus/getAvailableCalculationTypeList.json',
			proxy: {
				extraParams: {
					bonusId: '{bonusConfigurationSubTabData.bonusId}'
				}
			},
			tContext: '{tContext}'
		},

		bonusLevelStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel',
			proxy: {
				type: 'memory',
			}
		},

		bonusCarModelStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel',
			proxy: {
				type: 'memory',
			}
		},

		carModelComboStore: {
			type: 'bcStore',
			url: 'bonus/getAvailableBonusCarModelList.json',
			proxy: {
				extraParams: {
					bonusId: '{bonusId}',
					excludedCarModelIdList: '{excludedCarModelIdList}'
				}
			}
		}
	},

	formulas: {
		bonusStatusBoxText: function (get) {
			var bonusType = get('bonusConfigurationSubTabData.bonusType'),
				calculationType = get('bonusConfigurationSubTabData.bonusCalculationType'),
				boxText = '';

			if (Ext.isEmpty(bonusType) || !bonusType.hasOwnProperty('id')) {
				return '';
			}
			if (bonusType.id === PSAFS.EnumMetadata.bonus.BonusType.constants.VOLUME.name) {
				boxText = PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel.boxText.VOLUME;
				if (!Ext.isEmpty(calculationType) && calculationType.hasOwnProperty('id')) {
					if (calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.AMOUNT_PER_THRESHOLD.name ||
						calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.AMOUNT_PER_CAR.name) {
						boxText += '<br>' + PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel.boxText.VOLUME_AMOUNT_PER;
					} else if (calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.SOLD_PRICE_PERCENTAGE.name ||
						calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.PRICE_PERCENTAGE.name) {
						boxText += '<br>' + PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel.boxText.VOLUME_PRICE_PERCENTAGE;
					}
				}
			} else if (bonusType.id === PSAFS.EnumMetadata.bonus.BonusType.constants.LUMP.name ||
				bonusType.id === PSAFS.EnumMetadata.bonus.BonusType.constants.RANGE.name) {
				boxText = PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel.boxText.LUMP_RANGE;
				if (!Ext.isEmpty(calculationType) && calculationType.hasOwnProperty('id')) {
					if (calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.AMOUNT_PER_THRESHOLD.name ||
						calculationType.id === PSAFS.EnumMetadata.bonus.BonusCalculationType.constants.AMOUNT_PER_CAR.name) {
						boxText += '<br>' + PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel.boxText.LUMP_RANGE_AMOUNT_PER;
					}
				}
			}

			return boxText;
		},
		bonusLevelGridCreateButtonBehaviour: {
			bind: {
				subTabMode: '{subTabMode}',
				bonusLevelStoreCount: '{bonusLevelStoreCount}',
				maximalBonusLevelCount: '{bonusConfigurationSubTabData.maximalBonusLevelCount}'
			},
			get: function (data) {
				if (data.subTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				return ((data.bonusLevelStoreCount < 0) || (data.bonusLevelStoreCount >= data.maximalBonusLevelCount))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},
		bonusLevelGridDeleteButtonBehaviour: {
			bind: {
				subTabMode: '{subTabMode}',
				bonusLevelStoreCount: '{bonusLevelStoreCount}',
			},
			get: function (data) {
				if (data.subTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				return (data.bonusLevelStoreCount && data.bonusLevelStoreCount > 0)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		bonusCarModelGridDeleteButtonBehaviour: {
			bind: {
				subTabMode: '{subTabMode}',
				selectedBonusCarModelItem: '{selectedBonusCarModelItem}'
			},
			get: function (data) {
				if (data.subTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.selectedBonusCarModelItem !== null && data.selectedBonusCarModelItem.getData().hasOwnProperty('bonusCarModelRemovalPermissionLevel') && data.selectedBonusCarModelItem.getData().bonusCarModelRemovalPermissionLevel !== null) {
					return BC.utils.BehaviorUtils.behaviors[data.selectedBonusCarModelItem.getData().bonusCarModelRemovalPermissionLevel];
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		}
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		/* bonusId: is located in parent VM - BonusDetailViewModel */
		//---------------------------------------------------------------------------

		bonusConfigurationSubTabData: null,
		selectedBonusLevelItem: null,
		selectedBonusCarModelItem: null,
		bonusLevelStoreCount: -1,
		excludedCarModelIdList: []
	}
});