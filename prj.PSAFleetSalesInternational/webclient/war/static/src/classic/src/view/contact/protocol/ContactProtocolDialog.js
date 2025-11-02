/**
 * ContactProtocolDialog
 *
 * @author Sreeraj Rajappan
 * @since 15-02-2018
 */
Ext.define('PSAFS.view.contact.protocol.ContactProtocolDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsContactProtocolDialog',

	requires: [
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactProtocolItemOTOModel'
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
			xtype: 'bcTextField',
			labelWidth: 120,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.contact.protocol.field.label.KEYWORD,
				metadata: PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata.keyword,
				allowBlank: false
			},
			{
				xtype: 'bcTextArea',
				height: 150,
				fieldLabel : PSAFS.i18n.text.contact.protocol.field.label.DESCRIPTION,
				metadata : PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata.description
			},
			{
				fieldLabel : PSAFS.i18n.text.contact.protocol.field.label.DECISION,
				metadata : PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata.decision
			},
			{
				fieldLabel : PSAFS.i18n.text.contact.protocol.field.label.RESPONSIBILITY,
				metadata : PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata.responsibility
			},
			{
				fieldLabel : PSAFS.i18n.text.contact.protocol.field.label.DEADLINE,
				metadata : PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata.deadline
			}
		]
	}
});