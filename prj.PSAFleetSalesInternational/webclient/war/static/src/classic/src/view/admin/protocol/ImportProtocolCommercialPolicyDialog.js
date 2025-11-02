/**
 * Import Protocol Commercial Policy Dialog
 *
 * @author petr.darbujan
 * @since 16.07.2021
 */
Ext.define('PSAFS.view.admin.protocol.ImportProtocolCommercialPolicyDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsImportProtocolCommercialPolicyDialog',


	requires: [
		'BC.component.form.FileUploadField',
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.ResourceUtils',
		'BC.utils.TaskUtils',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.RecordUtils'
	],

	title: PSAFS.i18n.text.admin.protocol.ImportProtocolCommercialPolicyDialog.TITLE,
	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonUp({
				text: PSAFS.i18n.text.admin.protocol.ImportProtocolCommercialPolicyDialog.button.IMPORT,
				handler: function () {
					const vm = this.lookupViewModel(),
						mandantId = this.up('bcFormDialogWindow').down('combobox').getValue(),
						documentId = BC.utils.RecordUtils.idOf(this.up('bcFormDialogWindow').down('bcFileUploadField').getValue());

					Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE, PSAFS.i18n.text.admin.msg.IMPORTCONFIRMTEXT, function (btn) {
						if (btn === 'yes') {
							BC.utils.TaskUtils.runAsyncTaskProcess({
								statusInterval: 2000,
								/* HPTASK simon.kohout 20.07.2021 0:28 localization */
								processTitle: 'Import',
								refreshType: 'progress',
								requestConfig: {
									url: 'admin/readImportProtocolCommercialPolicyDataAsyncProcess.json',
									params: {
										mandantId: mandantId,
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
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.BRAND,
				name: 'mandant',
				allowBlank: false,
				editable: true,
				forceSelection: true,
				store: {
					type: 'bcKeyValueStore',
					url: 'admin/readAvailableMandantListForProtocolCommercialPolicy.json',
					model: 'BC.model.KeyValueModel',
					tContext: '{tContext}'
				}
			},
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
