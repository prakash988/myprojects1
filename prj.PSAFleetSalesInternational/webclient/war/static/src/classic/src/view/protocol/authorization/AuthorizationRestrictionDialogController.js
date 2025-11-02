/**
 * Authorization Discount Dialog Controller
 *
 * @author bretislav.kindl
 * @since 22.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationRestrictionDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsAuthorizationRestrictionDialogController',

	requires: [
		'BC.component.DialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionConflictOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel'
	],

	uses: [
		'BC.utils.RecordUtils'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params = {};

		params.protocolAuthorizationRestrictionId = vm.get('dialogData').protocolAuthorizationRestrictionId;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'authorization/readProtocolAuthorizationRestrictionDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('dialogData', data);
						vm.set('gridConfig', {
							gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolAuthorizationCarModelGridViewType.constants.DEFAULT.name
						});
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel.metadata.protocolAuthorizationRestrictionHistoryListExportPermissionLevel.name, d.protocolAuthorizationRestrictionHistoryListExportPermissionLevel);

	},

	createProtocolAuthorizationRestrictionITO: function () {
		const me = this,
			vm = me.getViewModel(),
			/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionDetailOTO} dialogData */
			dialogData = vm.get('dialogData');
		/** @type {PSAFS.protocol.authorization.ChangedProtocolAuthorizationRestrictionITO}  protocolAuthorizationRestrictionITO*/
		let protocolAuthorizationRestrictionITO = {};
		protocolAuthorizationRestrictionITO.restrictionValue = dialogData.restrictionValue;
		protocolAuthorizationRestrictionITO.changeTimestamp = dialogData.changeTimestamp;
		protocolAuthorizationRestrictionITO.protocolAuthorizationRestrictionId = dialogData.protocolAuthorizationRestrictionId;
		return protocolAuthorizationRestrictionITO;
	},

	onClose: function () {
		const me = this,
			v = me.getView();
			v.destroy();
	},

	updateData(forceUpdate = false) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let protocolAuthorizationRestrictionFilterITO = this.createProtocolAuthorizationRestrictionITO();
		protocolAuthorizationRestrictionFilterITO.filter = vm.get('filterITO');
		protocolAuthorizationRestrictionFilterITO.forceUpdate = forceUpdate;
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'authorization/updateProtocolAuthorizationRestriction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(protocolAuthorizationRestrictionFilterITO),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionModificationResultOTO} data */
				const data = result.data;

				if (result.success && data) {
					me.processUpdateResult(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},


	/**
	 * @param{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionModificationResultOTO} result
	 * */
	processUpdateResult: function (result) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			vm.set('protocolAuthorizationData', result.protocolAuthorizationData);
			for (let fName in result.currentProtocolAuthorizationCarModelItem.restrictionValueMap) {
				if (result.currentProtocolAuthorizationCarModelItem.restrictionValueMap.hasOwnProperty(fName)) {
					result.currentProtocolAuthorizationCarModelItem[fName] = result.currentProtocolAuthorizationCarModelItem.restrictionValueMap[fName];
				}
			}
			if (vm.get('summaryRecordFlag')) {
				v.fireEvent('updateSummaryRecord', result.currentProtocolAuthorizationCarModelItem);
			} else {
				vm.get('selectedRecord').set(result.currentProtocolAuthorizationCarModelItem);
			}
			vm.set('dialogData.changeTimestamp', result.changeTimestamp);
			if (result.success) {
				me.onClose();
			} else {
				let dlg = v.add(me.conflictDialog(result.conflictList));
				dlg.show();
			}
		});

	},

	/**@param{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionConflictOTO[]} conflictList */
	conflictDialog: function (conflictList) {
		const me = this,
			m = PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionConflictOTOModel.metadata,
			vm = me.getViewModel(),
			protocolAuthorizationType = vm.get('protocolAuthorizationType');

		let items = [];

		conflictList.forEach((conflictItem) => {
			let item = {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				margin: '0 0 5 0',
				defaults: {
					labelWidth: 200,
					margin: '0 5 0 0'
				},
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.field.protocolAuthorizationLevel.LABEL,
						metadata: m.protocolAuthorizationLevel,
						value: conflictItem.protocolAuthorizationLevel
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name)
							? PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.field.maximalDiscount.LABEL
							: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.field.minimalMargin.LABEL,
						metadata: m.maximalDiscount,
						value: conflictItem.maximalRestrictionValue,
						renderer: function (value) {
							const discountValueType = BC.utils.RecordUtils.idOf(vm.get('dialogData.discountValueType')),
								currency = conflictItem.currencySymbol;
							if (currency && discountValueType === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationRestrictionType.constants.AMOUNT.name) {
								return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + currency);
							} else {
								return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
							}
						}
					}
				]
			};
			items.push(item);
		});
		items.push({
			xtype: 'box',
			html: (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name)
				? '<h4>' + PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.DISCOUNT_QUESTION + '</h4>'
				: '<h4>' + PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.MARGIN_QUESTION + '</h4>'
		});
		return {
			xtype: 'bcDialogWindow',
			width: 425,
			modal: true,
			title: (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name)
				? PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.DISCOUNT_TITLE
				: PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialogController.conflictDialog.MARGIN_TITLE,
			closable: false,
			items: [{
				xtype: 'bcFormPanel',
				items: items,
				buttons: [
					PSAFS.component.Button.createButtonSave(function () {
						this.up('bcDialogWindow').destroy();
						me.updateData(true);
					}),
					PSAFS.component.Button.createButtonClose(function () {
						this.up('bcDialogWindow').destroy();
					})
				]
			}]
		}
	},

	onSave: function () {
		const me = this;
		me.updateData();
	}
});