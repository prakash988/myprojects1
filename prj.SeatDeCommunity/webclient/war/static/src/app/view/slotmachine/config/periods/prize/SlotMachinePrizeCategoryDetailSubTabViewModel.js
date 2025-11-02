/**
 *SlotMachine Prize Category Detail SubTab ViewModel
 *
 * @author Divya Sharma
 * @since 13-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeCategoryDetailSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel'
	],

	stores: {},

	formulas: {
		deleteButtonBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.slotMachinePrizeCategoryDeletionPermissionLevel.name,
				'prizeCategoryDetailData'
			)
	},

	/**
	 * @returns {boolean}
	 */
	isCreateModePrizeCategoryDetail: function () {
		return (this.get('prizeCategoryDetailMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		slotMachinePrizeCategoryId: null,
		prizeCategoryDetailData: null,
		prizeCategoryDetailMode: null,
		disabledPrizeCategoryDetailHeader: false
	}
});