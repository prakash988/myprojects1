/**
 * Slot Machine Period Base Data Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 25-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePeriodBaseDataSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBaseDataOTOModel'
	],

	formulas: {
		baseDataModificationButtonModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'periodBaseData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBaseDataOTOModel.metadata.slotMachinePeriodBaseDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			)
	},

	data: {
		validSince: null,
		periodBaseData: null,
		periodBaseDataMode: BC.utils.BehaviorUtils.modes.view,
		saveBtnDisabled: false
	}
});