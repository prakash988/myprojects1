/**
 * MainTabPanel
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('HDSM.view.main.MainTabPanel', {
		extend: 'BC.view.tab.TabPanel',
		alias: 'widget.hdsmMainTabPanel',

		requires: [
			'BC.plugin.RefreshManagerPlugin',
			'HDSM.view.dashboard.DashboardTab'
		],

		flex: 1,

		cls: 'navigation',

		tabBarHeaderPosition: undefined,   //seems to be working better than settings from BC.view.tab.TabPanel

		plugins: [{
			ptype: 'bcRefreshManagerPlugin',
			xtypeDependencyMap: {
				hdsmAnfrageDetailTab: ['hdsmAnfrageBrowseTab'],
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

		items: [
			{
				xtype: 'hdsmDashboardTab'
			}
		],

		getUI: function () {
			return 'navigation-hyundai';
		},

		openTab: function (tabConfig, dontSetActive) {
			const UI = this.getUI();
			HDSM.view.main.MainTabPanel.setUI(UI);
			HDSM.view.main.MainTabPanel.getTabBar().setUI(UI);
			return this.callParent(arguments);
		},

		listeners: {
			render: function () {
				const UI = this.getUI();
				HDSM.view.main.MainTabPanel.getTabBar().setUI(UI);
			}
		}
	},

	function () {
		HDSM.MainTabPanel = this;
	}
);