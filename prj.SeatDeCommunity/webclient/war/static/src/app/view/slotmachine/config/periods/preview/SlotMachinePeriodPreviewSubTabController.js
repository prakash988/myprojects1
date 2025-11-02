/**
 * Slot machine period preview sub tab controller
 *
 * @author simon.kohout
 * @since 26.10.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePeriodPreviewSubTabController',

	uses: [
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewITOModel'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: "slotMachineConfig/readSlotMachinePreviewData.json",
				tContext: vm.get('tContext'),
				params: {
					slotMachinePeriodId: slotMachinePeriodId
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					var data = result.data;
					vm.set("slotMachinePreviewData", data);
					me.reloadData();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

	},

	onGeneratePreviewDraw: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**@type { SDSC.lottery.slotmachine.config.SlotMachinePreviewDataOTO}*/
			slotMachinePreviewData = vm.get('slotMachinePreviewData'),
			slotMachineImage = slotMachinePreviewData.slotMachineImage,
			/**@type {SDSC.lottery.slotmachine.config.SlotMachinePreviewITO}*/
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('slotMachinePreviewData'), SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewITOModel.metadata);

		params.slotMachineImageId = Ext.isObject(slotMachineImage) ? slotMachineImage.id : slotMachineImage;
		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: "slotMachineConfig/generateSlotMachinePreviewDraw.json",
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.reloadData();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onResetPreviewDraw: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: "slotMachineConfig/deleteSlotMachinePreview.json",
				tContext: vm.get('tContext'),
				params: {
					slotMachinePeriodId: vm.get('slotMachinePeriodId')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.reloadData();
					vm.set('slotMachinePreviewData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel.metadata.slotMachineImage.name, null);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

	},

	reloadData: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			slotMachinePeriodId = vm.get('slotMachinePeriodId'),
			store = vm.get('slotMachineImageStore');

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			v.removeAll();
			store.reload();

			v.add(Ext.apply({
				viewModel: {
					data: {
						lotteryPeriodId: slotMachinePeriodId,
						slotMachineControllerUrl: 'slotMachineConfig'
					}
				}
			}, v.getSlotMachineConfig()));
		});

	}
});