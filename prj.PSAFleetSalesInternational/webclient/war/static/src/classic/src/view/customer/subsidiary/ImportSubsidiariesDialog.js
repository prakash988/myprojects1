/**
 * Import Subsidiaries Dialog
 *
 * @author bretislav.kindl
 * @since 09.02.2022
 */

Ext.define('PSAFS.view.customer.subsidiary.ImportSubsidiariesDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsImportSubsidiariesDialog',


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

	title: PSAFS.i18n.text.customer.subsidiary.ImportSubsidiariesDialog.TITLE,
	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonUp({
				text: PSAFS.i18n.text.customer.subsidiary.ImportSubsidiariesDialog.BUTTON,
				bind:{
					disabled: '{!importDocumentId}'
				},
				handler: function () {
					const me = this,
						documentId = BC.utils.RecordUtils.idOf(this.up('bcFormDialogWindow').down('bcFileUploadField').getValue()),
						customerId = this.up('psafsImportSubsidiariesDialog').lookupViewModel().get('customerId');

					if (!documentId){
						return;
					}

					Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE, PSAFS.i18n.text.admin.msg.IMPORTCONFIRMTEXT, function (btn) {
						if (btn === 'yes') {
							let params = {};
							params.documentId = documentId;
							params.customerId = customerId;
							BC.utils.TaskUtils.runAsyncTaskProcess({
								statusInterval: 2000,
								processTitle: PSAFS.i18n.text.customer.subsidiary.ImportSubsidiariesDialog.processTitle.IMPORT,
								refreshType: 'progress',
								requestConfig: {
									url: 'customerSubsidiary/readImportCustomerSubsidiaryData.json',
									params: BC.utils.RequestUtils.encodeRequestParams(params)
								},
								finishCallbackFn: function (result, success) {
									if (success && result && result.hasOwnProperty('data')) {
										me.up('psafsCustomerSubsidiaryBrowseSubTab').lookupController().subsidiaryImportLogDialogOpen(result.data);//TODO try to implement with events
										me.up('bcFormDialogWindow').destroy();
									}
								}
							});
						}
					});
				}
				//formBind: true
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
				//required: false,
				allowBlank: false,
				acceptedFileTypes: ['csv', 'xlsx', 'xlsb', 'xls', 'xlsm'],
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
				},
				metadata: { dataType: 'BCiKeyValueOTO', name: 'document' },
				bind:{
					value: '{importDocumentId}'
				}
			}
		]
	}
});