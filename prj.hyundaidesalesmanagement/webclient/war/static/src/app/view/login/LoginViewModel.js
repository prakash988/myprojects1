/**
 * HDSM implementation of Login view model for login and role dialog
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('HDSM.view.login.LoginViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmLoginViewModel',

	requires: [
		'BC.data.Store',
		'Ext.data.proxy.Memory'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		rollenStore: {
			type: 'bcStore',
			proxy: 'memory'
		}
	},

	formulas: {
		validLoginData: {
			bind: {
				name: '{name}',
				password: '{password}'
			},
			get: data => {
				return Ext.isEmpty(data.name) || Ext.isEmpty(data.password);
			}
		}
	},

	data: {
		benutzerRolleSelection: null,
		loginErrorMessage: null,
		name: undefined,
		password: undefined,
	}
});