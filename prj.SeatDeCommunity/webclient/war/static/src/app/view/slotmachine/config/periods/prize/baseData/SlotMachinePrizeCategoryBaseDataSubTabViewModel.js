/**
 * Slot Machine Prize Category Base Data Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 24-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeCategoryBaseDataSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel'
	],

	stores: {
		slotMachineImageStore: {
			type: 'bcKeyValueStore',
			url: 'slotMachineConfig/readAvailableSlotMachineImageList.json',
			autoLoad: true,
			proxy: {
				extraParams: {
					slotMachinePrizeCategoryId: '{slotMachinePrizeCategoryId}',
					slotMachinePeriodId: '{slotMachinePeriodId}'
				}
			}
		}
	},

	formulas: {
		baseDataModificationButtonModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeCategoryBaseData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel.metadata.slotMachinePrizeCategoryBaseDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			),
		extraDrawModificationPermissionLevel:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeCategoryBaseData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel.metadata.slotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			)
	},

	data: {
		prizeCategoryBaseData: null,
		prizeCategoryBaseDataMode: BC.utils.BehaviorUtils.modes.view,
		fileUploadFieldValue: null,
		prizeCategoryImage: null
	}
});