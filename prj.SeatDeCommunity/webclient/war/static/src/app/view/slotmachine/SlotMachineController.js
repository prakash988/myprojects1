/**
 * Slot machine controller
 *
 * @author simon.kohout
 * @since 02.08.2017
 */
Ext.define('SDSC.view.slotmachine.SlotMachineController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachineController',

	uses: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {

		var v = this.getView(),
			vm = this.getViewModel(),
			url = this.resolveControllerUrl('readSlotMachineView.json');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: {
					competitionId: vm.get('competitionId'),
					lotteryPeriodId: vm.get('lotteryPeriodId'),
					salesmanId: vm.get('salesmanId')
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					/**
					 * @type{SDSC.lottery.slotmachine.SlotMachineViewOTO}
					 */
					var data = result.data;
					vm.set('lotterySaleEvaluationGroupId', data.lotterySaleEvaluationGroupId);
					vm.set('lotteryPeriodId', data.lotteryPeriodId);
					vm.set('slotMachineInfoPanel', data.slotMachineLayout.slotMachineInfoPanel);
					vm.set('slotMachineOverviewPanel', data.slotMachineLayout.slotMachineOverviewPanel);
					vm.set('slotMachinePanel', data.slotMachineLayout.slotMachinePanelOTO);
					vm.set('slotMachinePrizeOverviewPanel', data.slotMachineLayout.slotMachinePrizeOverviewPanel);
					vm.set('slotMachineData', data.slotMachineData);
					vm.set("slotMachineTheme", data.slotMachineLayout.slotMachineTheme);

					vm.notify();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();


	},

	imageFieldRenderer: function (value) {
		if (!value) {
			return;
		}
		return '<img style="width:95px;height:25px", src="system/readImage.downmedia?imageId=' + value + '">';
	},

	resolveSlotMachineResult: function (freeGame) {
		var v = this.getView(),
			vm = this.getViewModel(),
			url = this.resolveControllerUrl('readSlotMachineGameResult.json');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: {
					lotterySaleEvaluationGroupId: vm.get('lotterySaleEvaluationGroupId'),
					lotteryPeriodId: vm.get('lotteryPeriodId'),
					useExtraCoins: freeGame
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					/**
					 * @type{SDSC.lottery.slotmachine.SlotMachineGameResultOTO}
					 */
					var data = result.data;

					vm.set('slotMachineGameResult', data.gameResultData);
					vm.set('slotMachineData', data.slotMachineData);
					vm.notify();

					/* Result have to be bind before start ! */
					vm.set('slotMachineRun', true);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	startSlotMachine: function () {
		var vm = this.getViewModel();
		vm.set('freeGame', false);
		this.resolveSlotMachineResult(false);
	},

	startFreeSlotMachine: function () {
		var vm = this.getViewModel();
		vm.set('freeGame', true);
		this.resolveSlotMachineResult(true);
	},

	stopSlotMachine: function () {
		var vm = this.getViewModel();
		vm.set('slotMachineSlowing', true);
	},

	onSlotMachineStop: function () {
		var me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			/**@type{SDSC.lottery.slotmachine.SlotMachineGameResultDataOTO} */
			result = vm.get('slotMachineGameResult'),
			win = result.won,
			lotteryDrawId = result.lotteryDrawId,
			dialog = v.getPrizeSelectionDialog();

		if (win === true) {
			dialog.lookupViewModel().set("lotteryDrawId", lotteryDrawId);
			Ext.Function.createDelayed(function () {
				dialog.show();
			}, 500)();
		}
	},

	onDataChanged: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			url = this.resolveControllerUrl('readSlotMachinePrizeData.json');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: {
					lotterySaleEvaluationGroupId: vm.get('lotterySaleEvaluationGroupId'),
					lotteryPeriodId: vm.get('lotteryPeriodId')
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					/**
					 * @type{SDSC.lottery.slotmachine.SlotMachinePrizeDataOTO}
					 */
					var data = result.data;

					vm.set('slotMachineData', data.slotMachineData);
					vm.set('slotMachinePrizeOverviewPanel', data.slotMachinePrizeOverviewPanel);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	resolveControllerUrl: function (url) {
		var controllerUrl = this.getViewModel().get('slotMachineControllerUrl') || '';
		return controllerUrl + '/' + url;
	}
});