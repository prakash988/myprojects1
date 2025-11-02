/**
 * Analysis Portlet
 *
 * @author Vivek.gn
 * @since 19-04-2021
 */
Ext.define('SDBP.view.dashboard.analysis.AnalysisPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpAnalysisPortlet',

	xtype: 'sdbpAnalysisPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'SDBP.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel',
		'SDBP.view.dashboard.analysis.AnalysisPortletController',
		'SDBP.view.dashboard.analysis.AnalysisPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],


	viewTemplate: {
		title: SDBP.i18n.text.ANALYSEN,
		controller: 'sdbpAnalysisPortletController',
		viewModel: { type: 'sdbpAnalysisPortletViewModel' },
		portletButtonConfig: {
			iconCls: 'sdbp-dashboard-analysis-button',
			handler: 'onImageButtonClick'
		},
		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'analysisPortletData',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 180,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},
				items: [
					{
						fieldLabel: SDBP.i18n.text.ANALYSEN,
						defaultBindProperty: null,
						margin: '0 0 20 0'
					},
					{
						fieldLabel: SDBP.i18n.text.MEINE_ANALYSEN,
						metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel.metadata.privateAnalyseCount,
						renderer: 'linkRenderer',
						margin: '0 0 5 0'
					},
					{
						fieldLabel: SDBP.i18n.text.GETEILTE_ANALYSEN,
						metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel.metadata.sharedAnalyseCount,
						renderer: 'linkRenderer',
						margin: '0 0 20 0'
					},
					{
						value: SDBP.i18n.text.ZUR_KOMPLETTUBERSICHT,
						renderer: 'linkRenderer',
						defaultBindProperty: null,
						style: 'text-align: left;',
						margin: '0 0 20 0'
					}
				]
			}
		]
	}
});