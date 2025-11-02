/**
 * Protocol Accounting Definition Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 24.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolAccountingDefinitionDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.accounting.ChangedProtocolAccountingDefinitionITOModel',
		'PSAFS.modelGen.protocol.accounting.NewProtocolAccountingDefinitionITOModel'
	],

	uses: [
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel'
	],

	onRefresh: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'protocolAccountingDefinition/readProtocolAccountingDefinitionDetailForNew.json'
				: 'protocolAccountingDefinition/readProtocolAccountingDefinitionDetail.json';

		let params = {};

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			params.sourceProtocolAccountingDefinitionId = vm.get('sourceProtocolAccountingDefinitionId');
			params.subSubChannelId = vm.get('subSubChannelId');
			params.promoCodeId = vm.get('promoCodeId');
		} else {
			params.protocolAccountingDefinitionId = vm.get('protocolAccountingDefinitionId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.accounting.ProtocolAccountingDefinitionDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {

					if (data.eotpCodeRegularExpression) {
						const eotpCodeField = v.down('bcTextField[name=' + PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionDetailOTOModel.metadata.eotpCode.name + ']');

						eotpCodeField.regex = new RegExp(data.eotpCodeRegularExpression);
						eotpCodeField.regexText = data.eotpCodeInvalidMessage;
					}

					vm.set('dialogData', data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'protocolAccountingDefinition/createProtocolAccountingDefinition.json'
				: 'protocolAccountingDefinition/modifyProtocolAccountingDefinition.json';

		let params = (dialogMode === BC.utils.BehaviorUtils.modes.create)
			? BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.protocol.accounting.NewProtocolAccountingDefinitionITOModel.metadata)
			: BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.protocol.accounting.ChangedProtocolAccountingDefinitionITOModel.metadata);

		if (vm.get('sourceProtocolAccountingDefinitionId')) {
			params.sourceProtocolAccountingDefinitionId = vm.get('sourceProtocolAccountingDefinitionId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (result.data) {
						vm.set('protocolAccountingDefinitionId', result.data.id);
					}
					v.fireEvent('refresh');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},


	onCancel: function () {
		const me = this,
			v = this.getView();
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.deleteItem.TITLE,
			BC.i18n.text.common.msg.deleteItem.TEXT,
			function (button) {
				if (button === 'yes') {
					v.setLoading();

					let params = {
						protocolAccountingDefinitionId: vm.get('dialogData.protocolAccountingDefinitionId'),
						changeTimeStamp: vm.get('dialogData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'protocolAccountingDefinition/deleteProtocolAccountingDefinition.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('refresh');
								me.onCloseDialog();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onTerminate: function (component, e) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(
			PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.TERMINATE_TITLE,
			PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.TERMINATE_MESSAGE
			, function (button) {
				if (button === 'yes') {
					v.setLoading();

					let params = {
						protocolAccountingDefinitionId: vm.get('dialogData.protocolAccountingDefinitionId'),
						changeTimeStamp: vm.get('dialogData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'protocolAccountingDefinition/terminateProtocolAccountingDefinition.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('refresh');
								me.onRefresh();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	protocolAccountingValidityKeyValueRenderer: function (value, field) {
		if (Ext.isEmpty(value) || Ext.isEmpty(value.keyValue)) {
			return '';
		}
		if (!Ext.isEmpty(value.dataValidUntil) && Ext.Date.parse(value.keyValue.validUntil, BC.utils.DateUtils.formats.SERVER).setHours(0, 0, 0, 0) < Ext.Date.parse(value.dataValidUntil, BC.utils.DateUtils.formats.SERVER).setHours(0, 0, 0, 0)) {
			return value.keyValue.text + ' (' + PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.protocolAccountingValidityKeyValue.VALIDTILL + ': <span style=\'color: red\'>' + BC.utils.DateUtils.formatDate(value.keyValue.validUntil, BC.utils.DateUtils.formats.DATE_ONLY) + '</span>)';
		}
		return value.keyValue.text + ' (' + PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.protocolAccountingValidityKeyValue.VALIDTILL + ': ' + BC.utils.DateUtils.formatDate(value.keyValue.validUntil, BC.utils.DateUtils.formats.DATE_ONLY) + ')';
	}
});