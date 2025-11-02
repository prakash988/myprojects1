/**
 * Promote Action Statistics Portlet
 *
 * @author petr.darbujan
 * @since 04.04.2023
 */
Ext.define('SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpPromoteActionStatisticsPortlet',

	xtype: 'sdbpPromoteActionStatisticsPortlet',

	requires: [
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTOModel',
		'SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsOverviewGroupItem',
		'SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortletController',
		'SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],

	viewTemplate: {
		title: SDBP.i18n.text.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet.TITLE,
		viewModel: { type: 'sdbpPromoteActionStatisticsPortletViewModel' },
		controller: /*  */ 'sdbpPromoteActionStatisticsPortletController',
		portletButtonConfig: {
			hidden: true
		},
		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'portletData',
				width: 418,
				defaults: {
					xtype: 'sdbpPromoteActionStatisticsOverviewGroupItem',
					labelWidth: 295,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},
				items: [
					{
						xtype: 'component',
						html: '<div style="display: inline-block;width:12px;height:12px;background-color:red;border-radius: 100%;border:2px solid #888;"></div>&nbsp;/&nbsp;<div style="display:inline-block;width:40px;"><div style="display:inline-block;width:12px;height:12px;background-color:yellow;border-radius:100%;border:2px solid #888;"></div></div>',
						margin: '0 0 4 0'
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet.item.OVERDRAFTAMOUNT,
						metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTOModel.metadata.overdraftAmount
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet.item.UNDERDRAFTAMOUNT,
						metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTOModel.metadata.underdraftAmount,
						margin: '0 0 20 0'
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet.item.OVERDRAFTVOLUME,
						metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTOModel.metadata.overdraftVolume
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsPortlet.item.UNDERDRAFTVOLUME,
						metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsOverviewOTOModel.metadata.underdraftVolume
					}
				]
			}
		]
	}
});