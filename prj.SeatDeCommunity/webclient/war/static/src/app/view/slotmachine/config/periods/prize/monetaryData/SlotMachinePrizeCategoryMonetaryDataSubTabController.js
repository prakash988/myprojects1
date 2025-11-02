/**
 *
 * @author adam.dressler
 * @since 29.05.2019
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeCategoryMonetaryDataSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataITOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = this.getView(),
			url = 'slotMachineConfig/readSlotMachinePrizeCategoryMonetaryData.json',
			params = { slotMachinePrizeCategoryId: vm.get('slotMachinePrizeCategoryId') };

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('prizeCategoryMonetaryData', data);
						vm.set('multipartProfit', data.prizeCount > 1);
						vm.set('prizeCategoryMonetaryDataMode', BC.utils.BehaviorUtils.modes.view);
						vm.getStore('prizeRefusalDeadlineTypeStore').loadData(data.availablePrizeRefusalDeadlineTypeList, false);
					}
					v.setLoading(false);
				})
			.done();
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			prizeCategoryBaseDataMode = vm.get('prizeCategoryMonetaryDataMode');
		vm.set('prizeCategoryMonetaryDataMode', BC.utils.BehaviorUtils.modes.view);
		if (prizeCategoryBaseDataMode === BC.utils.BehaviorUtils.modes.create) {
			var browseSubTab = vm.getParent().getView();
			browseSubTab.fireEvent('aftersetmode', browseSubTab, BC.utils.BehaviorUtils.modes.view);
		}
	},

	createSlotMachinePrizeCategoryMonetaryDataITO: function () {
		var vm = this.getViewModel(),
			isMultipartProfit = vm.get('multipartProfit'),
			/** @type SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataITO */
			ito = vm.get('prizeCategoryMonetaryData');

		ito = BC.utils.RecordUtils.getByTOMetadata(ito, SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataITOModel.metadata);

		if (ito.prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.ABSOLUTE.name) {
			ito.refusalDecisionPeriod = null;
		}

		if (Ext.isBoolean(isMultipartProfit) && !isMultipartProfit) {
			ito.prizeCount = 1;
			ito.prizeSplitPossible = false;
		}

		if (ito.prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.DAYS.name
			|| ito.prizeRefusalDeadlineType === SDSC.EnumMetadata.competition.PrizeRefusalDeadlineType.constants.HOURS.name) {
			ito.prizeRefusalDeadline = null;
		}

		return ito
	},

	onSave: function () {
		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var params = this.createSlotMachinePrizeCategoryMonetaryDataITO();

		var me = this,
			vm = me.getViewModel(),
			v = this.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachinePrizeCategoryMonetaryData.json',
				params: BC.utils.RequestUtils.encodeRequestParams({ slotMachinePrizeCategoryMonetaryDataITO: params }),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					v.setLoading(false);

					if (result.success) {
						me.onRefresh();
					}
				})
			.done();
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('prizeCategoryMonetaryDataMode', BC.utils.BehaviorUtils.modes.edit)
	}
});