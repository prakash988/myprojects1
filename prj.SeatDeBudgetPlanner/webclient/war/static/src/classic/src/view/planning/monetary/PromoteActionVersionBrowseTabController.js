/**
 * PromoteActionVersionBrowseTab controller
 *
 * @author priyanka.khatawate
 * @since 23-09-2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionVersionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionVersionBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	onRefresh: function () {
		this.getViewModel().getStore('promoteActionVersionGridStore').reload();
	},
	onGridStoreResponseData: function (store, result) {
		var vm = this.getViewModel();
		var data = result.data;
		if (result.success && data) {
			vm.set('promoteActionVersionExportListPermissionLevel', data.promoteActionVersionExportListPermissionLevel);
		}
	},
	onButtonDetail: function () {
		var promoteActionId = this.getViewModel().get('selectedRecord.promoteActionId'),
			promoteActionVersionId = this.getViewModel().get('selectedRecord.promoteActionVersionId');
		if (!Ext.isEmpty(promoteActionVersionId)) {
			this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, promoteActionId, promoteActionVersionId);
		}
	},
	/**
	 * Opens Promote action detail
	 * @param {String} tabMode {@link BC.utils.BehaviorUtils.modes}
	 * @param {Number/null} promoteActionId (null for "create" mode only
	 * @param {Number/null} promoteActionVersionId
	 */
	doOpenDetail: function (tabMode, promoteActionId, promoteActionVersionId) {
		var me = this;

		SDBP.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					promoteActionId: promoteActionId,
					promoteActionVersionId: promoteActionVersionId,
					tabMode: tabMode
				}
			}
		}, me.getView().getPromoteActionDetailConfig()));
	}

});