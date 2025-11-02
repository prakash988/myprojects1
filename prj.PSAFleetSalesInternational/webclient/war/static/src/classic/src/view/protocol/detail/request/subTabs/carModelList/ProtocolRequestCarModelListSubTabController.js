/**
 * Protocol Request Car Model List Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolRequestCarModelListSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Format',
		'PSAFS.component.protocol.carModelListDialog.CarModelListDialog',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog',
		'PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog'
	],

	uses: [
		'PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialog'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('firstRefreshFlag')) {
			vm.set('firstRefreshFlag', false);
		} else {
			me.getStore('protocolRequestGridStore').reload();
		}
	},

	updateDataCorrection: function (value) {
		const me = this,
			vm = me.getViewModel();
		if (value) {
			vm.set('gridConfig', PSAFS.EnumMetadata.grid.ProtocolRequestGridViewType.constants.DEFAULT.name);
			vm.set('dataCorrection', false);
		} else {
			me.getStore('protocolRequestGridStore').reload();
		}
	},

	/**
	 * @param {Ext.form.field.Date} dateField
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onValidSinceChange: function (dateField, newValue, oldValue) {
		if (!dateField.hasFocus) {
			return;
		}
		if (!dateField.isValid()) {
			return;
		}

		const vm = this.getViewModel(),
			params = {
				protocolRequestId: vm.get('protocolRequestId'),
				validSince: newValue,
				changeTimestamp: vm.get('protocolRequestData.changeTimestamp'),
				forceUpdate: false
			};
		this.doValidSinceChange(params);

	},

	/**
	 *
	 * @param params
	 */
	doValidSinceChange: function (params) {

		const me = this,
			v = me.getView(),
			vm = v.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/modifyProtocolRequestValidSince.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {

					/** @type {PSAFS.common.ModificationResultOTO} */
					const data = result.data;
					if (!data.success && data.message) {
						BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, data.message.text,
							function (choice) {
								if (choice === 'yes') {
									params.forceUpdate = true;
									me.doValidSinceChange(params);
								}
							});

					} else {
						if (v.hasListener('refreshrequest')) {
							v.fireEvent('refreshrequest');
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	onProtocolRequestGridStoreResponse: function (store, data) {
		const d = data.data,
			vm = this.getViewModel();

		vm.set('carModelSelectionType', d.carModelSelectionType);
		vm.set('carModelDefinitionType', d.carModelDefinitionType);
		vm.set(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkApprovalPermissionLevel.name,
			d.protocolRequestCarModelBulkApprovalPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkRejectionPermissionLevel.name,
			d.protocolRequestCarModelBulkRejectionPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelAddingPermissionLevel.name,
			d.carModelAddingPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name,
			d.carModelCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelListAddingPermissionLevel.name,
			d.carModelListAddingPermissionLevel
		);
		vm.set(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.validSinceData.name,
			d.validSinceData);
		if (d.carModelSelectionType === PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants.MANUAL.name) {
			vm.set('onlyOpenCarModels', true);
			vm.set('onlySignificantCarModels', true);
		} else {
			vm.set('onlyOpenCarModels', true);
			vm.set('onlySignificantCarModels', true);
		}
	},

	onAddingCarModelListBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let dlg = v.add({
			xtype: 'psafsCarModelListDialog',
			viewModel: {
				data: {
					urlPrefix: 'protocolRequest',
					/* LPTASK simon.kohout 20.12.2022 13:33 protocolId? :) */
					protocolId: vm.get('protocolRequestId'),
				}
			}
		});
		dlg.on('datachanged', function () {
			v.fireEvent('datachanged');
		}, me);
		dlg.show();
	},

	onAssignCarModelBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			cCarModelSelectionType = PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants,
			carModelSelectionType = vm.get('carModelSelectionType');

		let dlg;
		if (cCarModelSelectionType.SPECIFIC.name === carModelSelectionType) {
			dlg = v.getSpecificAssignCarModelDialog();
		} else if (cCarModelSelectionType.MANUAL.name === carModelSelectionType) {
			dlg = v.getManualAssignCarModelDialog();
		} else {
			throw 'Invalid selection type ' + carModelSelectionType;
		}

		dlg.show();
	},

	onCarModelAddClick: function () {
		this.openCustomProtocolRequestDialog(BC.utils.BehaviorUtils.modes.create, null);
	},

	/**
	 *
	 * @param mode mode record
	 * @param record
	 * @returns opened dialog
	 */
	openCustomProtocolRequestDialog: function (mode, record) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			protocolControllerName = 'protocolRequest',
			dlg = v.add(v.getProtocolCarModelDialog()),
			params = {
				protocolRequestId: vm.get('protocolRequestId'),
				protocolRequestCarModelId: record ? record.getId() : null
			};

		dlg.initDialog(
			mode,
			params,
			record,
			protocolControllerName);

		return dlg;
	},

	onProfitabilityStudyCarModelClick: function (view, rowIndex, colIndex, item, event, record) {
		const dlg = this.getView().add({
			xtype: 'psafsProfitabilityStudyCarModelDialog',
			viewModel: {
				data: {
					protocolCarModelId: record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelId.name),
					jsonController: 'protocolRequest'
				}
			}
		});
		dlg.show();
	},

	onBeforeCellEdit: function (plugin, cell) {
		const m = PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata,
			vm = this.getViewModel();
		if (cell.field === m.protocolRequestCarModelVersionCount.name) {
			if (BC.utils.BehaviorUtils.isEnabled(cell.record.get(m.carModelVersionAssignmentModificationPermissionLevel.name))) {
				this.openCarModelVersionAssignmentDialog(cell.record);
			}
		} else if (cell.field === m.protocolRequestCarModelOptionCount.name) {
			if (BC.utils.BehaviorUtils.isEnabled(cell.record.get(m.carModelOptionAssignmentModificationPermissionLevel.name))) {
				this.openCarModelOptionAssignmentDialog(cell.record);
			}
		} else if (cell.field === m.state.name) {
			if (BC.utils.BehaviorUtils.isEnabled(cell.record.get(m.protocolRequestCarModelStateSwitchingPermissionLevel.name))) {
				this.onSwitchProtocolRequestCarModelStateClick(cell.record);

			}
		}
		return false;
	},

	onAssignCarModel: function (selectedProtocolCarModel, protocolBaseConditionCarModelId) {
		const vm = this.getViewModel();
		/** @type {PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel} */

		if (selectedProtocolCarModel == null || !selectedProtocolCarModel.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selectable.name)) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.protocol.detail.discount.warning.CAR_MODEL_ALREADY_ASSIGNED);
			return;
		}

		const me = this,
			v = me.getView(),
			protocolRequestId = vm.get('protocolRequestId'),
			store = vm.getStore('protocolRequestGridStore'),
			cCarModelSelectionType = PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants,
			carModelSelectionType = vm.get('carModelSelectionType'),
			params = {
				protocolRequestId: protocolRequestId,
				protocolBaseConditionCarModelId: protocolBaseConditionCarModelId
			};
		let dlg;

		if (cCarModelSelectionType.SPECIFIC.name === carModelSelectionType) {
			dlg = v.getSpecificAssignCarModelDialog();
		} else if (cCarModelSelectionType.MANUAL.name === carModelSelectionType) {
			dlg = v.getManualAssignCarModelDialog();
		}
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/addCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					me.processProtocolRequestCarModelModificationResult(data, vm, v);
					dlg.setLoading(false);
					dlg.hide();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Object} value
	 */
	onValidSinceSelect: function (field, value) {
		if (!field.isValid()) {
			return;
		}
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			const vm = this.getViewModel(),
				params = {
					protocolRequestId: vm.get('validSinceData.protocolRequestId'),
					validSince: field.getValue(),
					changeTimestamp: vm.get('validSinceData.changeTimestamp'),
					forceUpdate: false
				};
			field.picker.hasFocus = false;

			//This check has to be here - otherwise the "modifyValidSince" request will called twice (the second with an error)
			if (value !== vm.get('validSinceData.validSince')) {
				this.doValidSinceChange(params);
			}
		}
	},

	/**
	 * @param {Number | null} value
	 * @param {Object} metadata
	 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel} record
	 * @returns {string}
	 */
	priceRenderer: function (value, metadata, record) {
		if (value) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.currencySymbol.name));
		}
		return '';
	},

	/**
	 * @param {String| null} value
	 * @param metadata
	 * @param {PSAFS.protocol.discount.ProtocolCarModelItemOTO} record
	 * @returns {string}
	 */
	carModelOptionCountRenderer: function (value, metadata, record) {
		const me = this,
			vm = me.getViewModel();
		if (record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.carModelOptionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			if (metadata.column.metadata.name === PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelOptionCount.name) {
				metadata.tdCls += ' bc-editable-cell';
			}
		}
		if (record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.carModelOptionAssignmentViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				me.openCarModelOptionAssignmentDialog(record);
			});
		}
		return value;
	},

	openCarModelOptionAssignmentDialog: function (record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let transactionId = vm.get('transactionId'),
			protocolRequestCarModelId = record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelId.name),
			changeTimestamp = record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.changeTimestamp.name),
			dlgMode = BC.utils.BehaviorUtils.modes.edit;
		vm.set('selectedProtocolRequestRecord', record);
		if (dlgMode === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
			dlgMode = BC.utils.BehaviorUtils.modes.view;
		}

		if (dlgMode === BC.utils.BehaviorUtils.modes.view) {
			transactionId = null;
		}

		let dlg = v.add({
			xtype: 'psafsCarModelOptionAssignmentDialog',
			viewModel: {
				data: {
					dialogMode: dlgMode,
					jsonControllerName: 'protocolRequest',
					dialogContext: {
						transactionId: transactionId,
						changeTimestamp: changeTimestamp,
						protocolCarModelId: protocolRequestCarModelId
					}
				}
			},
			listeners: {
				dialogdatachanged: me.carModelOptionOrVersionAssignmentDialogDataChanged.bind(me)
			},
		});
		dlg.show();
	},

	/**
	 * @param {String| null} value
	 * @param metadata
	 * @param {PSAFS.protocol.discount.ProtocolCarModelItemOTO} record
	 * @returns {string}
	 */
	carModelVersionCountRenderer: function (value, metadata, record) {
		const me = this,
			vm = me.getViewModel();
		if (record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.carModelVersionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			if (metadata.column.metadata.name === PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelVersionCount.name) {
				metadata.tdCls += ' bc-editable-cell';
			}
		}
		if (record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.carModelVersionAssignmentViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				me.openCarModelVersionAssignmentDialog(record);
			});
		}
		return value;
	},

	openCarModelVersionAssignmentDialog: function (record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let transactionId = vm.get('transactionId'),
			protocolRequestCarModelId = record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelId.name),
			changeTimestamp = record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.changeTimestamp.name),
			dlgMode = BC.utils.BehaviorUtils.modes.edit;
		vm.set('selectedProtocolRequestRecord', record);
		if (dlgMode === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.carModelVersionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
			dlgMode = BC.utils.BehaviorUtils.modes.view;
		}
		if (dlgMode === BC.utils.BehaviorUtils.modes.view) {
			transactionId = null;
		}
		let dlg = v.add({
			xtype: 'psafsCarModelVersionDialog',
			viewModel: {
				data: {
					dialogMode: dlgMode,
					jsonControllerName: 'protocolRequest',
					dialogContext: {
						transactionId: transactionId,
						changeTimestamp: changeTimestamp,
						protocolCarModelId: protocolRequestCarModelId
					}
				}
			},
			listeners: {
				dialogdatachanged: me.carModelOptionOrVersionAssignmentDialogDataChanged.bind(me)
			},
		});
		dlg.show();
	},

	/**
	 * @param {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO} data
	 */
	carModelOptionOrVersionAssignmentDialogDataChanged: function (data) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		me.processProtocolRequestCarModelModificationResult(data, vm, v);
	},

	onProtocolRequestCarModelModificationClick: function (cmp, event) {
		if (!event.record) {
			return;
		}

		this.getViewModel().set('selectedProtocolRequestRecord', event.record);

		/** @type {PSAFS.view.protocol.detail.request.dialog.DiscountLineDialog} */
		const dialog = this.getView().getDiscountLineDialog();
		dialog.on('dialogdatachanged', this.discountLineDialogDataChanged, this);
		dialog.show();
		dialog.initDialog(event.record.getId());
	},
	/**
	 * @param {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO} data
	 */
	discountLineDialogDataChanged: function (data) {
		this.processProtocolRequestCarModelModificationResult(data, this.getViewModel(), this.getView());
	},

	updateValidSinceData: function (newData) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		if (newData) {
			vm.set('validSinceData', newData);
			vm.notify();
			v.lookupReference('validSinceDateField').validate();
		}
	},

	onProtocolRequestCarModelReplaceClick: function (cmp, event) {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			record = event.record,
			params = {
				protocolRequestCarModelId: record.getId(),
				changeTimestamp: record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.changeTimestamp.name),
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/replaceCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					me.processProtocolRequestCarModelModificationResult(data, vm, v);
					vm.notify();

					const dialog = me.openCustomProtocolRequestDialog(BC.utils.BehaviorUtils.modes.edit, record);
					dialog.on({
						cancelModification: { fn: (updatedRecord) => me.resetProtocolCarModel(updatedRecord), scope: me, single: true },
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	onProtocolModifyCarModelClick: function (button, event) {
		const me = this,
			record = event.record;

		me.openCustomProtocolRequestDialog(BC.utils.BehaviorUtils.modes.edit, record);
	},

	onProtocolResetClick: function (button, event) {
		const me = this,
			record = event.record;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.protocol.request.prompt.RESET_CAR_MODEL,
			function (choice) {
				if (choice === 'yes') {
					me.resetProtocolCarModel(record);
				}
			}
		);
	},

	resetProtocolCarModel(record) {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel();

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/resetProtocolRequestCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolRequestCarModelId: record.getId(),
					changeTimestamp: record.getData().changeTimestamp
				}),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					me.processProtocolRequestCarModelModificationResult(data, vm, v);
					if (!data.currentProtocolRequestCarModelItem) {
						vm.getStore('protocolRequestGridStore').remove(record);
						vm.set('selectedProtocolRequestRecord', null);
					}

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {String} mode
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @param {Ext.data.Model} record
	 */
	onProtocolCarModelDialogSave: function (mode, carModelOTO, carModelITO, record) {
		if (BC.utils.BehaviorUtils.modes.create === mode) {
			this.createNewModel(carModelITO);
		} else if (BC.utils.BehaviorUtils.modes.edit === mode) {
			this.modifyCarModel(carModelOTO, carModelITO, record);
		} else {
			throw 'Unsupported mode!' + mode;
		}
	},


	createNewModel: function (carModelITO) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			params = {
				carModel: carModelITO,
				protocolRequestId: vm.get('protocolRequestId')

			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/createCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					me.processProtocolRequestCarModelModificationResult(data, vm, v);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO} result
	 * @param {Ext.app.ViewModel} vm
	 */
	processProtocolRequestCarModelModificationResult: function (result, vm, v) {
		if (result.currentProtocolRequestCarModelItem) {
			const store = vm.getStore('protocolRequestGridStore');
			let record = store.getById(result.currentProtocolRequestCarModelItem.protocolRequestCarModelId);
			if (record) {
				record.set(result.currentProtocolRequestCarModelItem);
			} else {
				const records = store.insert(0, result.currentProtocolRequestCarModelItem);
				vm.set('selectedProtocolRequestRecord', records[0]);
			}
		}
		if (result.protocolRequestData) {
			//vm.set('protocolRequestData', result.protocolRequestData);
			const protocolRequestData = vm.get('protocolRequestData');
			for (const key in protocolRequestData) {
				if (protocolRequestData[key] === result.protocolRequestData[key]) {
					continue;
				}
				if (Ext.isObject(protocolRequestData[key]) && Ext.isObject(result.protocolRequestData[key]) && protocolRequestData[key].id && protocolRequestData[key].id === result.protocolRequestData[key].id) {
					continue;
				}
				vm.set('protocolRequestData.' + key + '', result.protocolRequestData[key]);
			}

			vm.set('protocolRequestId', result.protocolRequestData.protocolRequestId);
		}
		this.updateValidSinceData(result.validSinceData);

		if (result.protocolRequestCarModelBulkApprovalPermissionLevel) {
			vm.set(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkApprovalPermissionLevel.name, result.protocolRequestCarModelBulkApprovalPermissionLevel);
		}
		if (result.protocolRequestCarModelBulkRejectionPermissionLevel) {
			vm.set(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkRejectionPermissionLevel.name, result.protocolRequestCarModelBulkRejectionPermissionLevel);
		}
		if(v.hasListener('modelmodification')){
			v.fireEvent('modelmodification');
		}
		if (result.message) {
			BC.utils.MessageUtils.showMsgBox(result.message);
		}
	},

	/**
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @param {Ext.data.Model} record
	 */
	modifyCarModel: function (carModelOTO, carModelITO, record) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			url = 'protocolRequest/modifyCarModel.json',
			store = vm.getStore('protocolRequestGridStore'),
			params = {
				protocolCarModelId: record.getId(),
				changeTimestamp: record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.changeTimestamp.name),
				carModel: carModelITO,
				carModelChangeTimestamp: carModelOTO.changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		const saveFn = function (forceUpdate) {
			v.setLoading(true);
			params.forceUpdate = forceUpdate;
			BC.utils.RequestUtils
				.ajax({
					url: url,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
				})
				.then(function (result) {
					/**
					 * @type {PSAFS.protocol.request.ProtocolRequestCarModelDefinitionModificationResultOTO}
					 */
					const data = result.data;
					if (result.success && data) {

						if (!data.success && data.carModelDefinitionReduced) {
							Ext.MessageBox.show({
								msg: PSAFS.i18n.text.protocol.request.carmodeldialog.msg.REDUCEDLCDVCODES,
								buttons: Ext.MessageBox.OKCANCEL,
								icon: Ext.MessageBox.WARNING,
								fn: function (btn) {
									if (btn === 'ok') {
										saveFn(true);
									}
								}
							});
						} else {
							me.processProtocolRequestCarModelModificationResult(data, vm, v);
						}
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		};

		saveFn(false);
	},

	/**
	 * Prepares data filter parameter - This format is necessary for used java controller.
	 * e.g.
	 @RequestParam(value = "carModel") BCiCarModelITO aCarModelITO,
	 @RequestParam(value = "carModelChangeTimestamp") Long aCarModelChangeTimestamp,
	 @RequestParam(value = "dataFilter")
	 *
	 * @param store
	 * @returns Data filter
	 */
	prepareDataFilter: function (store) {
		var options = {},
			proxy = store.getProxy();

		store.setLoadOptions(options);

		var operation = proxy.createOperation('read', options),
			params = proxy.getParams(operation);

		if (params.simpleCriteria) {
			params.simpleCriteria = Ext.JSON.decode(params.simpleCriteria);
		}
		if (params.sort) {
			params.sort = Ext.JSON.decode(params.sort);
		}

		return params;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onAcceptAllClick: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			params = {
				protocolRequestId: vm.get('protocolRequestId')

			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/bulkApproveProtocolRequestCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.common.ModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}

					if (data.success) {
						v.fireEvent('datachanged')
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onRejectAllClick: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			params = {
				protocolRequestId: vm.get('protocolRequestId')

			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/bulkRejectProtocolRequestCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.common.ModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}

					if (data.success) {
						v.fireEvent('datachanged')
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSwitchProtocolRequestCarModelStateClick: function (record) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			params = {
				protocolRequestCarModelId: record.get('protocolRequestCarModelId'),
				changeTimestamp: record.get('changeTimestamp')

			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/switchProtocolRequestCarModelState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestCarModelStateSwitchingResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					if (data.success) {
						me.processProtocolRequestCarModelModificationResult(data.modificationResult, vm, v);
					} else {
						me.onProtocolRequestCarModelModificationClick(null, { record: record });
						BC.utils.MessageUtils.showMsgBox({
							msg: PSAFS.i18n.text.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTabController.msg.CANNOT_SWITCH_AUTOMATICALLY,
							type: BC.utils.MessageUtils.types.WARNING
						});
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});