/**
 * The main application class. An instance of this class is created by app.js when it
 * calls Ext.application(). This is the ideal place to handle application launch and
 * initialization details.
 */
Ext.define('PSAFS.AbstractApplication', {
	extend: 'BC.Application',

	uses: [
		'BC.utils.RequestUtils'
	],

	name: 'PSAFS',

	launch: function () {

		// Disable the default method override and let the framework decide
		BC.utils.RequestUtils.DEFAULT_METHOD = null;


		/* HPTASK simon.kohout 20.07.2020 14:28 we have to test all requests to BL - this might not be enough... */
		// Ext.Ajax.setDefaultHeaders({
		// 	'X-CSRF-TOKEN': BC.csrf.csrf_token
		// });
		XMLHttpRequest.prototype.origOpen = XMLHttpRequest.prototype.open;
		XMLHttpRequest.prototype.open = function () {
			this.origOpen.apply(this, arguments);
			this.setRequestHeader('X-CSRF-TOKEN', BC.csrf.csrf_token);
		};
		if (typeof BC.needsLogin !== 'undefined' && BC.needsLogin) {
			this.launchLogin();
		} else {
			this.launchMain();
		}
	},

	onAppUpdate: function () {
		Ext.Msg.confirm('Application Update', 'This application has an update, reload?',
			function (choice) {
				if (choice === 'yes') {
					window.location.reload();
				}
			}
		);
	},

	launchMain: function () {

	},

	launchLogin: function () {

	}
});
