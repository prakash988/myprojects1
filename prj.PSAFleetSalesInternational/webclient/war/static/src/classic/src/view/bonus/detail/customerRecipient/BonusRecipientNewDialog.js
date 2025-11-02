/**
 * Bonus Recipient New Dialog
 *
 * @author solan
 * @since 06-Aug-21
 */
Ext.define('PSAFS.view.bonus.detail.customerRecipient.BonusRecipientNewDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBonusRecipientNewDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.view.bonus.browse.BonusRecipientNewDialog.TITLE,

	resetOnShow: true,
	modal: true,
	width: 730,

	form: {
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onCreateRecipientNewDialog',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelRecipientDialog',
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.bonus.browse.BonusRecipientNewDialog.field.SELECTPROTOCOL,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				flex: 1,
				allowBlank: false,
				queryCaching: false,
				bind: {
					store: '{protocolComboStore}',
					selection: '{selectedProtocol}'
				},
				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<div class="x-boundlist-item" style="margin:3px 0px;border-bottom:1px solid #f0f0f0;">',
					'<table width="580">' +
					'<td width="150">{text}</td><td width="330">{protocolTypeName}</td><td width="100">{protocolState.text}</td></tr></table></div>',
					'</tpl>'
				)
			}
		]
	}
});