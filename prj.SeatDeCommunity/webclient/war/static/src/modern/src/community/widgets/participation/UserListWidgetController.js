/**
 * UserList Widget Controller
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.widgets.participation.UserListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscUserListWidgetController',

	onRefresh: function () {
		var v = this.getView();
		var store = this.getStore('userListStore');
		if (store) {
			store.reload();
		}
	},

	onUserListResponseData: function(store, result){
		var vm = this.getViewModel();

		if (result.success && result.data){
			vm.set('userListExportPermissionLevel', result.data.userListExportPermissionLevel);
		}
	}
});