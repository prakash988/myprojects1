/**
 * Vb Monitor browse tab controller
 *
 * @author vladislav.kostka
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.browse.VbMonitorBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmVbMonitorBrowseTabController',

	requires: [
		'HDSM.modelGen.vbmonitor.VbMonitorBrowseOTOModel'
	],

	onOpenDetail: function () {
		const me = this;
		const currentRecord = me.getViewModel().get('currentRecord');
		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					idHaendler: currentRecord.getId()
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.vbmonitor.VbMonitorBrowseOTOModel.metadata;
		/** @type {HDSM.vbmonitor.VbMonitorBrowseOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.vbMonitorListExportPermissionLevel.name, d.vbMonitorListExportPermissionLevel);
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');
		if (store) {
			store.reload();
		}
	}
});