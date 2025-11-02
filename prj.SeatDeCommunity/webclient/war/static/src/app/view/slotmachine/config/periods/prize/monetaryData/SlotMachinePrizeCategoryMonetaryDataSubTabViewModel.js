/**
 *
 * @author adam.dressler
 * @since 29.05.2019
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeCategoryMonetaryDataSubTabViewModel',

	requires: [
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	formulas: {
		baseDataModificationButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'prizeCategoryMonetaryData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.slotMachinePrizeCategoryMonetaryDataModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		prizeRefusalDeadlineModeBehavior: {
			bind: {
				prizeRefusalDeadlineType: '{prizeCategoryMonetaryData.prizeRefusalDeadlineType}',
				permissionLevel: '{prizeCategoryMonetaryData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				var prizeRefusalDeadlineType = Ext.isObject(data.prizeRefusalDeadlineType) ? data.prizeRefusalDeadlineType.id : data.prizeRefusalDeadlineType,
					permissionLevel = data.permissionLevel;

				if (prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.ABSOLUTE.name) {
					return permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}

				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			}
		},

		refusalDecisionPeriodModeBehavior: {
			bind: {
				prizeRefusalDeadlineType: '{prizeCategoryMonetaryData.prizeRefusalDeadlineType}',
				permissionLevel: '{prizeCategoryMonetaryData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel.name + '}',
			},
			get: function (data) {
				var prizeRefusalDeadlineType = Ext.isObject(data.prizeRefusalDeadlineType) ? data.prizeRefusalDeadlineType.id : data.prizeRefusalDeadlineType,
					permissionLevel = data.permissionLevel;

				if (prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.HOURS.name
					|| prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.DAYS.name) {
					return permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}

				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			}
		},

		prizeCountModeBehavior: {
			bind: {
				multipartProfit: '{multipartProfit}',
				permissionLevel: '{prizeCategoryMonetaryData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel.name + '}',
			},
			get: function (data) {
				if (data.multipartProfit) {
					return data.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		},

		otherSettingsModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'prizeCategoryMonetaryData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			null
		)
	},

	stores: {
		prizeRefusalDeadlineTypeStore: {
			type: 'bcLocalizedEnumStore',
			proxy: 'memory'
		}
	},

	data: {
		prizeCategoryMonetaryDataMode: BC.utils.BehaviorUtils.modes.view,
		prizeCategoryMonetaryData: null,
		multipartProfit: null
	}
});