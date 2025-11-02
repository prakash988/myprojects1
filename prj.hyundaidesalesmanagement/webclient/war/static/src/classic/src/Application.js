/**
 * @author adam.dressler
 * @since 27.09.2017
 */
Ext.define('HDSM.Application', {
	extend: 'HDSM.AbstractApplication',

	requires: [
		'HDSM.view.main.Main',
		'HDSM.view.login.LoginDialog',
		'HDSM.view.login.LoginRollenDialog'
	],

	/**
	 * @inheritDoc
	 */
	launchMain: function () {
		Ext.create('HDSM.view.main.Main', { startTabs: BC.startTabs });

	},

	launchLogin: function () {
		Ext.create('HDSM.view.login.LoginDialog', {
			viewModel: {
				data: {}
			}
		});
	},

	launchRolleLogin: function () {
		Ext.create('HDSM.view.login.LoginRollenDialog', {
			viewModel: {
				data: {}
			}
		});
	}
});