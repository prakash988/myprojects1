/**
 * SlotMachine PrizeOverview SubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscSlotMachinePrizeOverviewSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel'
	],

	formulas: {
		prizeOverviewModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeOverviewData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel.metadata.slotMachinePrizeOverviewDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		prizeOverviewMode: BC.utils.BehaviorUtils.modes.view,
		prizeOverviewData: null
	}
});