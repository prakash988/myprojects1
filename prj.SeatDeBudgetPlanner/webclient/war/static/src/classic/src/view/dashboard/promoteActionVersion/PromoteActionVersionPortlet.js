/**
 * Version Overview Portlet
 *
 * @author Vivek.gn
 * @since 09-06-2020
 */
Ext.define('SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpPromoteActionVersionPortlet',

	xtype: 'sdbpPromoteActionVersionPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel',
		'SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortletController',
		'SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],

	viewTemplate: {
		title: SDBP.i18n.text.view.dashboard.promoteActionVersion.PromoteActionVersionPortlet.TITLE,
		controller: 'sdbpPromoteActionVersionPortletController',
		viewModel: { type: 'sdbpPromoteActionVersionPortletViewModel' },
		portletButtonConfig: {
			iconCls: 'sdbp-dashboard-promoteactionversion-button',
			handler: 'onImageButtonClick'
		},

		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'versionOverviewPortletData',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 220,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},

				items: [
					{
						cls: 'right-aligned-displayField',
						fieldLabel: SDBP.i18n.text.view.dashboard.promoteActionVersion.PromoteActionVersionPortlet.MY_OPENED_PROMOTE_ACTIONS_LABEL,
						defaultBindProperty: null
					},
					{
						fieldLabel: SDBP.i18n.text.BUDGETPLAUNG,
						metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.budgetPendingApprovalCount,
						renderer: 'linkRenderer',
						margin: '0 0 0 20'

					},
					{
						fieldLabel: SDBP.i18n.text.AKTIONSBEDINGUNGEN,
						metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.tocPendingApprovalCount,
						renderer: 'linkRenderer',
						margin: '0 0 0 20'
					},
					{
						cls: 'right-aligned-displayField',
						fieldLabel: SDBP.i18n.text.OFFENE_FREIGABEN,
						defaultBindProperty: null,
						margin: '16 0 0 0'
					},
					{
						fieldLabel: SDBP.i18n.text.BUDGETPLAUNG,
						metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.budgetPendingApprovalTotalCount,
						renderer: 'linkRenderer',
						margin: '0 0 0 20'
					},
					{
						fieldLabel: SDBP.i18n.text.AKTIONSBEDINGUNGEN,
						metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.tocPendingApprovalTotalCount,
						renderer: 'linkRenderer',
						margin: '0 0 0 20'
					}
					// {
					// 	bind: { value: '{completeVersionOverviewName}' },
					// 	defaultBindProperty: null,
					// 	style: 'text-align: left;',
					// 	renderer: 'linkRenderer',
					//
					// }
				]
			}
		]
	}
});