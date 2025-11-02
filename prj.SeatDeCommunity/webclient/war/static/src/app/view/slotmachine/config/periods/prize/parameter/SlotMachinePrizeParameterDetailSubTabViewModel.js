/**
 * Slot Machine Prize Parameter Detail Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeParameterDetailSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel'
	],

	formulas: {
		parameterDetailModificationButtonModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeParameterDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel.metadata.slotMachinePrizeParameterModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			),

		parameterDetailDeleteButtonModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'prizeParameterDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel.metadata.slotMachinePrizeParameterDeletionPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			),

		rightSidePanelHidden: {
			get: function () {
				var parameterType = this.get('prizeParameterDetailData.parameterType');
				return parameterType === SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.EDIT.name;
			}
		}
	},

	/**
	 * @returns {boolean}
	 */
	isCreateModePrizeParameterDetail: function () {
		return (this.get('prizeParameterDetailMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		slotMachinePrizeParameterId: null,
		prizeParameterDetailData: null,
		prizeParameterDetailMode: null
	}
});