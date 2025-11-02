/**
 * Customer document detail dialog
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.view.customer.document.CustomerDocumentDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerDocumentDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.FileUploadField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ChangedCustomerDocumentITOModel',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel'
	],

	useDefaultPadding: true,

	width: 500,
	height: 315,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	autoForceMode: true,

	title: PSAFS.i18n.text.document.title.DOCUMENT,

	bind: {
		mode: '{dialogMode}'
	},

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'customerDocumentData',
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{documentDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
				bind: {
					behavior: '{documentModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				margin: '0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 110,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.document.field.label.KEYWORD,
				bindOn: 'both',
				metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.keyword
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.document.field.label.DESCRIPTION,
				style: 'padding-top: 1px',
				labelStyle: 'vertical-align: top;',
				metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				height: 120
			},
			{
				xtype: 'bcFileUploadField',
				height: 24,
				reference: 'customerDocumentFileUploadField',
				downloadAllowed: true,
				listeners: {
					download: 'onDocumentClick'
				},
				required: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: BC.i18n.text.common.field.document.LABEL,
				metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.document,
				fileField: {
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
					hidden: true
				}
			},
			{
				xtype: 'bcCheckBox',
				boxLabel: PSAFS.i18n.keys.customer.document.field.label.VISIBLEONLYFORINTERNALUSERS,
				labelWidth: 150,
				labelAlign: 'right',
				metadata: PSAFS.modelGen.customer.ChangedCustomerDocumentITOModel.metadata.isInternal
			}
		]
	}
});