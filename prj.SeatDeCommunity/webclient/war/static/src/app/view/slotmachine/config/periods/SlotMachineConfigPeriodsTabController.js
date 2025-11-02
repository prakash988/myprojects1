/**
 * Slot Machine Config Periods Tab Controller
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachineConfigPeriodsTabController',

	uses: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel'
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
			isPeriodTabHidden = this.getViewModel().get('isPeriodTabHidden'),
			periodDetail = v.lookupReference('configPeriodDetail');

		if (isPeriodTabHidden) {
			v.remove(periodDetail, true);
			store = this.getViewModel().getStore('slotMachinePeriodsGridStore');

			if (!store) {
				this.getViewModel().notify();
				store = this.getViewModel().getStore('slotMachinePeriodsGridStore');
			}
			if (store) {
				store.reload();
			}
		}
		else {
			periodDetail.getController().onRefresh();
		}

		v.setLoading(false);
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {SDSC.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTO} */
			d = data.data;

		vm.set(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel.metadata.slotMachinePeriodCreationPermissionLevel.name,
			d.slotMachinePeriodCreationPermissionLevel
		);
		vm.set(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel.metadata.slotMachinePeriodCopyingPermissionLevel.name,
			d.slotMachinePeriodCopyingPermissionLevel
		);
	},

	onNewButtonClick: function () {

		var vm = this.getViewModel();
		vm.set('isPeriodTabHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.create, null);
	},

	onCopyButtonClick: function () {
		var vm = this.getViewModel(),
			v = this.getView();
		v.getCopyingDialog().open(vm.get('competitionId'));
	},

	onPeriodCopying: function (slotMachinePeriodId) {
		var me = this,
			vm = me.getViewModel();

		if (Ext.isEmpty(slotMachinePeriodId)) {
			return
		}
		vm.set('isPeriodTabHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, slotMachinePeriodId);
	},

	onPeriodDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			slotMachinePeriodId = vm.get('selectedPeriodRecord.slotMachinePeriodId');

		if (Ext.isEmpty(slotMachinePeriodId)) {
			return
		}
		vm.set('isPeriodTabHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, slotMachinePeriodId);
	},

	/**
	 * Opens period-detail
	 * @param {String} periodDetailMode {@link BC.utils.BehaviorUtils.modes}
	 * @param {Number/null} slotMachinePeriodId (null for "create" mode only
	 */
	doOpenDetail: function (periodDetailMode, slotMachinePeriodId) {
		var me = this,
			v = me.getView();

		v.add(Ext.apply({
			viewModel: {
				data: {
					slotMachinePeriodId: slotMachinePeriodId,
					periodDetailMode: periodDetailMode
				}
			}
		}, me.getView().getPeriodsDetailConfig()));
	}

});