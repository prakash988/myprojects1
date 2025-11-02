/**
 * The main application class. An instance of this class is created by app.js when it calls
 * Ext.application(). This is the ideal place to handle application launch and initialization
 * details.
 */

Ext.define('SDBP.AbstractApplication', {
	extend: 'BC.Application',

	uses: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils'
	],

	name: 'SDBP',

	logBuffer: [],
	logBufferFlushThreshold: 200,


	launch: function () {
		var me = this,
			requestId = 0,
			requestCache = {};

		this.callParent(arguments);
		Ext.setGlyphFontFamily('FontAwesome');

		XMLHttpRequest.prototype.origOpen = XMLHttpRequest.prototype.open;
		XMLHttpRequest.prototype.open = function () {
			this.origOpen.apply(this, arguments);
			this.setRequestHeader('X-CSRF-TOKEN', BC.csrf.csrf_token);
		};
		if (typeof BC.logRequests !== 'undefined' && BC.logRequests) {
			Ext.Ajax.on({
				beforerequest: function (_, options) {
					options.params = options.params || {};
					options.params.startTimestamp = requestCache[options.requestId = requestId++] = new Date().getTime();
				},
				requestcomplete: function (_, response, options) {
					/** @type {SDBP.system.PerformanceMonitorLogResultItemITO} */
					var log = {};
					response = BC.utils.RequestUtils.decodeResponse(response);
					if (response.requestId) {
						log.requestId = response.requestId;
						log.startTimestamp = requestCache[options.requestId];
						log.endTimestamp = new Date().getTime();
						me.logBuffer.push(log);
						delete requestCache[options.requestId];
						if (me.logBuffer.length > me.logBufferFlushThreshold) {
							me.flushLogBuffer();
						}
					}
				}
			});
		}
		/**
		 * Handling exceptions leading to a new login.
		 */
		Ext.Ajax.on('requestexception', function (conn, response) {
			var resp = Ext.JSON.decode(response.responseText, true);
			//noinspection JSUnresolvedVariable
			if (resp && resp.isUserNotLoggedIn === true) {
				var loadMask = new Ext.LoadMask({
					msg: 'Bitte warten, Sie werden zur Loginmaske weitergeleitet...',
					target: Ext.getBody().component
				});
				loadMask.show();
				window.location.reload();
			}
		});

		// Disable the default method override and let the framework decide
		BC.utils.RequestUtils.DEFAULT_METHOD = null;

		// This variable is rendered into the .jsp in case the user needs a login
		//noinspection JSUnresolvedVariable
		if (typeof BC.needsLogin !== 'undefined' && BC.needsLogin) {
			me.launchLogin();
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
	},

	flushLogBuffer: function (callback) {

		if (typeof BC.logRequests !== 'undefined' && BC.logRequests) {

			var app = SDBP.getApplication();

			BC.utils.RequestUtils
				.ajax({
					url: 'performanceMonitor/logPerformanceMonitorResult.json',
					params: { performanceMonitorLogResultList: Ext.JSON.encode(app.logBuffer) }
				})
				.then(function (result) {
					if (result.success) {
						delete app.logBuffer;
						app.logBuffer = [];
						if (Ext.isFunction(callback)) {
							callback(result);
						}
					}
				})
				.done();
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
