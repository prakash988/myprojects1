/**
 * Export Protocol Commercial Policy Dialog
 *
 * @author petr.darbujan
 * @since 16.07.2021
 */
Ext.define('PSAFS.view.admin.protocol.ExportProtocolCommercialPolicyDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsExportProtocolCommercialPolicyDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.ResourceUtils',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.admin.protocol.ExportProtocolCommercialPolicyDialog.TITLE,
	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonGenerate({
				handler: function () {
					const vm = this.lookupViewModel(),
						mandantId = this.up('bcFormDialogWindow').down('combobox').getValue();
					Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE, PSAFS.i18n.text.admin.msg.EXPORTCONFIRMTEXT, function (btn) {
						if (btn === 'yes') {
							BC.utils.ResourceUtils.generateAndDownloadFile({
								tContext: vm.get('tContext'),
								requestConfig: {
									url: 'admin/readExportProtocolCommercialPolicyDataAsyncProcess.json',
									params: {
										mandantId: mandantId
									}
								}
							}, true);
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
			}
		]
	}
});
