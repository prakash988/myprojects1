/**
 * Slot Machine Prize Category Settings Sub Tab View Model
 *
 * @author Divya Sharma
 * @since 31-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeCategorySettingsSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataOTOModel'
	],

	formulas: {
		prizeCategorySettingsModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeCategorySettingsData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataOTOModel.metadata.slotMachinePrizeCategorySettingsDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		prizeCategorySettingsMode: BC.utils.BehaviorUtils.modes.view,
		prizeCategorySettingsData: null,
		selectedSettingsRecord: null
	}
});