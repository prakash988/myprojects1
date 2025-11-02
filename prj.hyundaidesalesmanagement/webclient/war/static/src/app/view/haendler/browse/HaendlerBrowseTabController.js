/**
 * Haendler browse tab controller
 *
 * @author jakub.moravec
 * @since 20.07.2020
 */
Ext.define('HDSM.view.haendler.browse.HaendlerBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmHaendlerBrowseTabController',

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

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');
		if (store) {
			store.reload();
		}
	}
});