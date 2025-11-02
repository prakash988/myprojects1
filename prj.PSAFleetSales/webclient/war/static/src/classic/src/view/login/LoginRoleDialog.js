/**
 * PSAFS implementation of Rollenauswahl dialog
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('PSAFS.view.login.LoginRoleDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsLoginRoleDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.button.Button',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n'
	],

	useDefaultPadding: true,
	bodyPadding: 8,

	height: 150,
	width: 300,

	title: PSAFS.i18n.keys.login.title.USERROLESELECTION,
	closable: false,
	autoShow: true,

	ui: 'dialog-window-ui-neutral',
	defaultContext: 'none',

	layout: {type: 'hbox', align: 'middle'},

	items: [
		{
			xtype: 'bcComboBox',
			flex: 1,
			name: 'userRole',
			displayField: 'mandantRole',
			defaultBindProperty: 'selection',
			queryMode: 'local',
			bind: {
				store: '{roleStore}',
				selection: '{userRoleSelection}'
			},
			listeners: {
				render: function (combo) {
					combo.getPicker().addCls('neutralComboCls');
			}
			},
			required: true,
			forceSelection: false,
			editable: false
		}
	],

	bbar: ['->', {
		xtype: 'button',
		ui: 'dialog-action-button-neutral',
		width: 90,
		text: "OK",
		disabled: true,
		bind: {
			disabled: '{!userRoleSelection}'
		},
		handler: 'onRoleSelection'
	}]
});