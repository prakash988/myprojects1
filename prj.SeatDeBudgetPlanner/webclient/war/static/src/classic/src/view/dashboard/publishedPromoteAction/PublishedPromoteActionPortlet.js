/**
 * Published Promote Action Portlet
 *
 * @author ilja.meleskevic
 * @since 17/10/2023
 */
Ext.define('SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet', {
	extend: 'VWG.component.dashboard.Portlet',
	alias: 'part.sdbpPublishedPromoteActionPortlet',

	xtype: 'sdbpPublishedPromoteActionPortlet',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PublishedPromoteActionOverviewOTOModel',
		'SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortletController',
		'SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortletViewModel',
		'VWG.component.dashboard.PortletDataContainer'
	],

	viewTemplate: {
		title: SDBP.i18n.text.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet.TITLE,

		controller: 'sdbpPublishedPromoteActionPortletController',
		viewModel: { type: 'sdbpPublishedPromoteActionPortletViewModel' },

		portletButtonConfig: {
			iconCls: 'sdbp-dashboard-publishedPromoteAction-button',
			handler: 'onImageButtonClick'
		},
		listeners: {
			refresh: 'onRefresh'
		},
		items: [
			{
				xtype: 'vwgPortletDataContainer',
				bindToRecord: 'publishedPromoteActionPortletData',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 100,
					style: 'text-align: right;',
					labelStyle: 'text-align: left;'
				},

				items: [
					{
						cls: 'right-aligned-displayField',
						fieldLabel: SDBP.i18n.text.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet.LABEL,
						labelWidth: 250,
						defaultBindProperty: null,
						margin: '0 0 20 0'
					},
					{
						xtype: 'bcDateField',
						fieldLabel: SDBP.i18n.text.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet.field.PUBLISHEDSINCE,
						metadata: SDBP.modelGen.planning.monetary.action.PublishedPromoteActionOverviewOTOModel.metadata.publishedSince,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						listeners: {
							change: 'onDateFieldChange'
						}
					},
					{
						xtype: 'bcDateField',
						fieldLabel: SDBP.i18n.text.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet.field.PUBLISHEDUNTIL,
						metadata: SDBP.modelGen.planning.monetary.action.PublishedPromoteActionOverviewOTOModel.metadata.publishedUntil,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						bind: {
							minValue: '{publishedPromoteActionPortletData.publishedSince}'
						},
						listeners: {
							change: 'onDateFieldChange'
						},
						margin: '0 0 20 0',
					},

					{
						fieldLabel: SDBP.i18n.text.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortlet.fieldLabel.PROMOTEACTIONCOUNT,
						metadata: SDBP.modelGen.planning.monetary.action.PublishedPromoteActionOverviewOTOModel.metadata.promoteActionCount,
						renderer: 'linkRenderer',
						margin: '0 0 20 0'
					}
				]
			}
		]
	}

});