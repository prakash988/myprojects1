/**
 * Slot Machine Prize Parameter Detail Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdscSlotMachinePrizeParameterDetailSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),

			url = vm.isCreateModePrizeParameterDetail() ? 'readSlotMachinePrizeParameterDetailForNewParameter.json' : 'readSlotMachinePrizeParameterDetail.json',
			slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId'),
			slotMachinePrizeParameterId = vm.get('slotMachinePrizeParameterId'),
			params = vm.isCreateModePrizeParameterDetail() ? { slotMachinePrizeCategoryId: slotMachinePrizeCategoryId } : { slotMachinePrizeParameterId: slotMachinePrizeParameterId };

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
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTO} data
					 */
					var data = result.data;
					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('prizeParameterDetailData', data);
							var l = data.parameterOptionList.length;
							for (var i = 0; i < l; i++) {
								vm.set('panelOptions.' + i, data.parameterOptionList[i].value);
								vm.set('panelOptionIds.' + i, data.parameterOptionList[i].prizeParameterDefinitionOptionId);
							}
							if (vm.isCreateModePrizeParameterDetail()) {
								vm.set('prizeParameterDetailData.parameterType', SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.EDIT.name)
							}
							vm.notify();
							v.refreshMode(false);
						});
					}
					v.setLoading(false);
				}
			).done();
	},

	onClose: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			prizeParameterTab = vm.getParent().getView();

		vm.set('isPrizeParameterHidden', true);
		prizeParameterTab.fireEvent('aftersetmode', prizeParameterTab, BC.utils.BehaviorUtils.modes.view);
		v.hide();
		v.destroy();
	},

	onCancel: function () {
		var vm = this.getViewModel(),

			prizeParameterDetailMode = vm.get('prizeParameterDetailMode');
		if (prizeParameterDetailMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPrizeParameterHidden', true);
		}
		vm.set('prizeParameterDetailMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('prizeParameterDetailData', null);
	},

	onSave: function () {
		var vm = this.getViewModel(),
			prizeParameterDetailData = vm.get('prizeParameterDetailData');

		if (!this.getView().down('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		if (prizeParameterDetailData.parameterType.id === SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.OPTION.name && vm.get('prizeParameterDetailData.parameterOptionList').length === 0) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			params,
			url = vm.isCreateModePrizeParameterDetail()
				? 'slotMachineConfig/createSlotMachinePrizeParameter.json'
				: 'slotMachineConfig/modifySlotMachinePrizeParameter.json';


		prizeParameterDetailData.slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId');
		prizeParameterDetailData.parameterType = vm.get('parameterType');

		v.setLoading();

		params = me.createSlotMachinePrizeParameterITO();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {

					var isCreate = vm.isCreateModePrizeParameterDetail();

					if (isCreate) {
						vm.set('slotMachinePrizeParameterId', result.data.id);
					}

					// if (v.hasListener('datachanged')) {
					// 	var dataChangedArgs = {
					// 		idName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel.metadata.slotMachinePrizeParameterId.name,
					// 		idValue: vm.get('slotMachinePrizeParameterId'),
					// 		recordState: isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED
					// 	};
					// 	v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					// }

					vm.getParent().getView().getController().onGridRefresh();
					vm.set('prizeParameterDetailMode', BC.utils.BehaviorUtils.modes.view);
				}
				v.setLoading(false);
			})
			.done();
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('prizeParameterDetailMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			slotMachinePrizeParameterId = vm.get('slotMachinePrizeParameterId'),
			changeTimestamp = vm.get('prizeParameterDetailData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel.metadata.changeTimestamp.name);

		BC.utils.MessageUtils.showDeleteConfirmation(function (val) {
			if (val === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'slotMachineConfig/deleteSlotMachinePrizeParameter.json',
						params: BC.utils.RequestUtils.encodeRequestParams({
							slotMachinePrizeParameterId: slotMachinePrizeParameterId,
							changeTimestamp: changeTimestamp
						}),
						tContext: vm.get('tContext')
					})
					.then(
						function (result) {

							/**
							 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTO} data
							 */
							var data = result.data;
							if (result.success) {
								vm.set('isPrizeParameterHidden', true);
								vm.getParent().getStore('slotMachinePrizeParameterGridStore').reload();
								v.destroy();
							}
							v.setLoading(false);
						})
					.done();
			}
		});
	},

	onParameterTypeChange: function (rb, newVal, oldVal) {

		var me = this,
			vm = me.getViewModel();

		vm.set('parameterType', Ext.isObject(newVal) ? newVal.id : newVal);
		if (rb.lastValue.id === SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.EDIT.name) {
			vm.set('rightSidePanelHidden', true);

			if (Ext.isObject(newVal) && newVal.id === "EDIT" && Ext.isObject(oldVal) && oldVal.id === "OPTION") {
				vm.set('prizeParameterDetailData.parameterOptionList', []);
			}
		}
		else {
			vm.set('rightSidePanelHidden', false);
		}

	},

	/**
	 *
	 * @return {SDSC.lottery.slotmachine.config.ChangedSlotMachinePrizeParameterITO/ SDSC.lottery.slotmachine.config.NewSlotMachinePrizeParameterITO }
	 *
	 */
	createSlotMachinePrizeParameterITO: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTO} prizeParameterDetailData
			 */
			prizeParameterDetailData = vm.get('prizeParameterDetailData'),
			/**
			 * @type{SDSC.lottery.slotmachine.config.ChangedSlotMachinePrizeParameterITO/SDSC.lottery.slotmachine.config.NewSlotMachinePrizeParameterITO } params
			 */
			params = {};

		if (vm.isCreateModePrizeParameterDetail()) {
			params.slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId');
		}
		else {
			params.slotMachinePrizeParameterId = prizeParameterDetailData.slotMachinePrizeParameterId;
			params.changeTimestamp = prizeParameterDetailData.changeTimestamp;
		}

		params.parameterType = prizeParameterDetailData.parameterType;
		params.parameterName = prizeParameterDetailData.parameterName;
		params.parameterOptionList = vm.get('prizeParameterDetailData.parameterOptionList');
		params.isMandatory = prizeParameterDetailData.isMandatory;

		return params;
	},

	onAfterSetMode: function () {
		var mode = this.getViewModel().get('prizeParameterDetailMode'),
			browseSubTab = this.getViewModel().getParent().getView();
		browseSubTab.fireEvent('aftersetmode', browseSubTab, mode);
	}
});