/**
 * Text Block Browse Grid Controller
 *
 * @author bretislav.kindl
 * @since 15.09.2022
 */
Ext.define('SDBP.view.textBlock.browse.TextBlockBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpTextBlockBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		let vm = this.getViewModel();
		/** @type {SDBP.admin.planning.monetary.TocTextBlockBrowseViewOTO} */
		d = data.data;

		vm.set(
			SDBP.modelGen.admin.planning.monetary.TocTextBlockBrowseViewOTOModel.metadata.tocTextBlockExportListPermissionLevel.name,
			d.tocTextBlockExportListPermissionLevel
		);
		vm.set(
			SDBP.modelGen.admin.planning.monetary.TocTextBlockBrowseViewOTOModel.metadata.tocTextBlockCreationPermissionLevel.name,
			d.tocTextBlockCreationPermissionLevel
		);
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			id = vm.get('selectedRecord.tocTextBlockId');

		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openTextBlockDetail(id);
		}
	},

	onBtnNew: function () {
		SDBP.MainTabPanel.openTextBlockDetail(null, BC.utils.BehaviorUtils.modes.create);
	}
});