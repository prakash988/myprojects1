/**
 * Car Model Version Dialog Controller
 *
 * @author bretislav.kindl
 * @since 14.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCarModelVersionDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.grid.CellContext',
		'Ext.util.Filter',
		'Ext.util.Format',
		'PSAFS.IconClassMap',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.BooleanCellValueOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentModificationResultOTOModel'
	],

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel.metadata.carModelVersionListExportPermissionLevel.name,
			d.carModelVersionListExportPermissionLevel
		);
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('jsonControllerName') + '/getProtocolCarModelVersionAssignmentDetail.json';

		let params = vm.get('dialogContext');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelVersionAssignmentDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('carModelVersionDetailData', data);
					vm.set('dialogContext.carModelVersionAssignmentTransactionId', data.carModelVersionAssignmentTransactionId);
					vm.set('dialogStoreContext', vm.get('dialogContext'));
					vm.notify();
					vm.set('gridConfig', { gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolCarModelVersionAssignmentGridViewType.constants.DEFAULT.name });
					if (data.carModelVersionAssignmentModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		this.commitChanges()
	},

	commitChanges: function (forceUpdate = false) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params = vm.get('dialogContext');
		params.forceUpdate = forceUpdate;
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/commitProtocolCarModelVersionAssignmentTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.request.ProtocolRequestCarModelVersionAssignmentCommitResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					if (data.success) {
						v.fireEvent('dialogdatachanged', data.modificationResult);
						me.onClose();
					} else {
						if (data.forceUpdatePossible) {
							if (data.message) {
								Ext.MessageBox.show({
									msg: data.message.text,
									buttons: Ext.MessageBox.OKCANCEL,
									icon: Ext.MessageBox.WARNING,
									fn: function (btn) {
										if (btn === 'ok') {
											me.commitChanges(true);
										}
									}
								});
							}
						} else {
							if (data.message) {
								BC.utils.MessageUtils.showMsgBox(data.message);
							}
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancel: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params = vm.get('dialogContext');

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/rollbackProtocolCarModelVersionAssignmentTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					me.onClose();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClose: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	onSummaryDataRender: function (value) {
		const me = this,
			vm = me.getViewModel();
		if (!Ext.isEmpty(value) && value.hasOwnProperty('selectedCarModelVersionCount')) {
			if (value.selectedCarModelVersionCount > 0) {
				return BC.utils.LinkUtils.generateLink(value.selectedCarModelVersionCount, function () {
					var selectedFilter = new Ext.util.Filter({ property: 'isSelected', value: true, operator: '=' });
					vm.getStore('gridStore').clearFilter(true);
					vm.getStore('gridStore').setFilters(selectedFilter);
				});
			} else {
				return value.selectedCarModelVersionCount;
			}
		}
		return '';
	},

	onBeforeCellEdit: function (plugin, cell) {
		const m = PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel.metadata;
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (cell.column.dataIndex === m.carCount.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				cell.column.getEditor().setMaxValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.maxValue.name]);
				cell.column.getEditor().setMinValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.minValue.name]);
				return true;
			}
		} else if (cell.column.dataIndex === m.isSelected.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return true;
			}
		}
		return false;
	},

	onCellEdit: function (editor, cell) {
		if (cell.field === PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel.metadata.carCount.name) {
			this.modifyCarCount(cell);
		} else if (cell.field === PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel.metadata.isSelected.name) {
			this.modifyIsSelected(cell);
		}
	},

	modifyCarCount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dialogContext = vm.get('dialogContext');
		let customParams = {
			carCount: cell.value,
			carModelVersionId: cell.record.get('carModelVersionId'),
			changeTimestamp: cell.originalValue[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.changeTimestamp.name]
		};
		let params = {}; //{ ...dialogContext, ...customParams };  //PDA "spreads" - merge: is ECMASCRIPT2018 feature and Sencha CMD doesn't support it transpilation to ES5
		Ext.apply(params, dialogContext,  customParams);
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyProtocolCarModelVersionCarCount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelVersionAssignmentModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(cell, data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyIsSelected: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!vm.get('editingFlag')) {
			return;
		}

		let dialogContext = vm.get('dialogContext');
		let customParams = {
			isSelected: !cell.value,
			carModelVersionId: cell.record.get('carModelVersionId'),
			changeTimestamp: cell.originalValue[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.changeTimestamp.name]
		};
		let params = {}; //{ ...dialogContext, ...customParams };  //PDA "spreads" - merge: is ECMASCRIPT2018 feature and Sencha CMD doesn't support it transpilation to ES5
		Ext.apply(params, dialogContext,  customParams);
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyProtocolCarModelVersionSelection.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelVersionAssignmentModificationResultOTO} data
				 */
				var data = result.data;
				vm.set('editingFlag', false);
				if (result.success && data) {
					me.processModifyResult(cell, data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param cell
	 * @param{PSAFS.protocol.carmodel.CarModelVersionAssignmentModificationResultOTO} data
	 */
	processModifyResult: function (cell, data) {
		const me = this,
			vm = me.getViewModel();
		if (data[PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentModificationResultOTOModel.metadata.success.name]) {
			vm.getStore('gridStore').summaryRecord.set(data.summaryItem);
			vm.set('carModelVersionDetailData.summaryData', data.summaryData);
			cell.record.set(data[PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentModificationResultOTOModel.metadata.currentCarModelVersionAssignmentItem.name]);
		} else {
			BC.utils.MessageUtils.showMsgBox(data[PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentModificationResultOTOModel.metadata.message.name]);
		}
	},

	onCarCountRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER);
		}
		return '';
	},

	onIsSelectedRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			if (value.value) {
				return '<div data-qtip="' + PSAFS.IconClassMap.Boolean.items.true.tooltip + '" class="' + PSAFS.IconClassMap.Boolean.items.true.iconClass + '"></div>';
			}
			return '<div data-qtip="' + PSAFS.IconClassMap.Boolean.items.false.tooltip + '" class="' + PSAFS.IconClassMap.Boolean.items.false.iconClass + '"></div>';
		}
		return '';
	},

	carModelRender: function (value, metadata, record) {
		return value + ' - ' + '<strong>' + this.getViewModel().get('carModelVersionDetailData.carModelName') + '</strong>';
	},

	carModelAttributeStateRenderer: function (value, metaData) {
		switch (value.id) {
			case PSAFS.EnumMetadata.car.CarModelAttributeState.constants.NEVER_OPENED.name:
			case PSAFS.EnumMetadata.car.CarModelAttributeState.constants.DEPRECATED.name:
				metaData.tdAttr = 'bgcolor="yellow"';
				break;
			case PSAFS.EnumMetadata.car.CarModelAttributeState.constants.CLOSED.name:
				metaData.tdAttr = 'bgcolor="red"';
				break;
			case PSAFS.EnumMetadata.car.CarModelAttributeState.constants.OPEN.name:
				metaData.tdAttr = 'bgcolor="green"';
				break
		}
		return value.text;
	}
});