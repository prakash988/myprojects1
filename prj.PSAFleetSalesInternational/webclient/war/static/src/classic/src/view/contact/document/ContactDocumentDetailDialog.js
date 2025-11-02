/**
 * ContactDocumentDetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 02-01-2018
 */
Ext.define('PSAFS.view.contact.document.ContactDocumentDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsContactDocumentDetailDialog',

	requires: [
		'BC.component.form.FileUploadField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.DataDocumentItemOTOModel'
	],

	width: 700,
	// height: 300,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{dialogMode}'
	},

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'documentDialogData',
		markEditableFields: true,
		trackResetOnLoad: true,
		buttons: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onOk',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			labelWidth: 110,
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.document.field.label.KEYWORD,
				metadata: PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata.keyword
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.document.field.label.DESCRIPTION,
				labelStyle: 'vertical-align: top;',
				metadata: PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				height: 120,
				margin: '7 0 0 0',
				allowBlank: false
			},
			{
				xtype: 'bcFileUploadField',
				reference: 'contactDocumentFileUploadField',
				downloadAllowed: true,
				listeners: {
					download: 'onDocumentClick'
				},
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
					hidden: true,
					listeners: {
						change: 'onFileChange'
					}
				},
				removeButton: {
					listeners: {
						click: 'onRemoveBtnClick'
					}
				},
				required: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: PSAFS.i18n.text.document.field.label.DOCUMENT,
				metadata: PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata.document
			}
		]
	}
});