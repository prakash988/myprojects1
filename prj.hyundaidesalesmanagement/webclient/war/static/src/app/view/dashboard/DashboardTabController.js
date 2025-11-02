/**
 * Dashboard TabController
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('HDSM.view.dashboard.DashboardTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmDashboardTabController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.StringUtils'
	],

	onRender: function () {
		this.fillDashboard();

		// pps

		// HDSM.view.main.MainTabPanel.openTab({
		// 	viewModel: {
		// 		data: {
		// 			idAnfrage: 61,
		// 			//defaultActiveTabPermissionName: 'FREIGABE_SUBTAB'
		// 		}
		// 	},
		// 	xtype: 'hdsmAnfrageDetailTab',
		// });
	},

	fillDashboard: function () {
		const v = this.getView();
		/** @type {HDSM.session.BenutzerSessionInfoOTO} */
		const benutzer = BC.Benutzer;
		const portletLayout = benutzer.portletLayout;
		const dashboard = this.lookupReference('dashboard');
		let part;

		v.setLoading(true);

		dashboard.removeAll();

		for (let i = 0, cols = portletLayout.length; i < cols; i++) {
			const portletColumn = portletLayout[i];

			if (Ext.isArray(portletColumn)) {

				for (let j = 0, rows = portletColumn.length; j < rows; j++) {
					part = dashboard.getPart(portletColumn[j]['portletType']);

					if (Ext.isEmpty(part)) {
						if (Ext.isGecko || Ext.isWebKit) {
							console.log('Dashboard: Missing definition for part: ' + portletColumn[j]['portletType']);
						}
					} else {
						dashboard.addNew(portletColumn[j]['portletType'], i);
					}
				}
			}
		}

		dashboard.updateLayout();
		v.setLoading(false);

		this.onRefresh();
	},

	onRefresh: function () {
		const portlets = this.getView().query('dashboard-panel'),
			  me = this,
			  vm = me.getViewModel();
		let i = portlets && portlets.length || 0;
		while (i--) {
			portlets[i].getController().onRefresh();
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'system/readHomeNachricht.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					if (data && data.processId) {
						BC.utils.MessageUtils.showMsgBox({
							title: HDSM.i18n.text.NACHRICHT,
							msg: BC.utils.StringUtils.replaceAll(data.processId, '\\n', '<br/>'),
							type: BC.utils.MessageUtils.types.INFO
						});
					}
				}
			})
			.done();
	}
});
