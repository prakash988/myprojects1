/**
 * Main ViewModel
 *
 * @author vivek.gn
 * @since 7/29/2019
 */
Ext.define('SDBP.view.main.MainViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpMainViewModel',

	formulas: {
		userActionPermissions: {
			bind: '{userSessionInfo}',
			/** @param {SDBP.session.UserSessionInfoOTO} val */
			get: function (val) {
				return val.userActionPermissions;
			}
		},

		userName: {
			bind: '{userSessionInfo}',
			/** @param {SDBP.session.UserSessionInfoOTO} val */
			get: function (val) {
				return val.displayName;
			}
		}
	},

	data: {
		userSessionInfo: null,
		lastAjaxResponse: null
	}

});