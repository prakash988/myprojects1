/**
 * Import CustomerSubsidiary Dialog
 *
 * @author petr.darbujan
 * @since 03.09.2021
 */

Ext.define('PSAFS.view.admin.customer.ImportCustomerSubsidiariesDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsImportCustomerSubsidiariesDialog',


	requires: [
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.TaskUtils'
	],

	title: PSAFS.i18n.text.view.admin.customer.ImportCustomerSubsidiaryDialog.TITLE,
	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonUp({
				text: PSAFS.i18n.text.view.admin.customer.ImportCustomerSubsidiaryDialog.button.IMPORT,
				handler: function () {
					const vm = this.lookupViewModel(),
						documentId = BC.utils.RecordUtils.idOf(this.up('bcFormDialogWindow').down('bcFileUploadField').getValue());

					Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE, PSAFS.i18n.text.admin.msg.IMPORTCONFIRMTEXT, function (btn) {
						if (btn === 'yes') {
							BC.utils.TaskUtils.runAsyncTaskProcess({
								statusInterval: 2000,
								processTitle: PSAFS.i18n.text.view.admin.customer.ImportCustomerSubsidiaryDialog.processTitle.IMPORT,
								refreshType: 'progress',
								requestConfig: {
									url: 'customer/readImportCustomerSubsidiaryGlobalDataAsyncProcess.json',
									params: {
										documentId: documentId
									}
								},
								finishCallbackFn: function (result, success) {
									if (success) {

									}
								}
							});
						}
					});
				},
				formBind: true
			}),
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
		items: [
			{
				xtype: 'bcFileUploadField',
				fieldLabel: BC.i18n.text.common.field.document.LABEL,
				margin: '4 0',
				height: 24,
				downloadAllowed: true,
				instantUpload: true,
				emptyText: true,
				required: false,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
				},
				metadata: { dataType: 'BCiKeyValueOTO', name: 'document' },
			}

		]
	}
});
