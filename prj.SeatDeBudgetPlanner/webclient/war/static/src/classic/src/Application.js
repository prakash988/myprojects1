Ext.define('SDBP.Application', {
	extend: 'SDBP.AbstractApplication',

	requires: [
		'SDBP.view.login.Login',
		'SDBP.view.main.Main'
	],

	launchLogin: function () {
		Ext.create('SDBP.view.login.Login');
	},

	launchMain: function (userSessionInfo) {
		Ext.create('SDBP.view.main.Main', {
			startTabs: BC.startTabs,
			viewModel: {
				data: {
					userSessionInfo: userSessionInfo
				}
			}
		});
	}
});