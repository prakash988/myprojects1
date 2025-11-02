/**
 * Slot Machine Period Rules Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 27-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePeriodRulesSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataOTOModel'
	],

	formulas: {
		periodRulesModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'periodRulesData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataOTOModel.metadata.slotMachineRulesDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		periodRulesMode: BC.utils.BehaviorUtils.modes.view,
		periodRulesData: null
	}
});