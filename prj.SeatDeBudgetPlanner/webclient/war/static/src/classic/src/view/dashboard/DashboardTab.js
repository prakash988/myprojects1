/**
 * Dashboard
 *
 * @author Vivek.gn
 * @since 09-06-2020
 */
Ext.define('SDBP.view.dashboard.DashboardTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpDashboardTab',

	requires: [
		'BC.component.dashboard.Dashboard',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.view.dashboard.DashboardTabController'
	],

	uses: [
		'SDBP.view.dashboard.analysis.AnalysisPortlet',
		'SDBP.view.dashboard.baselineBudget.BaselineBudgetPortlet',
		'SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet',
		'SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet',
		'SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortlet',
		'SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet',
		'SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet'

	],

	controller: /*  */ 'sdbpDashboardTabController',

	title: SDBP.i18n.text.HOME1,
	listeners: {
		render: 'onRender'
	},
	layout: 'fit',
	bodyPadding: '0 0 0 7',

	items: [
		{
			xtype: 'bcDashboard',
			reference: 'dashboard',
			maxColumns: 3,
			useAbsoluteColumnWidths: false,
			border: false,
			parts: function () {
				const portletTypes = SDBP.EnumMetadata.session.PortletType.constants,
					parts = {};

				parts[portletTypes.PROMOTE_ACTION_VERSION.name] = { xtype: 'sdbpPromoteActionVersionPortlet' };
				parts[portletTypes.BUDGET_ANALYSIS.name] = { xtype: 'sdbpAnalysisPortlet' };
				parts[portletTypes.BASELINE_BUDGET.name] = { xtype: 'sdbpBaselineBudgetPortlet' };
				parts[portletTypes.POTENTIAL_VOLUME_PLAN.name] = { xtype: 'sdbpPotentialVolumePlanPortlet' };
				parts[portletTypes.PROMOTE_ACTION_STATISTICS.name] = { xtype: 'sdbpPromoteActionStatisticsPortlet' };
				parts[portletTypes.PUBLISHED_PROMOTE_ACTION.name] = { xtype: 'sdbpPublishedPromoteActionPortlet' }


				return parts;
			}
		}
	]
});
