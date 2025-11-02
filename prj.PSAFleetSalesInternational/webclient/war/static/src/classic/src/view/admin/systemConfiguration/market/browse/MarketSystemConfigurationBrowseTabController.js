/**
 * Market System Configuration Grid - Controller
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsMarketSystemConfigurationBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTab',
		'PSAFS.view.main.MainTabPanel'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onItemdblclick: function (component, record) {
		this.showDetail(record.getId());
	},

	onDetailClick: function (component) {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	showDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view) {
		const me = this,
			vm = me.getViewModel();

		PSAFS.view.main.MainTabPanel.openTab({
			xtype: 'psafsMarketSystemConfigurationDetailTab',
			viewModel: {
				data: {
					marketId: id,
					dialogMode: mode,
				},
			}
		});
	},
});