/**
 * SlotMachine Prize Category Detail SubTab Controller
 *
 * @author Divya Sharma
 * @since 13-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachinePrizeCategoryDetailSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = vm.isCreateModePrizeCategoryDetail() ? 'readSlotMachinePrizeCategoryDetailForNewPeriod.json' : 'readSlotMachinePrizeCategoryDetail.json',
			slotMachinePeriodId = vm.get('slotMachinePeriodId'),
			slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId'),
			params = vm.isCreateModePrizeCategoryDetail() ? { slotMachinePeriodId: slotMachinePeriodId } : { slotMachinePrizeCategoryId: slotMachinePrizeCategoryId };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/' + url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					v.setLoading(false);
					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('prizeCategoryDetailData', data);
						if (vm.isCreateModePrizeCategoryDetail()) {
							vm.set('disabledDetailHeader', true);
							vm.set('disabledPrizeCategoryDetailHeader', true);
						}
					}
				}
			).done();
	},

	onListClick: function () {
		var vm = this.getViewModel(),
			prizeCategoryTab = vm.getParent().getView();

		vm.set('isPrizeCategoryTabHidden', true);
		prizeCategoryTab.getController().onRefresh();
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId'),
			changeTimestamp = vm.get('prizeCategoryDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.changeTimestamp.name);

		BC.utils.MessageUtils.showDeleteConfirmation(function (val) {
			if (val === 'yes') {
				v.setLoading(true);
				me.onSlaveTabModeChange(BC.utils.BehaviorUtils.modes.edit, null); //we need to change the mode virtually because a delete action produce changes

				BC.utils.RequestUtils
					.ajax({
						url: 'slotMachineConfig/deleteSlotMachinePrizeCategory.json',
						params: BC.utils.RequestUtils.encodeRequestParams({
							slotMachinePrizeCategoryId: slotMachinePrizeCategoryId,
							changeTimestamp: changeTimestamp
						}),
						tContext: vm.get('tContext')
					})
					.then(
						function (result) {
							me.onSlaveTabModeChange(BC.utils.BehaviorUtils.modes.view, null); // to refresh whole SM period (we have to reset tab mode)
							if (result.success) {
								vm.set('isPrizeCategoryTabHidden', true);
								v.destroy();
							}
							v.setLoading(false);
						})
					.done();
			}
		});
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.panel.SlaveTab} slaveTab
	 */
	onSlaveTabModeChange: function (mode, slaveTab) {
		this.getViewModel().set('disabledPrizeCategoryDetailHeader', (mode !== BC.utils.BehaviorUtils.modes.view));
		var parentSlaveTab = this.getViewModel().getParent().getView();
		parentSlaveTab.fireEvent('aftersetmode', parentSlaveTab, mode);
	}
});