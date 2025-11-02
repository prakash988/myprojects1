/**
 * Login view.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define("SDSC.view.login.Login", {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdrpLogin',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
		'SDSC.i18n',
		'SDSC.view.login.LoginController',
		'SDSC.view.login.LoginViewModel'
	],

	controller: 'sdrmLoginController',
	viewModel: { type: 'sdrmLoginViewModel' },

	title: SDSC.i18n.text.KEY35,
	autoShow: true,

	listeners: {
		afterrender: 'onAfterRender'
	},

	items: {
		xtype: 'bcFormPanel',
		reference: 'form',
		bodyStyle: 'background-color: #F1F1F1;',
		items: [{
			xtype: 'bcLocalizedEnumCombo',
			allowBlank: false,
			editable: false,
			forceSelection: true,
			queryMode: 'local',
			width: 200,
			bind: {
				store: '{loginPossibilitiesStore}',
				value: {
					bindTo: '{currentUserRole}',
					lazy: false
				}
			}
		}],
		buttons: [
			BC.component.Button.createButtonLogin({
				formBind: true,
				listeners: {
					click: 'onLoginClick'
				}
			})
		]
	}
});
