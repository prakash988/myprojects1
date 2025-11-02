/**
 * Export C1s Init Data Dialog
 *
 * @author bretislav.kindl
 * @since 12.10.2022
 */
Ext.define('PSAFS.view.admin.exportC1sInitData.ExportC1stInitDataDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsExportC1stInitDataDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.LocalizedEnumCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.admin.exportC1sInitData.ExportC1stInitDataDialogController',
		'PSAFS.view.admin.exportC1sInitData.ExportC1stInitDataDialogModel'
	],


	viewModel: {
		type: 'psafsExportC1stInitDataDialogModel'
	},

	controller: 'psafsExportC1stInitDataDialogController',

	width: 500,
	modal: true,
	validateOnShow: true,
	title: PSAFS.i18n.text.view.admin.exportC1sInitData.ExportC1sInitDataDialog.TITLE,


	form: {
		bindToRecord: 'dialogData',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonPdf({
				handler: 'onGenerate',
				formBind: true,
				text: PSAFS.i18n.text.view.admin.exportC1sInitData.ExportC1sInitDataDialog.btn.GENERATE
			}),
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 250,
		},
		items: [
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.exportC1sInitData.ExportC1sInitDataDialog.CUSTOMERCARETYPE,
				name: 'customerCareType',
				enumName: 'BCnCustomerCareType',
				allowBlank: true,
				addEmptyValue: true,
				forceSelection: true,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.exportC1sInitData.ExportC1sInitDataDialog.ISONLYACTIVEORAPPROVEDPROTOCOLS,
				name: 'isOnlyActiveOrApprovedProtocols',
			}
		]
	}
});