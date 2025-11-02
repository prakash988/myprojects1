/**
 * Slot Machine Config Periods Detail Controller
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetailController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachineConfigPeriodsDetailController',

	requires: [
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.TaskUtils'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = vm.isCreateModePeriodDetail() ? 'readSlotMachinePeriodDetailForNewPeriod.json' : 'readSlotMachinePeriodDetail.json',
			slotMachinePeriodId = vm.get('slotMachinePeriodId'),
			competitionId = vm.get('competitionId'),
			params = vm.isCreateModePeriodDetail() ? { competitionId: competitionId } : { slotMachinePeriodId: slotMachinePeriodId };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/' + url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {

					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePeriodDetailOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('periodDetailData', data);
						vm.set('extraSecurityAction', data.extraSecurityAction);
						if (vm.isCreateModePeriodDetail()) {
							vm.set('disabledDetailHeader', true);
						}
					}
				}
			).done();
		v.setLoading(false);
	},

	onListClick: function () {
		var vm = this.getViewModel(),
			periodTab = vm.getParent().getView();

		vm.set('isPeriodTabHidden', true);
		periodTab.getController().onRefresh();
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params;

		BC.utils.MessageUtils.showDeleteConfirmation(function (val) {
			if (val === 'yes') {
				v.setLoading(true);
				params = vm.get('periodRequestParam');

				BC.utils.RequestUtils
					.ajax({
						url: 'slotMachineConfig/deleteSlotMachinePeriod.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					})
					.then(
						function (result) {
							if (result.success) {
								vm.set('isPeriodTabHidden', true);  //It is located in the parent's vm
								vm.getParent().getView().getController().onRefresh();
							}
							v.setLoading(false);
						}
					).done();
			}
		});
	},

	onPeriodPublication: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = vm.get('periodRequestParam');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/publishSlotMachinePeriod.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					if (result.success) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							me.onRefresh();
						});
					}
					v.setLoading(false);
				}
			)
			.done();
	},

	onPeriodWithdrawal: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = vm.get('periodRequestParam');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/withdrawSlotMachinePeriod.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					if (result.success) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							me.onRefresh();
						});
					}
					v.setLoading(false);
				}
			)
			.done();
	},

	onPeriodValidation: function () {
		var me = this,
			vm = me.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/validateSlotMachinePeriod.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					slotMachinePeriodId: slotMachinePeriodId
				}),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {

					/**
					 * @type{BC.MessageOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						BC.utils.MessageUtils.showMsgBox(data);
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							me.onRefresh();
						});
					}
				}
			)
			.done();
	},

	onDrawReportGeneration: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/generateDrawReport.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	onPrizesOverviewReportGeneration: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/generatePrizeOverviewReport.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	onDailyOverviewReportGeneration: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/generateDailyOverviewReport.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	onSalesmanReportGeneration: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/generateSalesmanReport.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	onNewPrizesDistribution: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.TaskUtils.runTaskProcess(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/distributeNewPrizes.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	onAllPrizesRedistribution: function () {
		var vm = this.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		BC.utils.TaskUtils.runTaskProcess(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'slotMachineConfig/redistributeAllPrizes.json',
					params: {
						slotMachinePeriodId: slotMachinePeriodId
					}
				}
			},
			true
		);
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.panel.SlaveTab} slaveTab
	 * @param {String} mode
	 */
	onSlaveTabModeChange: function (mode, slaveTab, oldMode) {
		this.getViewModel().set('disabledDetailHeader', (mode !== BC.utils.BehaviorUtils.modes.view));
		if (mode === BC.utils.BehaviorUtils.modes.view && oldMode && (oldMode === BC.utils.BehaviorUtils.modes.create || oldMode === BC.utils.BehaviorUtils.modes.edit)) {
			this.onRefresh();
		}
	}


});