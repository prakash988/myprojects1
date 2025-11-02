/**
 * News detail dialog
 *
 * @author adam.dressler
 * @since 05.12.2017
 */
Ext.define('PSAFS.view.news.NewsDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsNewsDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.FileUploadField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.form.CheckboxGroup',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.news.NewsDetailOTOModel'
	],

	closable: false,

	useDefaultPadding: true,

	constrain: true,
	modal: true,
	width: 800,
	modeHolder: true,
	bind: {
		mode: '{newsDialogMode}',
		title: PSAFS.i18n.text.news.title.NEWS + '{modeTitle}'
	},

	listeners: {
		afterrender: 'onAfterRender'
	},

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'newsDetailRecord',
		useDefaultPadding: true,
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					modeBehavior: '{deleteBehavior}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonSave({
				formBind: true,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onSave'
			}),
			PSAFS.component.Button.createButtonEdit({
				bind: {
					modeBehavior: '{editBehavior}'
				},
				handler: 'onEdit'
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onCancel'
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancel'
			})],

		defaults: {
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			flex: 1,
			bindOn: 'both'
		},

		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.news.field.label.TITLE,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.title
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.news.field.label.VALIDSINCE,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.validSince,
				reference: 'date_from'
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.validUntil,
				reference: 'date_to'
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.news.field.label.ACTIVE,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.isActive
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.news.field.label.DESCRIPTION,
				height: 100,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.description
			},
			{
				xtype: 'checkboxgroup',
				fieldLabel: PSAFS.i18n.text.news.field.label.ALLOWEDUSERROLEGROUP,
				minHeight: 130,
				reference: 'userRolesGroup',
				required: true,
				allowBlank: false,
				columns: 4,
				scrollable: true
			},
			{
				xtype: 'bcFileUploadField',
				reference: 'newsFileUploadField',
				downloadAllowed: true,
				listeners: {
					download: 'onDocumentClick'
				},
				required: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: BC.i18n.text.common.field.document.LABEL,
				metadata: PSAFS.modelGen.news.NewsDetailOTOModel.metadata.document,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
					hidden: true
				}
			}
		]
	}
});