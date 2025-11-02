/**
 * PSAFS login dialog - contains userName and password
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('PSAFS.view.login.LoginDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsLoginDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.button.Button',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.view.login.LoginController',
		'PSAFS.view.login.LoginViewModel'
	],


	controller: /*  */ 'psafsLoginController',
	viewModel: { type: 'psafsLoginViewModel' },

	title: PSAFS.i18n.text.login.title.LOGIN,

	useDefaultPadding: true,
	bodyPadding: 8,

	height: 150,
	width: 360,

	title: PSAFS.i18n.keys.login.title.USERROLESELECTION,
	closable: false,
	autoShow: true,

	ui: 'dialog-window-ui-neutral',
	defaultContext: 'none',

	layout: { type: 'hbox', align: 'middle' },

	listeners: {
		beforerender: 'onBeforeRender',
		show: 'onShow'
	},

	items: [
		{
			xtype: 'bcComboBox',
			flex: 1,
			name: 'userRole',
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
		},
		{
			xtype: 'box',
			margin: '0 5 0 5',
			bind: {
				hidden: '{!warningText}',
				html: '<i class="fas fa-exclamation-triangle" data-qtip="' + '{warningText}' + '"></i>'
			}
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
		handler: 'onLoginClick'
	}]


});