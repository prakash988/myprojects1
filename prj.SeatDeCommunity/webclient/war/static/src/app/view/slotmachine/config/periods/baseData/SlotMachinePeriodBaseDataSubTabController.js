/**
 * Slot Machine Period Base Data Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 25-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePeriodBaseDataSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.ChangedSlotMachinePeriodBaseDataITOModel',
		'SDSC.modelGen.lottery.slotmachine.config.NewSlotMachinePeriodITOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel'
	],

	onRefresh: function () {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = vm.getParent().isCreateModePeriodDetail() ? 'readSlotMachinePeriodBaseDataForNewPeriod.json' : 'readSlotMachinePeriodBaseData.json',
			slotMachinePeriodId = vm.get('slotMachinePeriodId'),
			competitionId = vm.get('competitionId'),
			params = vm.getParent().isCreateModePeriodDetail() ? { competitionId: competitionId } : { slotMachinePeriodId: slotMachinePeriodId };

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/' + url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					v.refreshMode(false);
					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePeriodBaseDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('periodBaseDataMode', vm.get('periodDetailMode'));
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('periodBaseData', data);
							vm.notify();
						});
					}
					v.setLoading(false);
				})
			.done();
	},

	onSave: function () {

		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			itoMetadata = vm.getParent().isCreateModePeriodDetail()
				? SDSC.modelGen.lottery.slotmachine.config.NewSlotMachinePeriodITOModel.metadata
				: SDSC.modelGen.lottery.slotmachine.config.ChangedSlotMachinePeriodBaseDataITOModel.metadata,
			url = vm.getParent().isCreateModePeriodDetail()
				? 'slotMachineConfig/createSlotMachinePeriod.json'
				: 'slotMachineConfig/modifySlotMachinePeriodBaseData.json',
			periodBaseData = vm.get('periodBaseData'),
			params;

		periodBaseData.competitionId = vm.get('competitionId');

		v.setLoading();

		params = BC.utils.RecordUtils.getByTOMetadata(periodBaseData, itoMetadata);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {

					var isCreate = vm.getParent().isCreateModePeriodDetail();

					if (isCreate) {
						vm.set('slotMachinePeriodId', result.data.id);
					}

					if (v.hasListener('datachanged')) {
						var dataChangedArgs = {
							idName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachinePeriodId.name,
							idValue: vm.get('slotMachinePeriodId'),
							recordState: isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}
					vm.set('periodBaseDataMode', BC.utils.BehaviorUtils.modes.view);

					vm.set('periodDetailMode', BC.utils.BehaviorUtils.modes.view);
					var periodDetail = vm.getParent().getView();
					periodDetail.getController().onRefresh();

					vm.getParent().getParent().getStore('slotMachinePeriodsGridStore').reload();
				}
				v.setLoading(false);
			})
			.done();
		vm.set('disabledDetailHeader', false);
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			periodBaseDataMode = vm.get('periodBaseDataMode');

		vm.set('disabledDetailHeader', false);
		vm.set('periodBaseDataMode', BC.utils.BehaviorUtils.modes.view);
		vm.getParent().getParent().getStore('slotMachinePeriodsGridStore').reload();

		if (periodBaseDataMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPeriodTabHidden', true);
			// this view/viewModel is destroyed in this method...
			vm.getParent().getParent().getView().getController().onRefresh();
		} else {
			vm.set('periodBaseData', null);
			this.onRefresh();
		}

	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('periodBaseDataMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onValidSinceDateSelect: function (e, v) {
		this.getViewModel().set('validSince', v);
	},

	saveBtnDisabled: function () {

		if (!this.getView().child('form').isValid()) {
			this.getViewModel().set('saveBtnDisabled', true);
		}
	}
});