/**
 * SlotMachineRestriction SubTabController
 *
 * @author Sreeraj Rajappan
 * @since 10-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachineRestrictionTabController',

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.EnumMetadata',
		'BC.i18n.Localizator',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionBrowseViewOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel'
	],


	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var vm = this.getViewModel();

		if (vm.getStore('slotMachineRestrictionGridStore')) {
			vm.getStore('slotMachineRestrictionGridStore').reload();
		}

		this.getView().setLoading(false);
	},

	onNewButtonClick: function () {

		this.doOpenDetail(BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {SDSC.lottery.slotmachine.config.SlotMachineRestrictionBrowseViewOTO} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel();

		vm.set(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionBrowseViewOTOModel.metadata.slotMachineRestrictionCreationPermissionLevel.name,
			data.slotMachineRestrictionCreationPermissionLevel
		);
	},

	onRestrictionSelect: function (c, d) {

		this.getViewModel().set('slotMachineRestrictionId', d.id);
	},

	onRestrictionDetail: function () {

		this.doOpenDetail(BC.utils.BehaviorUtils.modes.view);
	},

	doOpenDetail: function (restrictionDetailMode) {
		var me = this;

		me.loadDetail(restrictionDetailMode);
	},

	loadDetail: function (restrictionDetailMode) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getRestrictionDialog(),
			slotMachineRestrictionId = vm.get('slotMachineRestrictionId');

		dlg.setTitle(SDSC.i18n.text.KEY201 + " - " + BC.utils.BehaviorUtils.getModeLabel(restrictionDetailMode));
		dlg.setLoading(true);
		dlg.show();

		if (restrictionDetailMode === BC.utils.BehaviorUtils.modes.create) {

			vm.set('restrictionDetailData', null);
			vm.set('restrictionDialogMode', restrictionDetailMode);
			dlg.setLoading(false);
		}
		else {
			BC.utils.RequestUtils
				.ajax({
					url: 'slotMachineConfig/readSlotMachineRestrictionDetail.json',
					params: {
						slotMachineRestrictionId: slotMachineRestrictionId
					}
				})
				.then(function (result) {

					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachineRestrictionDetailOTO}
					 */
					var data = result.data;

					if (result.success && data) {
						vm.set('restrictionDetailData', data);

						vm.set(SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.slotMachineRestrictionModificationPermissionLevel.name,
							data.slotMachineRestrictionModificationPermissionLevel);
						vm.set(SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.slotMachineRestrictionDeletionPermissionLevel.name,
							data.slotMachineRestrictionDeletionPermissionLevel);

						vm.set('changeTimestamp', data.changeTimestamp);
						vm.set('slotMachinePeriodId', Ext.isObject(data.slotMachinePeriod) ? data.slotMachinePeriod.id : data.slotMachinePeriod);
						vm.set('slotMachineRestrictionId', data.slotMachineRestrictionId);
						vm.set('restrictionDialogMode', BC.utils.BehaviorUtils.modes.view);
						vm.notify();
					}
					dlg.setLoading(false);
				})
				.done();
		}
		vm.notify();
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel();

		me.getView().getRestrictionDialog().setTitle(SDSC.i18n.text.KEY201 + " - " + BC.utils.BehaviorUtils.getModeLabel(BC.utils.BehaviorUtils.modes.edit));
		vm.set('restrictionDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getRestrictionDialog(),
			dlgMode = dlg.getMode(),
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ?
				'slotMachineConfig/createSlotMachineRestriction.json' :
				'slotMachineConfig/modifySlotMachineRestriction.json',
			params;

		/**
		 * @type{SDSC.lottery.slotmachine.config.ChangedSlotMachineRestrictionITO/SDSC.lottery.slotmachine.config.NewSlotMachineRestrictionITO } params
		 */
		params = me.createSlotMachineRestrictionDetailITO(dlgMode);

		var restrictionMode = Ext.isObject(params.restrictionMode) ? params.restrictionMode.id : params.restrictionMode,
			restrictionType = Ext.isObject(params.restrictionType) ? params.restrictionType.id : params.restrictionType;

		if (restrictionMode === SDSC.EnumMetadata.competition.LotteryRestrictionMode.constants.NO_PLAYING.name &&
			restrictionType === SDSC.EnumMetadata.competition.LotteryRestrictionType.constants.LOTTERY_PRIZE_CATEGORY.name
		){
			BC.Msg.alert('Invalid combination', Ext.String.format(SDSC.i18n.text.KEY216,
				params.restrictionMode.get ? params.restrictionMode.get('text') : params.restrictionMode.text,
				params.restrictionType.get ? params.restrictionType.get('text') : params.restrictionType.text
			));
			return
		}

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {

					if (dlgMode === BC.utils.BehaviorUtils.modes.create && Ext.isObject(result.data)) {
						vm.set('slotMachineRestrictionId', result.data.id);
					}
					me.onRefresh();
					me.loadDetail(BC.utils.BehaviorUtils.modes.view);
					vm.set('restrictionDialogMode', BC.utils.BehaviorUtils.modes.view);
				}
				else {

					BC.utils.MessageUtils.showRequestResult(result);
				}

				dlg.setLoading(false);

			}).done();

	},

	createSlotMachineRestrictionDetailITO: function (dlgMode) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 *
			 * @type {SDSC.lottery.slotmachine.config.SlotMachineRestrictionDetailOTO} restrictionDetailData
			 */
			restrictionDetailData = vm.get('restrictionDetailData'),
			/**
			 * @type{SDSC.lottery.slotmachine.config.ChangedSlotMachineRestrictionITO/SDSC.lottery.slotmachine.config.NewSlotMachineRestrictionITO } params
			 */
			params = {};

		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {

			params.competitionId = vm.get('competitionId');
		}
		else {
			params.changeTimestamp = restrictionDetailData.changeTimestamp;
			params.slotMachineRestrictionId = restrictionDetailData.slotMachineRestrictionId;
		}

		params.slotMachinePeriodId = Ext.isObject(restrictionDetailData.slotMachinePeriod) ? restrictionDetailData.slotMachinePeriod.id : restrictionDetailData.slotMachinePeriod;
		params.salesmanId = Ext.isObject(restrictionDetailData.salesman) ? restrictionDetailData.salesman.id : restrictionDetailData.salesman;
		params.prizeCategoryId = Ext.isObject(restrictionDetailData.prizeCategory) ? restrictionDetailData.prizeCategory.id : restrictionDetailData.prizeCategory;
		params.restrictionType = restrictionDetailData.restrictionType;
		params.restrictionMode = restrictionDetailData.restrictionMode;

		return params;
	},

	onCancel: function () {

		this.loadDetail(BC.utils.BehaviorUtils.modes.view);
	},

	onCloseDialog: function () {

		this.getView().getRestrictionDialog().hide();
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getRestrictionDialog();

		dialog.setLoading(true);

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				BC.utils.RequestUtils
					.ajax({
						url: 'slotMachineConfig/deleteSlotMachineRestriction.json',
						params: {
							slotMachineRestrictionId: vm.get('slotMachineRestrictionId'),
							changeTimestamp: vm.get('changeTimestamp')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onCloseDialog();
							me.onRefresh();
						}
					})
					.done();
			}
			dialog.setLoading(false);
		});
	},

	onRestrictionTypeSelect: function (combo, newVal, oldVal) {
		if (newVal && oldVal){
			var vm = this.getViewModel();

			vm.set('restrictionDetailData.prizeCategory', null);
			vm.set('restrictionDetailData.slotMachinePeriod', null);
		}
	},

	onPeriodSelect: function (c, record) {
		var vm = this.getViewModel();

		vm.set('restrictionDetailData.prizeCategory', null);
		vm.set('slotMachinePeriodId', record.id);

		vm.notify();

		if (!Ext.isEmpty(vm.getStore('restrictionPrizeCategoryListStore'))) {
			vm.getStore('restrictionPrizeCategoryListStore').reload();
		}
	}
});
