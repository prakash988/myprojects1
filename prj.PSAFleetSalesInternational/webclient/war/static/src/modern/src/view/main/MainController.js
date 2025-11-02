/**
 * Main Controller
 *
 * @author bretislav.kindl
 * @since 26.09.2022
 */
Ext.define('PSAFS.view.main.MainController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMainController',

	requires: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function(){
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'login/readUserSessionInfo.json'
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{PSAFS.session.UserSessionInfoOTO} data
					 */
					var data = result.data;
					var systemMessageData = data.systemMessage;

					vm.set('changeUserRolePermissionLevel', data.userActionPermissions.changeUserRolePermissionLevel);
					vm.set('changeUserPasswordPermissionLevel', data.userActionPermissions.changeUserPasswordPermissionLevel);
					vm.set('changeUserLanguagePermissionLevel', data.userActionPermissions.changeUserLanguagePermissionLevel);
					vm.set('marketName', data.marketName);
					vm.set('userSessionInfo', data);
				}
			}).done();
	},
});