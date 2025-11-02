/**
 * Protocol Mark for Export Dialog
 *
 * @author petr.darbujan
 * @since 16.07.2021
 */
Ext.define('PSAFS.view.admin.protocol.ProtocolMarkExportDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolMarkExportDialog',

	requires: [
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'BC.utils.TaskUtils',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.RecordUtils'
	],

	title: PSAFS.i18n.text.admin.protocol.ProtocolMarkExportDialog.TITLE,
	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: function () {
					const me = this,
						documentId = BC.utils.RecordUtils.idOf(this.up('bcFormDialogWindow').down('bcFileUploadField').getValue());
					BC.utils.TaskUtils.runAsyncTaskProcess({
						statusInterval: 2000,
						processTitle: PSAFS.i18n.text.admin.protocol.ProtocolMarkExportDialog.PROCESSTITLE,
						refreshType: 'progress',
						requestConfig: {
							url: 'admin/bulkScheduleExternalSystemProtocol.json',
							params: {
								documentId: documentId
							}
						},
						finishCallbackFn: function (result, success) {
							if (success) {
								me.up('bcFormDialogWindow').destroy();
							}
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
				allowBlank: false,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
				},
				metadata: { dataType: 'BCiKeyValueOTO', name: 'document' },
			}

		]
	}
});