/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('PSAFS.view.login.LoginViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsLoginViewModel',

	requires: [
		'BC.data.Store',
		'Ext.data.proxy.Memory'
	],

	stores: {
        roleStore: {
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
			get: function(data) {
				return Ext.isEmpty(data.name) || Ext.isEmpty(data.password);
			}
		}
	},

	data: {
		userRoleSelection: null,
		isConsentGiven: null,
		name: undefined,
		password: undefined,
		mandantContext: null
	}
});