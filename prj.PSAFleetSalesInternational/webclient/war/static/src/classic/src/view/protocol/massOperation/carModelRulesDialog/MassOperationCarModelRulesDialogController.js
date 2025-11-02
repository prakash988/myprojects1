/**
 * MassOperation CarModel Rules Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 30/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMassOperationCarModelRulesDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param  {PSAFS.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTO} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			d = data.data;
		vm.set('protocolMassModificationCarModelData', d.data);
		vm.set('protocolMassModificationCarModelModificationPermissionLevel', d.protocolMassModificationCarModelModificationPermissionLevel);
	},

	onSave: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/commitProtocolMassModificationCarModelTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId'),
					transactionId: vm.get('transactionId'),
				})
			})
			.then((result) => {

				/**
				 * @type {PSAFS.protocol.massoperation.ProtocolMassModificationModificationResultOTO}
				 */
				const data = result.data;
				if (result.success === true) {

					v.fireEvent("datachanged");
					v.destroy()

					// vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					// vm.set('protocolMassModificationDetailData', data.detail);
					// vm.set('actionPermissions', data.actionPermissions);
				}

			}).always(v.setLoading.bind(v, false))
			.done();

	},

	doCarModelRulesCellEdit: function (url, params, record) {
		const v = this.getView(),
			vm = this.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then((result) => {
				if (result.success === true && result.data.currentItem) {
					/** @type {PSAFS.protocol.massoperation.ProtocolMassModificationCarModelItemOTO} currentItem */
					const currentItem = result.data.currentItem;
					const store = vm.getStore('gridStore'),
						record = store.getById(currentItem.protocolMassModificationCarModelId);
					if (record) {
						record.set(currentItem);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} cell
	 */
	onCarModelRulesCellEdit: function (editor, cell) {
		const vm = this.getViewModel(),
			metadata = PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel.metadata;

		let url,
			params = {
				protocolMassOperationId: vm.get('protocolMassOperationId'),
				protocolMassModificationCarModelId: cell.record.getData().protocolMassModificationCarModelId,
				transactionId: vm.get('transactionId')
			}

		switch (cell.field) {
			case metadata.discountBasisType.name:
				url = 'massOperation/modifyProtocolMassModificationCarModelDiscountBasisType.json';
				params.protocolMassModificationCarModelDiscountBasisType = cell.value;
				break;
			case metadata.discount.name:
				url = 'massOperation/modifyProtocolMassModificationCarModelDiscount.json';
				params.discount = cell.value;
				break;
			case metadata.carModelUpdateRule.name:
				url = 'massOperation/modifyProtocolMassModificationCarModelUpdateRule.json';
				params.protocolMassModificationCarModelUpdateRule = cell.value;
				break;
		}
		this.doCarModelRulesCellEdit(url, params, cell.record)
	},

	onCarModelRulesCellBeforeEdit: function (plugin, context) {
		const metadata = PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel.metadata,
			editor = context.column.getEditor();
		if (context.grid.getMode() === BC.utils.BehaviorUtils.modes.view || !BC.utils.BehaviorUtils.isEnabled(context.value.modificationPermissionLevel)) {
			return false;
		}
		switch (context.field) {
			case metadata.discountBasisType.name:
				editor.getStore().loadRawData(context.originalValue.availableValueList);
				context.value = context.originalValue.value;
				break;
			case metadata.discount.name:
				editor.setMinValue(context.record.get(context.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.minValue.name]);
				editor.setMaxValue(context.record.get(context.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.maxValue.name]);
				editor.setAllowBlank(!context.value.mandatory);
				context.value = context.originalValue.value;
				break;
			case metadata.carModelUpdateRule.name:
				editor.getStore().loadRawData(context.originalValue.availableValueList);
				context.value = context.originalValue.value;
				break;
		}
	},

	carModelRulesRenderer: function (value, metaData, record) {
		metaData.tdCls = metaData.tdCls.replace(' bc-editable-cell', '');
		if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
			metaData.tdCls += ' bc-editable-cell';
		}

		if (Ext.isEmpty(value.value)) {
			return '';
		}
		return value.value.text;
	},

	carModelRulesDiscountRenderer: function (value, metaData, record) {
		if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
			metaData.tdCls += ' bc-editable-cell';
		}
		let formattedValue;
		if (Ext.isEmpty(value.value)) {
			formattedValue = '-';
		} else if (value.value === 0) {
			formattedValue = value.value;
		} else if (value.value > 0) {
			formattedValue = BC.utils.NumberUtils.numberFormat(Math.abs(value.value), '+ ' + BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		} else {
			formattedValue = BC.utils.NumberUtils.numberFormat(Math.abs(value.value), '- ' + BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return '<span style="padding-right: 20px;">' + formattedValue + '</span>';
	},


	getTransactionId: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		if (Ext.isEmpty(vm.get('transactionId'))) {
			v.setLoading(true);
			BC.utils.RequestUtils
				.ajax({
					url: 'massOperation/startProtocolMassModificationCarModelTransaction.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams({
						protocolMassOperationId: vm.get('protocolMassOperationId')
					})
				})
				.then((result) => {
					const data = result.data;
					if (result.success === true && data) {
						vm.set('transactionId', BC.utils.RecordUtils.idOf(data));
					}

				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		this.getTransactionId();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onClose: function (component, e) {
		this.getView().destroy();
	},

	rollbackProtocolMassModificationCarModelEdit: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/rollbackProtocolMassModificationCarModelTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId'),
					transactionId: vm.get('transactionId')
				})
			})
			.then((result) => {
				/**
				 * @type {PSAFS.protocol.massoperation.ProtocolMassModificationCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('transactionId', null);
					vm.notify();
					vm.getStore('gridStore').reload();
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.rollbackProtocolMassModificationCarModelEdit();
				}
			}
		);
	},
});