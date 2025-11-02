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
		'BC.component.form.TextField',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.login.LoginController',
		'PSAFS.view.login.LoginRoleDialog',
		'PSAFS.view.login.LoginViewModel'
	],

	//useDefaultPadding: true,
	bodyPadding: 8,

	controller: /*  */ 'psafsLoginController',
	viewModel: { type: 'psafsLoginViewModel' },

	title: PSAFS.i18n.text.login.title.LOGIN,
	closable: false,
	autoShow: true,
	validateOnShow: true,
	height: 150,
	width: 300,

	lazyItems: [
		{ xtype: "psafsLoginRoleDialog", lazyConfigName: 'userRoleDialog' },
		{ xtype: 'psafsConsentToPersonalDataProcessingDialog', lazyConfigName: 'consentToPersonalDataProcessingDialog' }
	],


	listeners: {
		beforerender: 'onBeforeRender'
	},

	items: [{
		xtype: 'bcTextField',
		bindOn: 'both',
		name: 'loginName',
		fieldLabel: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
		required: true,
		allowBlank: false,
		bind: {
			value: '{name}',
			fieldLabel: '{loginFieldLabel}'
		}
	}, {
		xtype: 'bcTextField',
		bindOn: 'both',
		fieldLabel: PSAFS.i18n.text.admin.field.label.PASSWORD,
		inputType: "password",
		name: 'password',
		required: true,
		allowBlank: false,
		hideEmptyLabel: true,
		bind: {
			value: '{password}'
		}
	}],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonOk({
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