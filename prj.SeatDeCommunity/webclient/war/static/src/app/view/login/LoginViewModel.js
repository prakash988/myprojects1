/**
 * Login view model.
 *
 * @author jan.milota
 * @since 17.02.2016
 */
Ext.define('SDSC.view.login.LoginViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscLoginViewModel',

	requires: [
		'BC.data.Store',
		'Ext.data.proxy.Memory'
	],

	uses: [
		'SDSC.modelGen.session.UserLoginPossibilityOTOModel'
	],

	stores: {
		loginPossibilitiesStore: {
			type: 'bcStore',
			//url: 'login/readUserLoginPossibilities.json',
			//autoLoad: true,
			model: 'SDSC.modelGen.session.UserLoginPossibilityOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	data: {
		currentUserRole: undefined,
		comboReadOnly: false
	}
});