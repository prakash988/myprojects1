/**
 * Protocol Base Condition Add Leaser Dialog
 *
 * @author petr.darbujan
 * @since 23.05.2023
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionAddLeaserDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolBaseConditionAddLeaserDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel'
	],

	title: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionAddLeaserDialog.TITLE,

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
				handler: function () {
					const dialog = this.up('bcFormDialogWindow');
					dialog.lookupViewModel().getStore('leaserListStore').add(dialog.down('bcComboBox').getSelection())
					dialog.hide();
				},
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function () {
					this.up('bcFormDialogWindow').hide();
				},
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionAddLeaserDialog.SELECT_CUSTOMER,
				defaultBindProperty: 'selection',
				displayField: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel.metadata.customerLegalName.name,
				valueField:  PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel.metadata.customerId.name,
				editable: true,
				forceSelection: true,
				flex: 1,
				allowBlank: false,
				queryCaching: false,
				//searchSupport: true,
				bind: {
					store: '{searchLeaserListStore}',
				},
				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<div class="x-boundlist-item" style="margin:3px 0px;border-bottom:1px solid #f0f0f0;">',
					'<table width="580">' +
					'<td width="150">{customerNationalIdent}</td><td width="300">{customerLegalName}</td></tr></table></div>',
					'</tpl>'
				)
			}
		]
	}
});