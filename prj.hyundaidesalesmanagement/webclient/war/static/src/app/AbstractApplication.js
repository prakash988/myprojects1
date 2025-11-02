/**
 * The main application class. An instance of this class is created by app.js when it
 * calls Ext.application(). This is the ideal place to handle application launch and
 * initialization details.
 */
Ext.define('HDSM.AbstractApplication', {
	extend: 'BC.Application',

	requires: [
		'HDSM.i18n'
	],

	name: 'HDSM',

	launch: function () {
		if (BC.benutzerHasMultipleRollen) {
			this.launchRolleLogin();
		} else if (Object.keys(BC.Benutzer).length === 0) {
			this.launchLogin();
		} else {
			this.launchMain();
		}
	},

	onAppUpdate: function () {
		Ext.Msg.confirm(HDSM.i18n.text.ANWENDUNGSAKTUALISIERUNG, HDSM.i18n.text.DIESE_ANWENDUNG_HAT_EIN_UPDATE__NEU_LADEN_,
			function (choice) {
				if (choice === 'yes') {
					window.location.reload(true);
				}
			}
		);
	},

	launchMain: function () {

	},

	launchLogin: function () {

	},

	launchRolleLogin: function () {

	}
});
