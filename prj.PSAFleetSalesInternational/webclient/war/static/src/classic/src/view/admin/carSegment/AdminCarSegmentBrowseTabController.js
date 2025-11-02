/**
 * Admin Car Segment Tab Controller
 *
 * @author Marek Svoboda
 * @since 19-03-2021
 */
Ext.define('PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsAdminCarSegmentBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.carsegment.ChangedCarSegmentITOModel',
		'PSAFS.modelGen.admin.carsegment.NewCarSegmentITOModel'
	],

	uses: [
		'PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel'
	],

	onRefresh: function () {
		this.reloadGridStore();
	},

	onRender: function () {
		this.getViewModel().notify();
		this.reloadGridStore();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.carsegment.CarSegmentConfigurationBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationBrowseViewOTOModel.metadata.carSegmentConfigurationCreationPermissionLevel.name,
			d.carSegmentConfigurationCreationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationBrowseViewOTOModel.metadata.carSegmentConfigurationCopyingPermissionLevel.name,
			d.carSegmentConfigurationCopyingPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationBrowseViewOTOModel.metadata.carSegmentConfigurationModificationPermissionLevel.name,
			d.carSegmentConfigurationModificationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationBrowseViewOTOModel.metadata.carSegmentCreationPermissionLevel.name,
			d.carSegmentCreationPermissionLevel);

		vm.set('selectedYear', d.year);
	},

	onAddSegment: function () {
		this.getViewModel().getStore('addSegmentComboStore').reload();
		this.getView().getAddSegmentDialog().show();
	},

	onCreateNewSegment: function () {
		this.loadCarSegmentDetailData(null, BC.utils.BehaviorUtils.modes.create);
	},

	onDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord');
		if (selectedRecord) {
			me.loadCarSegmentDetailData(
				selectedRecord.get(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel.metadata.carSegmentId.name),
				BC.utils.BehaviorUtils.modes.view);
		}
	},

	onRemove: function () {
		const url = 'carSegment/deleteCarSegmentConfiguration.json',
			v = this.getView(),
			vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			selectedId = r.id,
			timestamp = r.data.changeTimestamp;

		const params = {
			carSegmentId: selectedId,
			changeTimestamp: timestamp
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then((result) => {
				if (result.success) {
					this.reloadGridStore();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCopyToNextYear: function () {
		const url = 'carSegment/copyCarSegmentConfigurations.json',
			v = this.getView(),
			vm = this.getViewModel(),
			year = vm.get('selectedYear');

		const params = {
			year: year
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then((result) => {
				if (result.success) {
					vm.set('selectedYear', null);
					this.reloadGridStore();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onUp: function () {
		const vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			s = vm.get('gridStore'),
			selectedIndex = s.indexOf(r),
			selectedId = r.id,
			previousId = s.getData().getRange()[selectedIndex - 1].id;

		this.swapCarSegmentConfigurationRequest(selectedId, previousId);
	},

	onDown: function () {
		const vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			s = vm.get('gridStore'),
			selectedIndex = s.indexOf(r),
			selectedId = r.id,
			nextId = s.getData().getRange()[selectedIndex + 1].id;

		this.swapCarSegmentConfigurationRequest(selectedId, nextId);
	},

	onCarSegmentDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarSegmentDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					dlg.setLoading();
					BC.utils.RequestUtils
						.ajax({
							url: 'carSegment/deleteCarSegment.json',
							params: {
								carSegmentId: vm.get('carSegmentDetailData').carSegmentId,
								changeTimestamp: vm.get('carSegmentDetailData').changeTimestamp
							}
						})
						.then(function (result) {
							if (result.success) {
								me.reloadGridStore();
								dlg.hide();
							}
						}).always(dlg.setLoading.bind(dlg, false))
						.done();
				}
			}
		);
	},

	onCarSegmentEditClick: function () {
		const me = this,
			vm = me.getViewModel();

		vm.set('detailDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCarSegmentSave: function () {
		const me = this,
			vm = me.getViewModel(),
			mode = vm.get('detailDialogMode');

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.saveNewCarSegment();
		} else {
			me.modifyCarSegment();
		}
	},

	onCarSegmentCancel: function () {
		const me = this,
			vm = me.getViewModel();

		me.loadCarSegmentDetailData(vm.get('carSegmentId'), BC.utils.BehaviorUtils.modes.view);
	},

	onCarSegmentDetailDialogClose: function () {
		const me = this,
			v = me.getView(),
			dlg = v.getCarSegmentDetailDialog();

		dlg.form.reset();
		dlg.hide();
	},

	onYearChanged: function (component, newValue) {
		if (component.hasFocus || component.picker.hasFocus) {
			const me = this;

			if (newValue && typeof newValue === "object") {
				me.getViewModel().set('selectedYear', newValue.data.text);
			} else {
				me.getViewModel().set('selectedYear', newValue);
			}
			me.getViewModel().notify();
			me.reloadGridStore();
		}
	},

	reloadGridStore: function () {
		if (this.getViewModel().getStore('gridStore')) {
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	reloadYearComboStore: function () {
		if (this.getViewModel().getStore('yearComboStore')) {
			this.getViewModel().getStore('yearComboStore').reload();
		}
	},

	swapCarSegmentConfigurationRequest: function (currentRecordId, otherRecordId) {
		const url = 'carSegment/swapCarSegmentConfigurationSortOrder.json',
			v = this.getView();

		const params = {
			currentRecordId: currentRecordId,
			otherRecordId: otherRecordId
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: this.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(() => {
				this.reloadGridStore();
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onAddSegmentDialogOk: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedCarSegment = vm.get('selectedCarSegment'),
			params = {
				carSegmentId: selectedCarSegment.id,
				year: vm.get('selectedYear')
			};

		let dlg = v.getAddSegmentDialog();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'carSegment/createCarSegmentConfiguration.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function () {
				v.getAddSegmentDialog().hide();
				me.reloadGridStore();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onAddSegmentDialogClose: function () {
		this.getView().getAddSegmentDialog().hide();
	},

	loadCarSegmentDetailData: function (carSegmentId, mode) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarSegmentDetailDialog();

		let url,
			params;

		dlg.show();
		dlg.setLoading(true);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			url = 'carSegment/readCarSegmentDetailForNew.json';
			params = null;
		} else {
			url = 'carSegment/readCarSegmentDetailData.json';
			params = {
				carSegmentId: carSegmentId
			};
		}

		vm.set('detailDialogMode', mode);
		vm.set('modeTitle', ' - ' + BC.utils.BehaviorUtils.getModeLabel(mode));

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.carsegment.CarSegmentDetailOTOModel}
				 */
				const data = result.data;

				vm.set('carSegmentDetailData', data);
				vm.set('carSegmentId', data.carSegmentId);
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	saveNewCarSegment: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carSegmentDetailData = vm.get('carSegmentDetailData'),
			itoMetadata = PSAFS.modelGen.admin.carsegment.NewCarSegmentITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(carSegmentDetailData, itoMetadata),
			dlg = v.getCarSegmentDetailDialog();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'carSegment/createCarSegment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadCarSegmentDetailData(result.data.id, BC.utils.BehaviorUtils.modes.view);
					me.reloadGridStore();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	modifyCarSegment: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carSegmentDetailData = vm.get('carSegmentDetailData'),
			itoMetadata = PSAFS.modelGen.admin.carsegment.ChangedCarSegmentITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(carSegmentDetailData, itoMetadata),
			dlg = v.getCarSegmentDetailDialog();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'carSegment/modifyCarSegment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadCarSegmentDetailData(vm.get('carSegmentId'), BC.utils.BehaviorUtils.modes.view);
					me.reloadGridStore();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	}
});

