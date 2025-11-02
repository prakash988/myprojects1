/**
 * Potential Volume Plan Portlet
 *
 * @author petr.darbujan
 * @since 26.10.2021
 */
Ext.define('SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpPotentialVolumePlanPortlet',

	xtype: 'sdbpPotentialVolumePlanPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'SDBP.i18n',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel',
		'SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortletController',
		'SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],


	viewTemplate: {
		title: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.TITLE,
		viewModel: { type: 'sdbpPotentialVolumePlanPortletViewModel' },
		controller: /*  */ 'sdbpPotentialVolumePlanPortletController',
		portletButtonConfig: {
			iconCls: 'sdbp-dashboard-potentialVolumePlanOverview-button',
			reference: 'portletButton',
			handler: 'onImageButtonClick'
		},
		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'portletData',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 180,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},
				items: [
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.viewTemplate.TITLE,
						margin: '0 0 10 0',
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.field.TRANSSHIPPOINTDELAYEDARRIVALCARCOUNT,
						metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata.transshipPointDelayedArrivalCarCount,
						renderer: 'linkRenderer',
						margin: '0 0 5 0'
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.field.TRANSSHIPPOINTDELAYEDDEPARTURECARCOUNT,
						metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata.transshipPointDelayedDepartureCarCount,
						renderer: 'linkRenderer',
						margin: '0 0 5 0'
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.field.STOCKDELAYEDARRIVALCARCOUNT,
						metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata.stockDelayedArrivalCarCount,
						renderer: 'linkRenderer',
						margin: '0 0 5 0'
					},
					{
						fieldLabel: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.field.CUSTOMERDELAYEDDELIVERYCARCOUNT,
						metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata.customerDelayedDeliveryCarCount,
						renderer: 'linkRenderer',
						margin: '0 0 5 0'
					},

					{
						value: SDBP.i18n.text.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortlet.OVERVIEW_LINK,
						bind: {
							permissionLevel: '{portletData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata.viewVolumePlanningDataPermissionLevel.name + '}',
						},
						renderer: 'linkPlanningTabRenderer',
						defaultBindProperty: null,
						hidden: true,
						style: 'text-align: left;',
					}
				]
			}
		]
	}
});