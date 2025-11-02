/**
 * Promote Action Statistics Portlet ViewModel
 *
 * @author petr.darbujan
 * @since 04.04.2023
 */
Ext.define('SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionStatisticsPortletViewModel',

	stores: {},

	data: {
		/** @type {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTO | null} data */
		portletData: null
	}
});