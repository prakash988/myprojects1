/**
 * Planning Parameter TabController
 *
 * @author petr.darbujan
 * @since 17.05.2021
 */
Ext.define('SDBP.view.admin.parameter.PlanningParameterTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPlanningParameterTabController',

	requires: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/planning/readPlanningParameterManagementDetail.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.PlanningParameterManagementOTO} data */
				const tabData = result.data;

				if (result.success && tabData) {
					vm.set('tabData', tabData);
					vm.set('viewPlanningParametersStatistics', tabData.viewPlanningParametersStatistics)
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onShowPlanningParameterStatistics: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			dialog = v.getPlanningParameterStatisticsDialog();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/planning/readPlanningParametersStatistics.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.PlanningParametersStatisticsOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('statisticsData', data);
					dialog.show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	/**
	 * @param {Ext.Component} component
	 */
	onRender: function (component) {
		this.onRefresh();
	}
});