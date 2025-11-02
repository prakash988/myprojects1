/**
 * Prize Modification Dialog
 *
 * @author vladislav.kostka
 * @since 24. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.PrizeModificationDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscPrizeModificationDialog',

	requires: [
		'BC.Button',
		'BC.field.Checkbox',
		'BC.field.Datefield',
		'BC.field.DisplayField',
		'BC.field.FileUploadField',
		'BC.field.KeyValueCombo',
		'BC.field.NumberField',
		'BC.field.TextArea',
		'BC.form.FormPanel',
		'BC.form.FormPanel',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'Ext.layout.VBox',
		'Ext.util.Format',
		'SDSC.i18n',
		'SDSC.modelGen.prize.PrizeITOModel',
		'SDSC.modelGen.prize.PrizeModificationDataOTOModel'
	],

	controller: 'sdscPrizeModificationDialogController',
	viewModel: 'sdscPrizeModificationDialogViewModel',

	listeners: {
		show: function () {
			this.lookupController().onShow(this.prizeId);
		}
	},

	layout: 'vbox',

	minWidth: 600,
	width: '40%',
	height: 684,

	title: SDSC.i18n.text.GEWINN__BEARBEITEN,

	items: [{

		xtype: 'bcFormPanel',
		flex: { grow: 1 },
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		buttons: [
			BC.Button.createButtonSave({
				formBind: true,
				ui: 'action round',
				margin: '0 10 0 0',
				handler: 'onSave'
			}),
			BC.Button.createButtonCancel({
				ui: 'action round grey',
				handler: function (button) {
					button.up('bcDialogWindow').destroy();
				}
			})
		],

		items: [
			{
				xtype: 'bcDisplayField',
				margin: '5 0',
				labelAlign: 'top',
				label: SDSC.i18n.text.GEWINNZUWEISUNG,
				cls: 'dialog-field-strong-text',
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.prizeName
			},
			{
				xtype: 'bcNumberField',
				reference: 'refPrizeCount',
				margin: '5 0',
				labelAlign: 'left',
				labelWidth: 200,
				label: SDSC.i18n.text.ANZAHL,
				renderer: function (val) {
					val = Ext.util.Format.number(val, BC.utils.ComponentConstants.numberFormat.decimalEuro);
					return val;
				},
				minValue: 1,
				bind: {
					permissionLevel: '{prizeData.prizeCountModificationPermissionLevel}',
					value: '{prizeData.prizeCount}',
					maxValue: '{prizeData.prizeCount}'
				},
				listeners: {
					change: 'onPrizeChange'
				},
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.prizeCount
			},
			{
				xtype: 'bcDateField',
				margin: '5 0',
				label: SDSC.i18n.text.GEWONNEN_AM,
				labelAlign: 'left',
				labelWidth: 200,
				bind: {
					value: '{dateWonAt}'
				},
				dateFormat: 'd.m.Y',
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.wonAt
			},
			{
				xtype: 'bcKeyValueCombo',
				reference: 'refSalesman',
				margin: '5 0',
				labelAlign: 'left',
				labelWidth: 200,
				label: SDSC.i18n.text.GEWONNEN_VON,
				//queryParam: 'searchPattern',
				forceSelection: true,
				minChars: 2,
				bind: {
					store: '{salesmanStore}',
					selection: '{salesmanSelection}',
					permissionLevel: '{prizeData.prizeSalesmanModificationPermissionLevel}'
				},
				listeners: {
					change: 'onSalesmanSelection'
				},
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.salesman
			},
			{
				xtype: 'bcDisplayField',
				margin: '5 0',
				labelAlign: 'left',
				labelWidth: 200,
				label: SDSC.i18n.text.DATUM_GEWINNZUWEISUNG,
				renderer: function (val) {
					val = BC.utils.DateUtils.formatDate(val, BC.utils.ComponentConstants.dateFormat.dateOnly);
					return val;
				},
				bind: {
					value: '{prizeData.prizeAvailableAt}'
				},
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.prizeAvailableAt
			},
			{
				xtype: 'bcCheckBox',
				reference: 'refRefused',
				margin: '5 0',
				labelAlign: 'left',
				labelWidth: 200,
				label: SDSC.i18n.text.ABGELEHNT,
				bind: {
					permissionLevel: '{prizeData.isPrizeRefusedModificationPermissionLevel}'
				},
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.prizeRefused,
				listeners: {
					change: 'onRefusedChange'
				}
			},
			{
				xtype: 'bcCheckBox',
				margin: '5 0',
				labelAlign: 'left',
				labelWidth: 200,
				label: SDSC.i18n.text.PREIS_AKTIV,
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.active
			},
			{
				xtype: 'bcFileUploadField',
				label: SDSC.i18n.text.DOKUMENT_ANHANGEN,
				metadata: SDSC.modelGen.prize.PrizeITOModel.metadata.documentId,
				value: null
			},
			{
				xtype: 'bcTextArea',
				margin: '5 0',
				labelAlign: 'top',
				labelWidth: 200,
				cls: 'text-area-rounded-border',
				label: SDSC.i18n.text.BEGRUNDUNG_DER_BEARBEITUNG,
				metadata: SDSC.modelGen.prize.PrizeModificationDataOTOModel.metadata.description
			}
		]
	}]
});
