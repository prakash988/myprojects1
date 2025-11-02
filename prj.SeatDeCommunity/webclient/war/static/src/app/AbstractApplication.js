/**
 * The main application class. An instance of this class is created by app.js when it calls
 * Ext.application(). This is the ideal place to handle application launch and initialization
 * details.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.AbstractApplication', {
	extend: 'BC.Application',

	uses: [
		'BC.utils.RequestUtils',
		'SDSC.EnumMetadata'
	],

	name: 'SDSC',

	launch: function () {
		Ext.USE_NATIVE_JSON = false;

		this.callParent(arguments);

		if (Ext.toolkit === "classic") {
			Ext.setGlyphFontFamily('FontAwesome');  // modern toolkit do not use "glyph"
		}

		Ext.Ajax.on({
			beforerequest: function (_, options) {
				options.params = options.params || {};
				options.params.userContext = BC.userContext;
			}
		});

		// /**
		//  * Handling exceptions leading to a new login.
		//  */
		// Ext.Ajax.on('requestexception', function (conn, response) {
		// 	var resp = Ext.JSON.decode(response.responseText, true);
		// 	//noinspection JSUnresolvedVariable
		// 	if (resp && resp.isUserNotLoggedIn === true) {
		// 		new Ext.LoadMask(Ext.getBody(), {
		// 			msg: 'Bitte warten, Sie werden zur Loginmaske weitergeleitet...'
		// 		}).show();
		// 		window.location.reload();
		// 	}
		// });

		// Disable the default method override and let the framework decide
		BC.utils.RequestUtils.DEFAULT_METHOD = null;

		var me = this;

		// This variable is rendered into the .jsp in case the user needs a login
		//noinspection JSUnresolvedVariable
		if (typeof BC.needsLogin !== 'undefined' && BC.needsLogin) {
			me.launchLogin();
		} else {
			var hash = window.location.hash;
			// the slot machine cant be started for modern toolkit or community application module
			if ((BC.applicationModule !== SDSC.EnumMetadata.system.ApplicationModule.constants.SALESMAN.name || Ext.toolkit !== "classic") && hash && (hash.indexOf("#slotMachineConfig") === 0 || hash.indexOf("#slotMachine") === 0)) {
				BC.utils.RequestUtils
					.ajax({
						url: 'system/readApplicationUrl.json',
						params: {
							applicationModule: SDSC.EnumMetadata.system.ApplicationModule.constants.SALESMAN.name
						}
					})
					.then(function (result) {
						if (result.success && result.data) {
							window.location = result.data.url + hash;
						}
					})
					.done();
			} else {
				BC.utils.RequestUtils
					.ajax({ url: 'login/readUserSessionInfo.json' })
					.then(function (result) {
						if (result.success) {
							me.launchMain(result.data);
						}
					})
					.done();
			}
		}
	},

	onAppUpdate: function () {
		Ext.Msg.confirm(
			'Application Update', 'The application has an update, reload?',
			function (choice) {
				if (choice === 'yes') {
					window.location.reload();
				}
			});
	},

	/**
	 * @protected
	 * @abstract
	 * @param {Object} userSessionInfo - User session info to be provided to the main app UC
	 */
	launchMain: function (userSessionInfo) {
	},

	/**
	 * @protected
	 * @abstract
	 */
	launchLogin: function () {
	}
});

// These variables are rendered to the JSP - we declare the namespaces so the context help can pick them up
Ext.ns('BC.Locale');
Ext.ns('BC.VersionInfo');
Ext.ns('BC.userContext');