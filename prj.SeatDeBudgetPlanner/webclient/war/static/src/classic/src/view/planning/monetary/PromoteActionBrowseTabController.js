/**
 * PromoteAction BrowseTab Controller
 *
 * @author vivek.gn
 * @since 7/31/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel();
		/** @type {SDBP.planning.monetary.action.PromoteActionItemOTO[]} */
		d = data.data;
		f = d.data;//todo this line is temporary

		vm.set(
			SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel.metadata.promoteActionCreationPermissionLevel.name,
			d.promoteActionCreationPermissionLevel
		);
		vm.set(
			SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel.metadata.promoteActionCopyingPermissionLevel.name,
			d.promoteActionCopyingPermissionLevel
		);
	},

	onBtnNew: function () {
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.create, null);
	},

	onBtnDetail: function () {
		var promoteActionId = this.getViewModel().get('selectedRecord.promoteActionId');
		if (!Ext.isEmpty(promoteActionId)) {
			this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, promoteActionId);
		}
	},

	/**
	 * Opens Promote action detail
	 * @param {String} tabMode {@link BC.utils.BehaviorUtils.modes}
	 * @param {Number/null} promoteActionId (null for "create" mode only
	 */
	doOpenDetail: function (tabMode, promoteActionId) {
		var me = this;

		SDBP.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					promoteActionId: promoteActionId,
					tabMode: tabMode,
					baseDataAction: SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_CREATION.name
				}
			}
		}, me.getView().getPromoteActionDetailConfig()));
	},

	onCopy: function () {
		var me = this,
			vm = me.getViewModel();

		SDBP.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					promoteActionId: null,
					promoteActionVersionId: vm.get('selectedRecord.currentPromoteActionVersionId'),
					tabMode: BC.utils.BehaviorUtils.modes.create,
					baseDataAction: SDBP.EnumMetadata.planning.monetary.action.PromoteActionBaseTabOperationType.constants.PROMOTE_ACTION_COPYING.name
				}
			}
		}, me.getView().getPromoteActionDetailConfig()));
	}
});