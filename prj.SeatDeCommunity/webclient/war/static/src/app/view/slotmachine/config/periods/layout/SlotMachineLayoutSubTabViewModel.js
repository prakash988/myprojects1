/**
 * Implementation of slot machine layout subtab viewModel
 *
 * @author adam.dressler
 * @since 02.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineLayoutSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel'
	],

	formulas: {
		layoutModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'layoutData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.slotMachinePanelLayoutDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		periodRulesMode: BC.utils.BehaviorUtils.modes.view,
		layoutData: null
	}
});