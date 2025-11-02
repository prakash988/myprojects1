/**
 * Base Condition Template Upload Dialog
 *
 * @author Vivek.gn
 * @since 23-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.BaseConditionTemplateUploadDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBaseConditionTemplateUploadDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel'
	],

	width: 400,

	useDefaultPadding: true,

	constrain: true,
	modal: true,

	closable: false,

	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,

	title: PSAFS.i18n.text.UPLOAD_TEMPLATE_FOR_BASE_CONDITIONS1,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		//bindToRecord: 'employeeCertificate',
		style: 'background: white;',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onUploadTemplateSave',
				formBind: true
			}),
			BC.component.Button.createButtonClose({
				handler: 'onUploadTemplateDialogClose'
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
				required: false,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
				},
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.document
			}
		]
	}
});