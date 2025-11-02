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
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserLoginPossibilityOTOModel'
	],

	stores: {
		roleStore: {
			type: 'bcStore',
			autoLoad: true,
			model: 'PSAFS.modelGen.session.UserLoginPossibilityOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		warningText: {
			bind: {
				corruptedUserRoles: '{corruptedUserRoles}',
				invalidUserRoles: '{invalidUserRoles}'
			},
			get: function (data) {
				let warning = '';
				if (data.corruptedUserRoles && data.corruptedUserRoles.length > 0) {
					warning += '<strong>' + PSAFS.i18n.text.login.warning.CORRUPTED_ROLES + '</strong><br/>';
					for (const corruptedUserRole of data.corruptedUserRoles) {
						warning += '<br/>' + corruptedUserRole;
					}

				}
				if (data.invalidUserRoles && data.invalidUserRoles.length > 0) {
					if (warning.length > 0) {
						warning += '<br/><br/>'
					}
					warning += '<strong>' + PSAFS.i18n.text.login.warning.INVALID_ROLES + '</strong><br/>';
					for (const invalidUserRole of data.invalidUserRoles) {
						warning += '<br/>' + invalidUserRole;
					}
				}

				return warning.length > 0 ? warning : null;
			}
		}
	},

	data: {
		userRoleSelection: null,
		isConsentGiven: null,
		mandantContext: null,
		corruptedUserRoles: null,
		invalidUserRoles: null
	}
});