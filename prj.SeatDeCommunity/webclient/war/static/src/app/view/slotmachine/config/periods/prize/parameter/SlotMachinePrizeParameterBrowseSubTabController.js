/**
 * Slot Machine Prize Parameter Browse Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeParameterBrowseSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterBrowseViewOTOModel'
	],

	onRender: function () {
		this.getView().setLoading();
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {

		var store,
			v = this.getView(),
			isPrizeParameterHidden = this.getViewModel().get('isPrizeParameterHidden'),
			prizeParameterDetail = v.down('sdscSlotMachinePrizeParameterDetailSubTab');

		(isPrizeParameterHidden)
			? this.onGridRefresh()
			: prizeParameterDetail.getController().onRefresh();
		v.setLoading(false);
	},

	onGridRefresh: function () {

		var store = this.getViewModel().getStore('slotMachinePrizeParameterGridStore');
		if (!store) {
			this.getViewModel().notify();
			store = this.getViewModel().getStore('slotMachinePrizeParameterGridStore');
		}
		if (store) {
			store.reload();
		}
	},


	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {SDSC.lottery.slotmachine.config.SlotMachinePrizeParameterBrowseViewOTO} */
			d = data.data;

		vm.set(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterBrowseViewOTOModel.metadata.slotMachinePrizeParameterCreationPermissionLevel.name,
			d.slotMachinePrizeParameterCreationPermissionLevel
		);
	}
	,

	onNewParameterButtonClick: function () {

		var vm = this.getViewModel();
		vm.set('isPrizeParameterHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.create, null);
	}
	,

	onPrizeParameterDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			slotMachinePrizeParameterId = vm.get('selectedPrizeParameterRecord.slotMachinePrizeParameterId');

		if (Ext.isEmpty(slotMachinePrizeParameterId)) {
			return
		}
		vm.set('isPrizeParameterHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, slotMachinePrizeParameterId);
		vm.set('disabledDetailHeader', false);
		vm.set('disabledPrizeCategoryDetailHeader', false);
	}
	,

	/**
	 * Opens prizeParameter-detail
	 * @param {String} prizeParameterDetailMode {@link BC.utils.BehaviorUtils.modes}
	 * @param {Number/null} slotMachinePrizeParameterId (null for "create" mode only
	 */
	doOpenDetail: function (prizeParameterDetailMode, slotMachinePrizeParameterId) {
		var me = this,
			v = me.getView();

		v.add(Ext.apply({
			viewModel: {
				data: {
					slotMachinePrizeParameterId: slotMachinePrizeParameterId,
					prizeParameterDetailMode: prizeParameterDetailMode
				}
			}
		}, me.getView().getPrizeParameterDetailConfig()));
	}
})
;