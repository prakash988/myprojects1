/**
 * Baseline Budget Portlet
 *
 * @author Vivek.gn
 * @since 20-04-2021
 */
Ext.define('SDBP.view.dashboard.baselineBudget.BaselineBudgetPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpBaselineBudgetPortlet',

	xtype: 'sdbpBaselineBudgetPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'SDBP.i18n',
		'SDBP.modelGen.budget.baseline.BaselineBudgetOverviewOTOModel',
		'SDBP.view.dashboard.baselineBudget.BaselineBudgetPortletController',
		'SDBP.view.dashboard.baselineBudget.BaselineBudgetPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],

	viewTemplate: {
		title: SDBP.i18n.text.VERWALTUNG_BUDGETRAHMEN,
		controller: 'sdbpBaselineBudgetPortletController',
		viewModel: { type: 'sdbpBaselineBudgetPortletViewModel' },
		portletButtonConfig: {
			iconCls: 'sdbp-dashboard-baselineBudget-button',
			handler: 'onImageButtonClick'
		},
		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'baselineBudgetPortletData',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 200,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},
				items: [
					{
						fieldLabel: SDBP.i18n.text.BUDGETRAHMEN,
						metadata: SDBP.modelGen.budget.baseline.BaselineBudgetOverviewOTOModel.metadata.totalCount,
						renderer: 'linkRenderer',
						margin: '0 0 20 0'
					},
					{
						fieldLabel: SDBP.i18n.text.FIXES_MARKETINGBUDGET,
						metadata: SDBP.modelGen.budget.baseline.BaselineBudgetOverviewOTOModel.metadata.fixedMarketingBudgetCount,
						margin: '0 0 5 0'
					},
					{
						fieldLabel: SDBP.i18n.text.VARIABLES_MARKETINGBUDGET1,
						metadata: SDBP.modelGen.budget.baseline.BaselineBudgetOverviewOTOModel.metadata.variableMarketingBudgetCount,
						renderer: 'linkRenderer',
						margin: '0 0 20 0'
					},
					{
						bind: { value: '{completeOverviewName}' },
						defaultBindProperty: null,
						renderer: 'linkRenderer',
						style: 'text-align: left;',
						margin: '0 0 20 0'
					}
				]
			}
		]
	}
});