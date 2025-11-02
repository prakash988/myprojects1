/**
 * Slot Machine Prize Category Base Data Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 24-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeCategoryBaseDataSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel'
	],


	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = this.getView(),
			url = vm.getParent().isCreateModePrizeCategoryDetail()
				? 'slotMachineConfig/readSlotMachinePrizeCategoryBaseDataForNewCategory.json'
				: 'slotMachineConfig/readSlotMachinePrizeCategoryBaseData.json',
			slotMachinePrizeCategoryId = vm.get('slotMachinePrizeCategoryId'),
			slotMachinePeriodId = vm.get('slotMachinePeriodId'),
			params = vm.getParent().isCreateModePrizeCategoryDetail()
				? { slotMachinePeriodId: slotMachinePeriodId }
				: { slotMachinePrizeCategoryId: slotMachinePrizeCategoryId };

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
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('prizeCategoryBaseDataMode', vm.get('prizeCategoryDetailMode'));
						vm.set('prizeCategoryBaseData', data);
						vm.notify();
						v.refreshMode();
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
			url = vm.getParent().isCreateModePrizeCategoryDetail()
				? 'slotMachineConfig/createSlotMachinePrizeCategory.json'
				: 'slotMachineConfig/modifySlotMachinePrizeCategoryBaseData.json',
			params;

		v.setLoading();

		params = me.createPrizeCategoryBaseDataITO();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {

					var isCreate = vm.getParent().isCreateModePrizeCategoryDetail();

					if (isCreate) {
						vm.set('slotMachinePrizeCategoryId', result.data.id);
					}

					if (v.hasListener('datachanged')) {
						var dataChangedArgs = {
							idName: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryDetailOTOModel.metadata.slotMachinePrizeCategoryId.name,
							idValue: vm.get('slotMachinePrizeCategoryId'),
							recordState: isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}
					vm.set('prizeCategoryBaseDataMode', BC.utils.BehaviorUtils.modes.view);

					vm.set('prizeCategoryDetailMode', BC.utils.BehaviorUtils.modes.view);
				}
				v.setLoading(false);
			})
			.done();
		vm.set('disabledDetailHeader', false);
		vm.set('disabledPrizeCategoryDetailHeader', false);
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			prizeCategoryBaseDataMode = vm.get('prizeCategoryBaseDataMode');
		vm.set('prizeCategoryBaseDataMode', BC.utils.BehaviorUtils.modes.view);
		if (prizeCategoryBaseDataMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPrizeCategoryTabHidden', true);
			var browseSubTab = vm.getParent().getView();
			browseSubTab.fireEvent('aftersetmode', browseSubTab, BC.utils.BehaviorUtils.modes.view);
		}
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('prizeCategoryBaseDataMode', BC.utils.BehaviorUtils.modes.edit);
		vm.set('fileUploadFieldValue', vm.get('prizeCategoryImage'));
	},

	/**
	 * The slotMachineImage has to be null if the SlotMachineImage is not specified
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 */
	onSlotMachineImageChange: function (component, newValue) {
		var vm = this.getViewModel();
		if (vm.get('prizeCategoryBaseDataMode') !== BC.utils.BehaviorUtils.modes.view && Ext.isEmpty(newValue)) {
			vm.set('prizeCategoryBaseData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel.metadata.slotMachineImage.name, null);
		}
	},

	createPrizeCategoryBaseDataITO: function () {
		var me = this,
			vm = me.getViewModel(),
			prizeCategoryBaseDataMode = vm.get('prizeCategoryBaseDataMode'),
			/** @type { SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTO} prizeCategoryBaseData */
			prizeCategoryBaseData = vm.get('prizeCategoryBaseData'),
			/** @type {SDSC.lottery.slotmachine.config.ChangedSlotMachinePrizeCategoryBaseDataITO / SDSC.lottery.slotmachine.config.NewSlotMachinePrizeCategoryITO}  params */
			params = {};

		params.prizeCategoryName = prizeCategoryBaseData.prizeCategoryName;
		params.prizeCategoryDescription = prizeCategoryBaseData.prizeCategoryDescription;
		params.extraDraw = prizeCategoryBaseData.extraDraw;
		params.firstWin = prizeCategoryBaseData.firstWin;
		params.slotMachineImageId = Ext.isObject(prizeCategoryBaseData.slotMachineImage)
			? prizeCategoryBaseData.slotMachineImage.id
			: prizeCategoryBaseData.slotMachineImage;
		params.prizeTotalCount = prizeCategoryBaseData.prizeTotalCount;
		params.minimalCoinsForWin = prizeCategoryBaseData.minimalCoinsForWin;
		params.minimalNoWinningDraws = prizeCategoryBaseData.minimalNoWinningDraws;
		params.businessSalesmanPrizeTotalCount = prizeCategoryBaseData.businessSalesmanPrizeTotalCount;

		if (prizeCategoryBaseDataMode === BC.utils.BehaviorUtils.modes.edit) {
			params.changeTimestamp = prizeCategoryBaseData.changeTimestamp;
			params.slotMachinePrizeCategoryId = prizeCategoryBaseData.slotMachinePrizeCategoryId;
		}
		else {
			params.slotMachinePeriodId = vm.get('slotMachinePeriodId')
		}

		return params;
	}
});