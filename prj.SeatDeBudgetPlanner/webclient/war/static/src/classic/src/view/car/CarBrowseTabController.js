/**
 * Car BrowseT ab Controller
 *
 * @author marek.svoboda
 * @since 20.09.2021
 */
Ext.define('SDBP.view.car.CarBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarBrowseTabController',

	requires: [
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.TaskUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.car.ChangedCarDataITOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDBP.modelGen.car.BulkModifyCarDataOTOModel',
		'SDBP.modelGen.car.CarItemOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			id = vm.get('selectedRecord.carId'),
			comNumber = vm.get('selectedRecord.commissionNumber');

		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openCarDetail(id, comNumber);
		}
	},
	onVinUpload: function () {
		this.getViewModel().set("carSelectionDocumentType", SDBP.EnumMetadata.car.CarSelectionDocumentType.constants.VIN.name);
		this.getView().getCarSelectionDialog().show();
	},
	onCommissionYearAndNumberUpload: function () {
		this.getViewModel().set("carSelectionDocumentType", SDBP.EnumMetadata.car.CarSelectionDocumentType.constants.COMMISSION_NUMBER_AND_YEAR.name);
		this.getView().getCarSelectionDialog().show();
	},

	filterSelected: function () {
		const filterPlugin = this.getView().lookupReference('carGrid').getPlugin('carBrowseFilter');

		filterPlugin.clearValues();
		filterPlugin.fields.map[SDBP.modelGen.car.CarItemOTOModel.metadata.isSelected.name].setValue(true);
		// set filter also loads data acorrding to filter
		filterPlugin.setFilter(filterPlugin.getFilters());
	},

	selectCars: function () {
		const me = this,
			vm = me.getViewModel(),
			document = vm.get('uploadedDocument'),
			view = me.getView(),
			dlg = view.getCarSelectionDialog();


		if (document == null) {
			return;
		}

		const transactionSelectionPlugin = view.lookupReference('carGrid').getPlugin('carTransactionSelectionGridPlugin');

		transactionSelectionPlugin.doInTransactionalContext(function () {
			dlg.hide();
			BC.utils.TaskUtils.runTaskProcess({
				renderTo: Ext.getBody(),
				requestConfig: {
					params: {
						transactionId: vm.get('transactionId'),
						carFilter: vm.get('carFilter'),
						documentId: document.id,
						carSelectionDocumentType: vm.get('carSelectionDocumentType')
					},
					url: 'car/readSelectCarsAsyncProcess.json'
				},
				tContext: vm.get('tContext'),
				refreshType: 'progress',
				finishCallbackFn: function (result, success) {
					const data = result.data;
					if (success && data) {
						const markedCarsText = Ext.String.format(SDBP.i18n.text.view.car.VinUploadDialog.MARKED, data.selectedCars);
						let notFoundCarText = '';

						data.notFoundCarList.forEach(function (value) {
							if (value) {
								notFoundCarText = notFoundCarText + value + '<br>'
							}
						});

						vm.set('markedCarsText', markedCarsText);
						vm.set('notFoundCarText', notFoundCarText);

						view.getCarSelectionResultDialog().show();
						me.filterSelected();

					}
				}
			}, true);

		});


	},

	/** @param {SDBP.car.CarBrowseViewOTO} result */
	onResponseData: function (store, result) {
		this.getViewModel().set('carDataBulkModificationPermissionLevel', result.data.carDataBulkModificationPermissionLevel);
	},

	onBeforeLoadGrid: function (store) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			planningParameterDefinitionType = vm.get('planningParameterDefinitionType'),
			planningParameterId = vm.get('planningParameterId'),
			gridLoaded = vm.get('gridLoaded');


		if (!gridLoaded && planningParameterDefinitionType != null && planningParameterId != null) {

			const transactionSelectionPlugin = view.lookupReference('carGrid').getPlugin('carTransactionSelectionGridPlugin');

			transactionSelectionPlugin.doInTransactionalContext(function () {

				BC.utils.TaskUtils.runTaskProcess({
					renderTo: Ext.getBody(),
					requestConfig: {
						params: {
							transactionId: vm.get('transactionId'),
							carFilter: vm.get('carFilter'),
							planningParameterDefinitionType: planningParameterDefinitionType,
							planningParameterId: planningParameterId
						},
						url: 'car/readSelectCarsByPlanningAsyncProcess.json'
					},
					tContext: vm.get('tContext'),
					refreshType: 'progress',
					finishCallbackFn: function (result, success) {
						if (success) {
							vm.set('gridLoaded', true);
							me.filterSelected();
						}
					}
				}, true);

			});

			return false;
		}


	},

	onBulkModifyOpenDialog: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = view.getBulkModifyDialog(),
			fss = dlg.getForm().query('fieldset'),
			params = {
				transactionId: vm.get('transactionId'),
				carFilter: vm.get('carFilter')
			};


		let i = fss && fss.length || 0;

		dlg.show();
		dlg.setLoading();

		while (i--) {
			fss[i].checkboxCmp.setValue(false);
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'car/readBulkModifyCarData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {

				/** @type {SDBP.car.BulkModifyCarDataOTO} */
				const data = result.data;

				if (result.success && data) {

					const m = SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata;

					vm.set('selectedCount', data.selectedCarCount);
					vm.set(m.plannedTransshipPointDepartureDateModificationPermissionLevel.name, data.plannedTransshipPointDepartureDateModificationPermissionLevel);
					vm.set(m.plannedTransshipPointArrivalDateModificationPermissionLevel.name, data.plannedTransshipPointArrivalDateModificationPermissionLevel);
					vm.set(m.plannedStockArrivalDateModificationPermissionLevel.name, data.plannedStockArrivalDateModificationPermissionLevel);
					vm.set(m.plannedCustomerDeliveryDateModificationPermissionLevel.name, data.plannedCustomerDeliveryDateModificationPermissionLevel);
					vm.set(m.correctedActualTransshipPointDepartureDateModificationPermissionLevel.name, data.correctedActualTransshipPointDepartureDateModificationPermissionLevel);
					vm.set(m.correctedActualTransshipPointArrivalDateModificationPermissionLevel.name, data.correctedActualTransshipPointArrivalDateModificationPermissionLevel);
					vm.set(m.correctedActualStockArrivalDateModificationPermissionLevel.name, data.correctedActualStockArrivalDateModificationPermissionLevel);

					dlg.setMode(BC.utils.BehaviorUtils.modes.view, true);
				}
			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();
	},


	onBulkModifyCloseDialog: function () {
		const dlg = this.lookupReference('bulkModifyDialog');

		dlg.getForm().reset();
		dlg.hide();
	},

	onBulkModify: function () {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			dlg = me.lookupReference('bulkModifyDialog'),
			form = dlg.getForm(),
			values = form.getValues(),
			/** @type SDBP.car.ChangedCarDataITO */
			data = BC.utils.RecordUtils.getByTOMetadata(values, SDBP.modelGen.car.ChangedCarDataITOModel.metadata);


		for (const key in data) {
			const historyValue = data[key];
			if (historyValue && Ext.isDate(historyValue.value)) {
				historyValue.value = BC.utils.DateUtils.formatDate(historyValue.value, BC.utils.DateUtils.formats.SERVER)
			}
		}

		const params = {
			carFilter: vm.get('carFilter'),
			transactionId: vm.get('transactionId'),
			bulkData: data
		}


		dlg.hide();

		BC.utils.TaskUtils.runAsyncTaskProcess({
			requestConfig: {
				url: 'car/readBulkModifyCarDataAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			renderTo: view.getEl(),
			processTitle: SDBP.i18n.text.common.text.TASK_RUNNING,
			processText: SDBP.i18n.text.view.car.CarBrowseTabController.bulk_modification.BULK_MODIFICATION_RUNNING,
			statusInterval: 2000,
			refreshType: 'progress',
			finishCallbackFn: function (result, success) {
				form.reset();
				if (success) {
					if (result && result.data && result.data > 0) {
						BC.utils.MessageUtils.showMsgBox({
							type: BC.utils.MessageUtils.types.WARNING,
							msg: Ext.String.format(SDBP.i18n.text.view.car.CarBrowseTabController.bulk_modification.INCONSISTENCY_WARNING, result.data)
						})
					}
					me.onRefresh();
				}
			}
		});

	},

	/**
	 * @param {Ext.form.FieldSet} fs
	 * @return {boolean}
	 */
	onFieldsetBeforeExpand: function (fs) {
		const editor = fs.down('sdbpValueDescriptionEditor');
		editor.setMode(BC.utils.BehaviorUtils.modes.edit);
		// editor.validate();
		return false;
	},

	/** @param {Ext.form.FieldSet} fs
	 * @return {boolean}
	 */
	onFieldsetBeforeCollapse: function (fs) {
		const editor = fs.down('sdbpValueDescriptionEditor');
		editor.setMode(BC.utils.BehaviorUtils.modes.view);
		return false;
	}
});
