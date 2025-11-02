/**
 * User browseTab controller
 *
 * @author Adam Dressler
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.admin.user.UserBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsUserBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	onBtnDetail: function () {
		const dlg = this.getView().getUserDetailDialog(),
			userId = this.getViewModel().get('selectedUserRecord.userId');

		dlg.center();
		dlg.getController().showUserDetail(userId, BC.utils.BehaviorUtils.modes.view);
	},

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('userGridStore');
		if (store) {
			store.reload();
		}
	}
});