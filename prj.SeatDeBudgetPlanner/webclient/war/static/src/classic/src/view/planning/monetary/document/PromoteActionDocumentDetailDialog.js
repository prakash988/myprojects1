/**
 * promoteAction Document Detail Dialog
 *
 * @author priyanka.Khatawate
 * @since 08-08-2019
 */
Ext.define('SDBP.view.planning.monetary.document.PromoteActionDocumentDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpPromoteActionDocumentDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.BindableFileUploadField',
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel'
	],

	width: 500,
	closable: false,
	modal: true,
	resetOnShow: true,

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
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					modeBehavior: '{documentDeletePermission}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					modeBehavior: '{documentModificationPermission}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcDisplayField',
			labelWidth: 80,
			align: 'left',
			sidePadding: 0,
			margin: '2 0 0 0'
		},
		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				width: '100%',
				items: [
					{
						xtype: 'container',
						width: '70%',
						padding: '5 0 0 0',
						items: [{
							xtype: 'bcDisplayField',
							labelWidth: 80,
							fieldLabel: SDBP.i18n.text.DATUM,
							metadata: SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.createDate,
							renderer: 'dateRendererColumn'
						}]
					},
					{
						xtype: 'container',
						layout: {
							pack: 'end'
						},
						width: '30%',
						items: [
							{
								xtype: 'bcKeyValueCombo',
								labelWidth: 80,
								width: 140,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								bind: {
									store: '{promoteActionVersionStore}',
									value: '{promoteActionVersion}'
								},
								fieldLabel: SDBP.i18n.text.VERSION,
								metadata: SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.promoteActionVersion
							}
						]
					}
				]
			},
			{
				fieldLabel: SDBP.i18n.text.BENUTZER,
				metadata: SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.createUserName
			}, {
				xtype: 'bcTextArea',
				fieldLabel: SDBP.i18n.text.BEMERKUNG,
				labelStyle: 'vertical-align: top;',
				metadata: SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					value: '{documentDescription}'
				},
				height: 120,
				margin: '7 0 0 0',
				allowBlank: false
			},
			{
				xtype: 'bcFileUploadField',
				fieldLabel: SDBP.i18n.text.DOKUMENT,
				metadata: SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.document,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				downloadAllowed: true,
				listeners: {
					download: 'onDocumentClick'
				},
				bind: {
					value: '{document}'
				}
			}
		]
	}
});
