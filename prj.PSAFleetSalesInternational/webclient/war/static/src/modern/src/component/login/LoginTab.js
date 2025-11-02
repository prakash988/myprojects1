/**
 * Login Tab
 *
 * @author bretislav.kindl
 * @since 11.08.2022
 */
Ext.define('PSAFS.component.login.LoginTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsLoginTab',

	requires: [
		'PSAFS.component.button.ButtonTemplate',
		'PSAFS.component.login.LoginTabController',
		'PSAFS.component.login.LoginTabViewModel',
	],

	controller: /*  */ 'psafsLoginTabController',
	viewModel: { type: 'psafsLoginTabViewModel' },

	title: 'Login',

	listeners: {
		initialize: 'onRefresh'
	},

	items: [
	]
});