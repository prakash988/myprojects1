/**
 * Car Brand BrowseTab Controller
 *
 * @author Vivek.gn
 * @since 09-04-2021
 */
Ext.define('PSAFS.view.admin.carBrand.CarBrandBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarBrandBrowseTabController',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.carbrand.CarBrandConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel',
		'PSAFS.modelGen.admin.carbrand.ChangedCarBrandITOModel',
		'PSAFS.modelGen.admin.carbrand.ExternalCarBrandDataITOModel',
		'PSAFS.modelGen.admin.carbrand.ExternalCarBrandDataOTOModel',
		'PSAFS.modelGen.admin.carbrand.NewCarBrandITOModel'
	],

	onRefresh: function () {
		this.reloadGridStore();
	},

	onRender: function () {
		this.getViewModel().notify();
		this.getView().setLoading(true);
		this.onRefresh();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.carbrand.CarBrandConfigurationBrowseViewOTO} */
			d = data.data,
			v = this.getView();

		vm.set(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationBrowseViewOTOModel.metadata.carBrandConfigurationCreationPermissionLevel.name,
			d.carBrandConfigurationCreationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationBrowseViewOTOModel.metadata.carBrandConfigurationCopyingPermissionLevel.name,
			d.carBrandConfigurationCopyingPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationBrowseViewOTOModel.metadata.carBrandConfigurationModificationPermissionLevel.name,
			d.carBrandConfigurationModificationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationBrowseViewOTOModel.metadata.carBrandCreationPermissionLevel.name,
			d.carBrandCreationPermissionLevel);

		vm.set('selectedYear', d.year);
		vm.set('selectedMarket', d.market);

		vm.set('externalCarPoolCarBrandCodeLabel', d.externalCarPoolCarBrandCodeLabel);
		vm.set('externalCarBrandDataViewingPermissionLevel', d.externalCarBrandDataViewingPermissionLevel);

		v.setLoading(false);
	},

	onAddCarBrand: function () {
		this.getViewModel().getStore('addBrandComboStore').reload();
		this.getView().getAddCarBrandDialog().show();
	},

	onCreateNewCarBrand: function () {
		this.loadCarBrandDetailData(null, BC.utils.BehaviorUtils.modes.create);
	},

	onDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord');
		if (selectedRecord) {
			me.loadCarBrandDetailData(
				selectedRecord.get(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata.carBrandId.name),
				BC.utils.BehaviorUtils.modes.view);
		}
	},

	onRemove: function () {
		const url = 'carBrand/deleteCarBrandConfiguration.json',
			v = this.getView(),
			vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			selectedId = r.id,
			timestamp = r.data.changeTimestamp;

		const params = {
			carBrandConfigurationId: selectedId,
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
		const url = 'carBrand/copyCarBrandConfigurations.json',
			v = this.getView(),
			vm = this.getViewModel(),
			year = vm.get('selectedYear');

		const params = {
			sourceYear: year,
			marketId: vm.get('selectedMarket').id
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

		this.swapCarBrandConfigurationRequest(selectedId, previousId);
	},

	onDown: function () {
		const vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			s = vm.get('gridStore'),
			selectedIndex = s.indexOf(r),
			selectedId = r.id,
			nextId = s.getData().getRange()[selectedIndex + 1].id;

		this.swapCarBrandConfigurationRequest(selectedId, nextId);
	},

	onCarBrandDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarBrandDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					dlg.setLoading();
					BC.utils.RequestUtils
						.ajax({
							url: 'carBrand/deleteCarBrand.json',
							params: {
								carBrandId: vm.get('carBrandDetailData').carBrandId,
								changeTimestamp: vm.get('carBrandDetailData').changeTimestamp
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

	onCarBrandEditClick: function () {
		const me = this,
			vm = me.getViewModel();

		vm.set('detailDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCarBrandDetailSave: function () {
		const me = this,
			vm = me.getViewModel(),
			mode = vm.get('detailDialogMode');

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.saveNewCarBrand();
		} else {
			me.modifyCarBrand();
		}
	},

	onCarBrandCancel: function () {
		const me = this,
			vm = me.getViewModel();

		me.loadCarBrandDetailData(vm.get('carBrandId'), BC.utils.BehaviorUtils.modes.view);
	},

	onCarBrandDetailDialogClose: function () {
		const me = this,
			v = me.getView(),
			dlg = v.getCarBrandDetailDialog();

		dlg.form.reset();
		dlg.hide();
	},

	onMarketChanged: function (component, newValue) {
		if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
			this.getViewModel().set('selectedMarket', newValue.data);
			this.getViewModel().notify();
			this.reloadGridStore();
		}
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

	swapCarBrandConfigurationRequest: function (currentRecordId, otherRecordId) {
		const url = 'carBrand/swapCarBrandConfigurationSortOrder.json',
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

	onAddCarBrandDialogOk: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedCarBrand = vm.get('selectedCarBrand'),
			params = {
				marketId: vm.get('selectedMarket').id,
				carBrandId: selectedCarBrand.id,
				year: vm.get('selectedYear')
			};

		let dlg = v.getAddCarBrandDialog();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/createCarBrandConfiguration.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function () {
				v.getAddCarBrandDialog().hide();
				me.reloadGridStore();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onAddCarBrandDialogClose: function () {
		this.getView().getAddCarBrandDialog().hide();
	},

	loadCarBrandDetailData: function (carBrandId, mode) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarBrandDetailDialog();

		let url,
			params;

		dlg.show();
		dlg.setLoading(true);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			url = 'carBrand/readCarBrandDetailForNew.json';
			params = null;
		} else {
			url = 'carBrand/readCarBrandDetail.json';
			params = {
				carBrandId: carBrandId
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
				 * @type{PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel}
				 */
				const data = result.data;

				vm.set('carBrandDetailData', data);
				vm.set('carBrandId', data.carBrandId);
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	saveNewCarBrand: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carBrandDetailData = vm.get('carBrandDetailData'),
			itoMetadata = PSAFS.modelGen.admin.carbrand.NewCarBrandITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(carBrandDetailData, itoMetadata),
			dlg = v.getCarBrandDetailDialog();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/createCarBrand.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadCarBrandDetailData(result.data.id, BC.utils.BehaviorUtils.modes.view);
					me.reloadGridStore();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	modifyCarBrand: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carBrandDetailData = vm.get('carBrandDetailData'),
			itoMetadata = PSAFS.modelGen.admin.carbrand.ChangedCarBrandITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(carBrandDetailData, itoMetadata),
			dlg = v.getCarBrandDetailDialog();

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/modifyCarBrand.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.loadCarBrandDetailData(vm.get('carBrandId'), BC.utils.BehaviorUtils.modes.view);
					me.reloadGridStore();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onExternalCarBrandDataViewButtonClick: function (cmp, event) {
		if (!event.record) {
			return;
		}

		this.openExternalCarBrandConfigurationDialog(event.record);
	},

	/**
	 * @param {PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel} record
	 */
	openExternalCarBrandConfigurationDialog: function (record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		let params = {
			carBrandId: record.get(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata.carBrandId.name),
			marketId: BC.utils.RecordUtils.idOf(vm.get('selectedMarket'))
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/readExternalCarBrandData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.admin.carbrand.ExternalCarBrandDataOTO} data
				 */
				const data = result.data;
				if (result.success) {
					vm.set('externalCarBrandConfigurationDialogData', data);
					let dlg = v.add(me.externalCarBrandDialog);
					dlg.show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onExternalCarBrandConfigurationDialogSaveClick: function (btn) {
		const me = this,
			dlg = btn.up('bcFormDialogWindow'),
			vm = me.getViewModel();

		dlg.setLoading(true);

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('externalCarBrandConfigurationDialogData'), PSAFS.modelGen.admin.carbrand.ExternalCarBrandDataITOModel.metadata);
		params.marketId = vm.get('externalCarBrandConfigurationDialogData.market.id');

		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/modifyExternalCarBrandData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onCancelDialogEdit(btn);
					me.reloadGridStore();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onExternalCarBrandConfigurationDialogEditClick: function () {
		const vm = this.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancelDialogEdit: function (btn) {
		const vm = this.getViewModel(),
			dlg = btn.up('bcFormDialogWindow');

		dlg.setLoading(true);

		let params = {
			carBrandId: vm.get('externalCarBrandConfigurationDialogData.carBrandId'),
			marketId: vm.get('externalCarBrandConfigurationDialogData.market.id')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'carBrand/readExternalCarBrandData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.admin.carbrand.ExternalCarBrandDataOTO} data
				 */
				const data = result.data;
				if (result.success) {
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('externalCarBrandConfigurationDialogData', data);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCloseDialog: function (btn) {
		btn.up('bcFormDialogWindow').destroy();
	},

	externalCarBrandDialog: {
		xtype: 'bcFormDialogWindow',
		title: PSAFS.i18n.text.admin.carBrand.CarBrandBrowseTabController.externalCarBrandConfigurationDialog.TITLE,
		width: 500,
		closable: false,
		constrain: true,
		modal: true,
		modeHolder: true,
		autoForceMode: true,
		bind: {
			mode: '{dialogMode}'
		},
		form: {
			xtype: 'bcFormPanel',
			bindToRecord: 'externalCarBrandConfigurationDialogData',
			margin: 0,
			padding: 0,
			markEditableFields: true,
			trackResetOnLoad: true,
			bbar: [
				'->',
				PSAFS.component.Button.createButtonSave({
					handler: 'onExternalCarBrandConfigurationDialogSaveClick',
					formBind: true,
				}),
				PSAFS.component.Button.createButtonEdit({
					handler: 'onExternalCarBrandConfigurationDialogEditClick',
					bind: {
						permissionLevel: '{externalCarBrandConfigurationDialogData.externalCarBrandDataModificationPermissionLevel}'
					}
				}),
				PSAFS.component.Button.createButtonCancel({
					handler: 'onCancelDialogEdit'
				}),
				PSAFS.component.Button.createButtonClose({
					handler: 'onCloseDialog',
				})
			],
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				margin: '5 0 0 0',
				labelWidth: 260
			},
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.admin.carBrand.CarBrandBrowseTabController.externalCarBrandConfigurationDialog.CARBRANDNAME,
					metadata: PSAFS.modelGen.admin.carbrand.ExternalCarBrandDataOTOModel.metadata.carBrandName,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.admin.carBrand.CarBrandBrowseTabController.externalCarBrandConfigurationDialog.externalCarPoolCarBrandCode.DEFAULT_LABEL,
					bind: {
						fieldLabel: '{externalCarBrandConfigurationDialogData.externalCarPoolCarBrandCodeLabel}'
					},
					metadata: PSAFS.modelGen.admin.carbrand.ExternalCarBrandDataOTOModel.metadata.externalCarPoolCarBrandCode,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				},
			]
		}
	}
});