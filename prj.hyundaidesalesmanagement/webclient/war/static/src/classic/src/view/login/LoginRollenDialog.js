/**
 * HDSM implementation of standalone RollenAuswahl dialog
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('HDSM.view.login.LoginRollenDialog', {
	extend: 'HDSM.view.login.LoginRollenDialogFromLogin',
	alias: 'widget.hdsmLoginRollenDialog',

	requires: [
		'HDSM.view.login.LoginController',
		'HDSM.view.login.LoginViewModel'
	],

	controller: 'hdsmLoginController',
	viewModel: { type: 'hdsmLoginViewModel' }
});