/**
 * MainTabPanel
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('PSAFS.view.main.MainTabPanel', {
		extend: 'BC.view.tab.TabPanel',
		alias: 'widget.psafsMainTabPanel',

		requires: [
			'BC.plugin.RefreshManagerPlugin',
			'PSAFS.utils.MandantUtils',
			'PSAFS.view.dashboard.DashboardTab'
		],

		flex: 1,

		tabBarHeaderPosition: undefined,   //seems to be working better than settings from BC.view.tab.TabPanel

		plugins: [{
			ptype: 'bcRefreshManagerPlugin',
			xtypeDependencyMap: {
				psafsContactDetailTab: 'psafsContactBrowseTab',
				psafsCustomerDetailTab: ['psafsCustomerBrowseTab', 'psafsContractBrowseTab', 'psafsCustomerCarBonusBrowseTab', 'psafsContactBrowseTab'],
				psafsDealerDetailTab: ['psafsDealerBrowseTab', 'psafsContactBrowseTab'],
				psafsCustomerSelectionDetailTab: 'psafsCustomerSelectionBrowseTab',
				psafsCarModelSetDetailTab: 'psafsCarModelSetBrowseTab',
				psafsCarModelDetailTab: 'psafsCarModelBrowseTab'
			},
			eventDependencyMap: {
				datachanged: 'refresh'
			}
		}],

		header: {
			height: 0,
			title: {
				hidden: true,
				flex: 0
			}
		},

		singleton: true,

		getMandantUI: function () {
			return PSAFS.utils.MandantUtils.getMandantUI('navigation-', BC.userContext);
		},

		/**
		 * Opens a tab in this tab panel and makes it active.
		 *
		 * @param {Object/String} tabConfig - Config of the tab to be opened. If a string is passed, it is taken as an xtype.
		 * @param {Boolean} [dontSetActive=false] - `true` to skip activating the newly opened tab
		 */
		openTab: function (tabConfig, dontSetActive) {
			var mandantUI = this.getMandantUI('navigation-', BC.User.mandant.id);

			PSAFS.view.main.MainTabPanel.setUI(mandantUI);
			PSAFS.view.main.MainTabPanel.getTabBar().setUI(mandantUI);

			return this.callParent(arguments);
		},

		items: [
			{
				xtype: 'psafsDashboardTab'
			}
		],

		listeners: {
			render: function () {
				var mandantUI = this.getMandantUI();
				PSAFS.view.main.MainTabPanel.getTabBar().setUI(mandantUI);
			}
		}
	},

	function () {
		PSAFS.MainTabPanel = this;
	}
);