/**
 * Slot Machine info Sub Tab ViewModel
 *
 * @author adam.dressler
 * @since 02.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineInfoSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel'
	],

	formulas: {
		infoModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'infoData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.slotMachineInfoLayoutDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		infoMode: BC.utils.BehaviorUtils.modes.view,
		infoData: null
	}
});