/**
 * Car Model Option Assignment Dialog Controller
 *
 * @author bretislav.kindl
 * @since 01.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCarModelOptionAssignmentDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Filter',
		'Ext.util.Format',
		'PSAFS.IconClassMap',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.BooleanCellValueOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentModificationResultOTOModel'
	],

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.protocol.carmodel.CarModelOptionAssignmentBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentBrowseViewOTOModel.metadata.carModelOptionListExportPermissionLevel.name,
			d.carModelOptionListExportPermissionLevel
		);
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('jsonControllerName') + '/getProtocolCarModelOptionAssignmentDetail.json';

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
				 * @type{PSAFS.protocol.carmodel.CarModelOptionAssignmentDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('carModelOptionAssignmentDetailData', data);
					vm.set('dialogContext.carModelOptionAssignmentTransactionId', data.carModelOptionAssignmentTransactionId);
					vm.set('dialogStoreContext', vm.get('dialogContext'));
					vm.notify();
					vm.set('gridConfig', { gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolCarModelOptionAssignmentGridViewType.constants.DEFAULT.name });
					if (data.carModelOptionAssignmentModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params = vm.get('dialogContext');
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/commitProtocolCarModelOptionAssignmentTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					v.fireEvent('dialogdatachanged', data);
					// message should be handled by the dialogdatachanged event
					// if (data.message) {
					// 	BC.utils.MessageUtils.showMsgBox(data.message);
					// }
					me.onClose();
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
				url: vm.get('jsonControllerName') + '/rollbackProtocolCarModelOptionAssignmentTransaction.json',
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
		if (!Ext.isEmpty(value) && value.hasOwnProperty('carModelOptionWithDiscountCount')) {
			if (value.carModelOptionWithDiscountCount > 0) {
				return BC.utils.LinkUtils.generateLink(
					value.carModelOptionWithDiscountCount, function () {
						const selectedFilter = new Ext.util.Filter({ property: 'selected', value: true, operator: '=' });
						vm.getStore('gridStore').clearFilter(true);
						vm.getStore('gridStore').setFilters(selectedFilter);
					});
			} else {
				return value.carModelOptionWithDiscountCount;
			}
		}
		return '';
	},

	carModelRender: function (value, metadata, record) {
		return value + ' - ' + '<strong>' + this.getViewModel().get('carModelOptionAssignmentDetailData.carModelName') + '</strong>';
	},

	discountTypeRender: function (value) {
		const me = this,
			vm = me.getViewModel();
		let discountValue = '';
		if (!Ext.isEmpty(vm.get('carModelOptionAssignmentDetailData.discountAmount'))) {
			discountValue = Ext.util.Format.number(vm.get('carModelOptionAssignmentDetailData.discountAmount'), BC.utils.NumberUtils.formats.DECIMAL) + vm.get('carModelOptionAssignmentDetailData.currencySymbol');
		} else if (!Ext.isEmpty(vm.get('carModelOptionAssignmentDetailData.discount'))) {
			discountValue = Ext.util.Format.number(vm.get('carModelOptionAssignmentDetailData.discount'), BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return Ext.isObject(value)
			? value.text + ' - ' + '<strong>' + discountValue + '</strong>'
			: '<strong>' + discountValue + '</strong>'
	},

	discountRenderer: function (value, metaData) {
		if (!Ext.isEmpty(value) && value[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return '';
	},

	discountAmountRenderer: function (value, metaData) {
		const me = this,
			vm = me.getViewModel();
		if (!Ext.isEmpty(value) && value[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value') && value.value !== 0) {
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + vm.get('carModelOptionAssignmentDetailData.currencySymbol'));
		}
		return '';
	},

	priceRenderer: function (value) {
		if (!Ext.isEmpty(value)) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + this.getViewModel().get('carModelOptionAssignmentDetailData.currencySymbol'));
		}
		return '';
	},

	onBeforeCellEdit: function (plugin, cell) {
		const m = PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata;
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (cell.column.dataIndex === m.discount.name || cell.column.dataIndex === m.discountAmount.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				cell.column.getEditor().setMaxValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.maxValue.name]);
				cell.column.getEditor().setMinValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.minValue.name]);
				return true;
			}
		} else if (cell.column.dataIndex === m.isSelected.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BooleanCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return true;
			}
		}
		return false;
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

	onCellEdit: function (editor, cell) {
		if (cell.field === PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.discountAmount.name) {
			this.modifyDiscountAmount(cell);
		} else if (cell.field === PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.discount.name) {
			this.modifyDiscount(cell);
		} else if (cell.field === PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.isSelected.name) {
			this.modifyIsSelected(cell);
		}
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
			carModelOptionId: vm.get('selectedRecord').get('carModelOptionId'),
			changeTimestamp: cell.originalValue[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.changeTimestamp.name]
		};
		let params = { ...dialogContext, ...customParams };
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyProtocolCarModelOptionSelection.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelOptionAssignmentModificationResultOTO} data
				 */
				var data = result.data;
				vm.set('editingFlag', false);
				if (result.success && data) {
					me.processModifyResult(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyDiscount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dialogContext = vm.get('dialogContext');
		let customParams = {
			discount: cell.value,
			carModelOptionId: vm.get('selectedRecord').get('carModelOptionId'),
			changeTimestamp: cell.originalValue[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.changeTimestamp.name]
		};
		let params = {}; //{ ...dialogContext, ...customParams };  //PDA "spreads" - merge: is ECMASCRIPT2018 feature and Sencha CMD doesn't support it transpilation to ES5
		Ext.apply(params, dialogContext,  customParams);

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyProtocolCarModelOptionDiscount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelOptionAssignmentModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyDiscountAmount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dialogContext = vm.get('dialogContext');
		let customParams = {
			discountAmount: cell.value,
			carModelOptionId: vm.get('selectedRecord').get('carModelOptionId'),
			changeTimestamp: cell.originalValue[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata.changeTimestamp.name]
		};
		let params = {}; //{ ...dialogContext, ...customParams };  //PDA "spreads" - merge: is ECMASCRIPT2018 feature and Sencha CMD doesn't support it transpilation to ES5
		Ext.apply(params, dialogContext,  customParams);
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonControllerName') + '/modifyProtocolCarModelOptionDiscountAmount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.carmodel.CarModelOptionAssignmentModificationResultOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					me.processModifyResult(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param{PSAFS.protocol.carmodel.CarModelOptionAssignmentModificationResultOTO} data
	 */
	processModifyResult: function (data) {
		const me = this,
			vm = me.getViewModel();
		if (data[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentModificationResultOTOModel.metadata.success.name]) {
			vm.set('carModelOptionAssignmentDetailData.summaryData', data.summaryData);
			vm.get('selectedRecord').set(data[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentModificationResultOTOModel.metadata.currentCarModelOptionAssignmentItem.name]);
		} else {
			BC.utils.MessageUtils.showMsgBox(data[PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentModificationResultOTOModel.metadata.message.name]);
		}
	}
});