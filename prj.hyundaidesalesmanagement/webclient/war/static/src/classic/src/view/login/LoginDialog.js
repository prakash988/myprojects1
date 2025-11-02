/**
 * HDSM login dialog - contains userName and password
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('HDSM.view.login.LoginDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.hdsmLoginDialog',

	requires: [
		'Ext.toolbar.Fill',
		'BC.component.form.DisplayField',
		'BC.component.form.TextField',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'HDSM.component.Button',
		'HDSM.i18n',
		'HDSM.view.login.LoginRollenDialogFromLogin',
		'HDSM.view.login.LoginController',
		'HDSM.view.login.LoginViewModel'
	],

	useDefaultPadding: true,

	controller: 'hdsmLoginController',
	viewModel: { type: 'hdsmLoginViewModel' },

	title: HDSM.i18n.text.login.title.LOGIN,
	closable: false,
	autoShow: true,
	validateOnShow: true,
	width: 288,

	cls: 'white-background-hyundai',

	lazyItems: [
		{ xtype: "hdsmLoginRollenDialogFromLogin", lazyConfigName: 'benutzerRollenDialogFromLogin' }
	],

	listeners: {
		beforerender: 'onBeforeRender'
	},

	items: [
		{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			padding: '10 10 0 10',
			items: [
				{
					xtype: 'bcTextField',
					bindOn: 'both',
					name: 'loginName',
					fieldLabel: HDSM.i18n.text.admin.field.label.LOGIN_NAME,
					required: true,
					allowBlank: false,
					bind: {
						value: '{name}'
					},
					listeners: {
						specialkey: 'onSpecialKey'
					}
				}, {
					xtype: 'bcTextField',
					bindOn: 'both',
					fieldLabel: HDSM.i18n.text.admin.field.label.PASSWORD,
					inputType: "password",
					name: 'password',
					required: true,
					allowBlank: false,
					hideEmptyLabel: true,
					bind: {
						value: '{password}'
					},
					listeners: {
						specialkey: 'onSpecialKey'
					}
				}, {
					xtype: 'bcDisplayField',
					fieldCls: 'login-error-message',
					bind: {
						value: '{loginErrorMessage}'
					}
				}
			]
		}
	],

	bbar: [
		'->',
		HDSM.component.Button.createButtonOk({
			width: 90,
			text: "OK",
			disabled: true,
			bind: {
				disabled: '{validLoginData}'
			},
			handler: 'onLoginClick'
		})
	]
});
