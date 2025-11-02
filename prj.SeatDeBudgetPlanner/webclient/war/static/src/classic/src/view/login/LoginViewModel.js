/**
 * Login ViewModel
 *
 * @author vivek.gn
 * @since 7/29/2019
 */
Ext.define('SDBP.view.login.LoginViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpLoginViewModel',

	requires: [
		'BC.store.LocalizedEnumStore',
		'Ext.data.proxy.Memory'
	],

	stores: {
		loginPossibilitiesStore: {
			type: 'bcLocalizedEnumStore',
			proxy: {
				type: 'memory'
			}
		},
		languageStore: {
			type: 'bcLocalizedEnumStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	data: {
		currentUserRole: undefined,
		currentLanguage: null,
		disclaimer: null,
		comboReadOnly: false
	}

});