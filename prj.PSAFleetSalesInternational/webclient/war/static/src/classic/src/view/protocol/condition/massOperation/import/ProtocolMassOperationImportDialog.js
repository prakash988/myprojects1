/**
 * Base Condition Template Upload Dialog
 *
 * @author Vivek.gn
 * @since 23-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolMassOperationImportDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel'
	],

	width: 600,

	useDefaultPadding: true,

	constrain: true,
	modal: true,

	closable: false,

	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,

	title: PSAFS.i18n.text.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog.TITLE,

	/**
	 * @event save
	 * @param {PSAFS.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog} component
	 * @param {String} documentId
	 */

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		style: 'background: white;',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			BC.component.Button.createButtonSave({
				text: PSAFS.i18n.text.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog.button.IMPORT,
				iconCls: 'fas fa-file-upload',
				handler: function(button){
					const dialog = button.up('bcFormDialogWindow');
						dialog.fireEvent('save', dialog, dialog.down('bcFileUploadField').getValue().id);
						Ext.defer(dialog.destroy, 100, dialog);
				},
				formBind: true
			}),
			BC.component.Button.createButtonClose({
				handler: function(button){
					button.up('bcFormDialogWindow').destroy();
				}
			})
		],
		items: [
			{
				xtype: 'bcFileUploadField',
				fieldLabel: BC.i18n.text.common.field.document.LABEL,
				margin: '10 10 10 10',
				height: 24,
				//downloadAllowed: true,
				instantUpload: true,
				emptyText: true,
				allowBlank: false,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
				},
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.document
			}
		]
	}
});