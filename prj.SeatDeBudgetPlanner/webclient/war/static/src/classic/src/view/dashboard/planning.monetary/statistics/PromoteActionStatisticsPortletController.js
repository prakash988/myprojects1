/**
 * Promote Action Statistics Portlet Controller
 *
 * @author petr.darbujan
 * @since 04.04.2023
 */
Ext.define('SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortletController', {
	extend: 'VWG.component.dashboard.PortletController',
	alias: 'controller.sdbpPromoteActionStatisticsPortletController',

	uses: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteActionStatistics/readPromoteActionStatisticsOverview.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTO} data */
					const data = result.data;
					if (result.success && data) {
						vm.set('portletData', data);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	}
});