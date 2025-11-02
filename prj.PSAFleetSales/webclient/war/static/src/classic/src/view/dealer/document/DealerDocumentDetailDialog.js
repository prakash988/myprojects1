/**
 * DealerDocument DetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 11-12-2017
 */
Ext.define('PSAFS.view.dealer.document.DealerDocumentDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDealerDocumentDetailDialog',

	requires: [
		'BC.component.form.BindableFileUploadField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel'
	],

	width: 500,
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
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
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
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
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
		bodyStyle: 'background-color: #f1f1f1;',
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
				metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.keyword,
				bind: {
					value: '{dialogData.' + PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.keyword.name +'}'
				}
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.document.field.label.DESCRIPTION,
				labelStyle: 'vertical-align: top;',
				metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					value: '{dialogData.' + PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.description.name +'}'
				},
				height: 120,
				margin: '3 0 0 0'
			},
			{
				xtype: 'container',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				height: 24,
				layout: {
					type: "hbox"
				},
				items: [
					{
						xtype: 'bcBindableFileUploadField',
						reference: 'uploadFile',
						width: 447,
						labelWidth: 110,
						height: 24,
						fieldLabel: PSAFS.i18n.text.document.field.label.DOCUMENT,
						cls: 'psafs-bindable-fileupload-field',
						bind: {
							width: '{fileUploadFieldWidth}'
						},
						fileField: {
							name: 'document',
							maxHeight: 22,
							bind: {
								value: '{fileUploadFieldValue}'
							},
							buttonConfig: {
								highlight: true
							}
						},
						displayField: {
							metadata: PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.document,
							highlight: true,
							bind: {
								value: '{documentName}'
							},
							renderer: 'onUploadDisplayFieldRender'
						}
					},
					{
						xtype: "container",
						width: 2
					},
					PSAFS.component.Button.createButtonDelete({
						handler: 'onRemoveFile',
						highlight: true,
						formLine: true,
						text: '',
						padding: '2 5',
						style: 'margin-top: -4px !important;',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
						bind: {
							modeBehavior: '{fileDeleteBtnMB}'
						}
					})
				]
			}
		]
	}
});