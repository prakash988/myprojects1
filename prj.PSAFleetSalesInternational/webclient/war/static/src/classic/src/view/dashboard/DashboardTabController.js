/**
 * Dashboard TabController
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('PSAFS.view.dashboard.DashboardTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsDashboardTabController',

	requires: [
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	onRender: function () {
		this.fillDashboard();
	},

	fillDashboard: function () {
		var v = this.getView(),
			portletLayout = BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.portletLayout.name],
			dashboard = this.lookupReference('dashboard'),
			part;

		v.setLoading(true);

		dashboard.removeAll();

		for (var i = 0, cols = portletLayout.length; i < cols; i++) {
			var portletColumn = portletLayout[i];

			if (Ext.isArray(portletColumn)) {

				for (var j = 0, rows = portletColumn.length; j < rows; j++) {
					part = dashboard.getPart(portletColumn[j]['portletType']);

					if (Ext.isEmpty(part)) {
						if (Ext.isGecko || Ext.isWebKit) {
							console.log('Dashboard: Missing definition for part: ' + portletColumn[j]['portletType']);
						}
					}
					else {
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
		var portlets = this.getView().query('dashboard-panel'),
			i = portlets && portlets.length || 0;
		while (i--) {
			portlets[i].getController().onRefresh();
		}
	}
});