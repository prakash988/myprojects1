/**
 * Protocol Base Condition Car Model Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionCarModelBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.dom.Element',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel'
	],

	uses: [
		'BC.utils.NumberUtils',
		'PSAFS.component.carModelVersionListDialog.CarModelVersionListDialog',
		'PSAFS.view.protocol.baseConditionCarModel.dialog.CarModelSearchDialog'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTO} */
			d = data.data;

		vm.set('carModelDefinitionType', d.carModelDefinitionType);
		vm.set(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel.metadata.protocolBaseConditionCarModelListExportPermissionLevel.name,
			d.protocolBaseConditionCarModelListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel.metadata.protocolBaseConditionCarModelAddingPermissionLevel.name,
			d.protocolBaseConditionCarModelAddingPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel.metadata.protocolBaseConditionCarModelDataModificationPermissionLevel.name,
			d.protocolBaseConditionCarModelDataModificationPermissionLevel
		);
	},

	onLcdvVersionsButtonClick: function (cmp, event) {
		if (!event.record) {
			return;
		}
		this.getViewModel().set('selectedRecord', event.record);
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let mode = vm.get('subTabMode');
		if (!BC.utils.BehaviorUtils.isEnabled(event.record.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata.protocolBaseConditionCarModelDefaultCarModelVersionModificationPermissionLevel.name))) {
			mode = BC.utils.BehaviorUtils.modes.view;
		}
		let dlg = v.add({
			xtype: 'psafsCarModelVersionListDialog',
			viewModel: {
				data: {
					jsonControllerName: 'protocolBaseCondition',
					carModelId: event.record.get('protocolBaseConditionCarModelId'),
					carModelChangedTimestamp: event.record.get('changeTimestamp'),
					transactionId: vm.get('transactionId'),
					dialogMode: mode
				}
			}
		});
		dlg.on('datachanged', me.onCarModelVersionListChanged, me);
		dlg.show();
	},

	/**
	 * @param {PSAFS.common.BigDecimalCellValueOTO | null} value
	 * @param {Object} metadata
	 * @param {PSAFS.protocol.condition.ProtocolBaseConditionCarModelItemOTO} record
	 * @returns {string}
	 */
	defaultDiscountRenderer: function (value, metadata, record) {
		if (value) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				metadata.tdCls += ' bc-editable-cell';
			}
			if (!Ext.isEmpty(value.value)) {
				metadata.tdAttr = 'data-qtip="' + Ext.String.htmlEncode(value.value) + '"';
			}
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return '';
	},

	/**
	 * @param {PSAFS.common.BigDecimalCellValueOTO | null} value
	 * @param {Object} metadata
	 * @param {PSAFS.protocol.condition.ProtocolBaseConditionCarModelItemOTO} record
	 * @returns {string}
	 */
	defaultDealerRestMarginRenderer: function (value, metadata, record) {
		if (value) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				metadata.tdCls += ' bc-editable-cell';
			}
			if (!Ext.isEmpty(value.value)) {
				metadata.tdAttr = 'data-qtip="' + Ext.String.htmlEncode(value.value) + '"';
			}
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return '';
	},

	/**
	 * @param {PSAFS.common.BigDecimalCellValueOTO | null} value
	 * @param {Object} metadata
	 * @param {PSAFS.protocol.condition.ProtocolBaseConditionCarModelItemOTO} record
	 * @returns {string}
	 */
	defaultDealerRestMarginAmountRenderer: function (value, metadata, record) {
		if (value) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				metadata.tdCls += ' bc-editable-cell';
			}
			if (!Ext.isEmpty(value.value)) {
				metadata.tdAttr = 'data-qtip="' + Ext.String.htmlEncode(value.value) + '"';
			}
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + record.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata.currencySymbol.name));
		}
		return '';
	},

	/**
	 * @param{PSAFS.protocol.condition.ProtocolBaseConditionCarModelItemOTO} data
	 */
	onCarModelVersionListChanged: function (data) {
		if (data) {
			const store = this.getStore('gridStore'),
				record = store.getById(data.protocolBaseConditionCarModelId);
			if (record) {
				record.set(data);
			}
		}
	},

	onEdit: function () {
		const v = this.getView(),
			me = this,
			vm = me.getViewModel();

		let params = { protocolBaseConditionId: vm.get('protocolBaseConditionId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/startProtocolBaseConditionCarModelTransaction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.common.StartTransactionResultOTO} data
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
					vm.set('transactionId', data.transactionId);
					if (data.reloadRequired) {
						me.onRefresh();
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEditCancel: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {

					let params = {
						protocolBaseConditionId: vm.get('protocolBaseConditionId'),
						transactionId: vm.get('transactionId')
					};

					v.setLoading();

					BC.utils.RequestUtils
						.ajax({
							url: 'protocolBaseCondition/rollbackProtocolBaseConditionCarModelTransaction.json',
							tContext: vm.get('tContext'),
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							if (result.success) {
								vm.set('transactionId', null);
								vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
								vm.notify();   // to be a new transactionId written/bound into grid's store
								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');  // to refresh browse tab
								}
								me.onRefresh();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	onSave: function () {
		const v = this.getView(),
			me = this,
			vm = me.getViewModel();

		let params = {
			protocolBaseConditionId: vm.get('protocolBaseConditionId'),
			transactionId: vm.get('transactionId')
		};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/commitProtocolBaseConditionCarModelTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('transactionId', null);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					vm.notify();   // to be a new transactionId written/bound into grid's store
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');  // to refresh browse tab
					}
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCellEdit: function (editor, cell) {
		const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata;
		if (cell.value === cell.originalValue.value) {
			return;
		}
		if (cell.field === m.defaultDiscount.name) {
			this.modifyDefaultDiscount(cell);
		} else if (cell.field === m.defaultDealerRestMargin.name) {
			this.modifyDefaultDealerRestMargin(cell);
		} else if (cell.field === m.defaultDealerRestMarginAmount.name) {
			this.modifyDefaultDealerRestMarginAmount(cell);
		}
	},

	modifyDefaultDiscount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata;

		let params = {
			protocolBaseConditionCarModelId: cell.record.get(m.protocolBaseConditionCarModelId.name),
			transactionId: vm.get('transactionId'),
			changeTimestamp: cell.originalValue[m.changeTimestamp.name],
			defaultDiscount: cell.value
		};
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/modifyProtocolBaseConditionCarModelDefaultDiscount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(data, cell);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyDefaultDealerRestMargin: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata;

		let params = {
			protocolBaseConditionCarModelId: cell.record.get(m.protocolBaseConditionCarModelId.name),
			transactionId: vm.get('transactionId'),
			changeTimestamp: cell.originalValue[m.changeTimestamp.name],
			defaultDealerRestMargin: cell.value
		};
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/modifyProtocolBaseConditionCarModelDefaultDealerRestMargin.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(data, cell);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyDefaultDealerRestMarginAmount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata;

		let params = {
			protocolBaseConditionCarModelId: cell.record.get(m.protocolBaseConditionCarModelId.name),
			transactionId: vm.get('transactionId'),
			changeTimestamp: cell.originalValue[m.changeTimestamp.name],
			defaultDealerRestMarginAmount: cell.value
		};
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(data, cell);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data
	 * @param {Object} cell
	 */
	processModifyResult: function (data, cell) {
		const grid = cell.grid;
		let focusElRowIdx = null,
			focusElColIdx = null;
		if (grid.containsFocus && cell) {//removes focus before record update to prevent showing old value in next editor
			focusElRowIdx = cell.rowIdx;
			focusElColIdx = cell.colIdx;
			cell.grid.editingPlugin.cancelEdit()
		}

		cell.record.set(data.currentProtocolBaseConditionCarModelItem);

		if (focusElRowIdx !== null && focusElColIdx !== null) {
			cell.grid.editingPlugin.startEditByPosition({
				row: focusElRowIdx,
				column: focusElColIdx
			})
		}
	},

	onBeforeCellEdit: function (plugin, cell) {
		if (this.getViewModel().get('subTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}

		const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata,
			bigDecimalM = PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata,
			editorField = cell.column.getEditor();

		/** @type {PSAFS.common.BigDecimalCellValueOTO} value */
		let value;

		if (cell.field === m.defaultDiscount.name) {
			value = cell.record.get(m.defaultDiscount.name);
			if (!BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				return false;
			}
			editorField.setMinValue(value.minValue);
			editorField.setMaxValue(value.maxValue);
		} else if (cell.field === m.defaultDealerRestMargin.name) {
			value = cell.record.get(m.defaultDealerRestMargin.name);
			if (!BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				return false;
			}
			editorField.setMinValue(value.minValue);
			editorField.setMaxValue(value.maxValue);
		} else if (cell.field === m.defaultDealerRestMarginAmount.name) {
			value = cell.record.get(m.defaultDealerRestMarginAmount.name);
			if (!BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				return false;
			}
			editorField.setMinValue(value.minValue);
			editorField.setMaxValue(value.maxValue);
		}
	},


	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onAddCarModel: function (component, e) {
		this.getCarModelSearchDialog().show();
	},

	privates: {
		/** @type {PSAFS.view.protocol.baseConditionCarModel.dialog.CarModelSearchDialog} */
		__carModelSearchDialog: null,

		getCarModelSearchDialog: function () {
			if (!this.__carModelSearchDialog) {
				this.__carModelSearchDialog = this.getView().add({
					xtype: 'psafsCarModelSearchDialog',
					url: 'protocolBaseCondition/readAvailableCarModelList.json',
					listeners: {
						select: 'addCarModel'
					}
				})
			}
			this.__carModelSearchDialog.setExtraParams({
				protocolBaseConditionId: this.getViewModel().get('protocolBaseConditionId'),
				transactionId: this.getViewModel().get('transactionId')
			});

			return this.__carModelSearchDialog


		},

		addCarModel: function (carModelId) {
			const me = this,
				vm = me.getViewModel(),
				v = me.getView(),
				params = {
					carModelId: carModelId,
					protocolBaseConditionId: vm.get('protocolBaseConditionId'),
					transactionId: vm.get('transactionId')
				};

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'protocolBaseCondition/addCarModel.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
				})
				.then(function (result) {
					if (result.success) {
						/** @type{PSAFS.protocol.condition.ProtocolBaseConditionCarModelModificationResultOTO} data */
						const data = result.data;


						if (data.currentProtocolBaseConditionCarModelItem.protocolBaseConditionCarModelId === null) {
							// generate an unique "protocolBaseConditionCarModelId" when BL sends null -> records in a store have to have unique IDs
							//data.currentProtocolBaseConditionCarModelItem.protocolBaseConditionCarModelId = new Date().getTime();
						}
						const records = me.getStore('gridStore').insert(0, data.currentProtocolBaseConditionCarModelItem);
						if (records) {
							vm.set('selectedRecord', records[0]);
						}
						v.refreshMode();
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onRemoveCarModelClick: function (button, event) {
		if (!event.record) {
			return;
		}

		this.getViewModel().set('selectedRecord', event.record);

		if (!BC.utils.BehaviorUtils.isEnabled(event.record.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata.protocolBaseConditionCarModelDefaultCarModelVersionModificationPermissionLevel.name))) {
			return;
		}

		const me = this,
			vm = me.getViewModel(),
			v = me.getView();


		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.protocol.request.prompt.DELETE_REQUEST,
			function (button) {
				if (button === 'yes') {

					v.setLoading(true);
					const m = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata;

					const params = {
						carModelId: event.record.getId(),
						protocolBaseConditionId: vm.get('protocolBaseConditionId'),
						transactionId: vm.get('transactionId'),
						changeTimestamp: event.record.get(m.changeTimestamp.name)
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'protocolBaseCondition/removeCarModel.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								me.getStore('gridStore').remove(event.record);
								vm.set('selectedRecord', null);
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});

	}
});