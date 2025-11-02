/**
 * Protocol Request Responsibility Portlet
 *
 * @author priyanka.khatawate
 * @since 04-03-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortlet', {
	extend: 'PSAFS.component.dashboard.Portlet',
	alias: 'part.psafsProtocolRequestResponsibilityOverviewPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel',
		'PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortletController',
		'PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortletViewModel'
	],


	viewTemplate: {
		title: PSAFS.i18n.text.OPEN_REQUESTS_BY_RESPONSIBILITY,
		controller: /*  */ 'psafsProtocolRequestResponsibilityOverviewPortletController',
		viewModel: { type: 'psafsProtocolRequestResponsibilityOverviewPortletViewModel' },

		collapsible: false,
		width: 420,
		height: 250,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-protocolRequestResponsibility-image',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onPortletClick'
		},
		listeners: {
			refresh: 'onRefresh'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				bindToRecord: 'protocolRequestResponsibilityOverviewData',
				defaults: {
					xtype: 'bcDisplayField',
					cls: 'right-aligned-displayField margin-top-2'
				},
				bodyPadding: '10 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'hbox'
						},
						padding: '0 0 5px 0',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.RESPONSIBLE,
							},
							{
								xtype: 'bcKeyValueCombo',
								width: 164,
								padding: '0 0 0 5px',
								minChars: 3,
								allowBlank: false,
								forceSelection: true,
								editable: true,
								hideTrigger: true,
								queryParam: 'query',
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel.metadata.responsibleUser,
								bind: {
									store: '{responsibleUserStore}'
								},
								listeners: {
									select: 'onResponsibleUserSelect'
								}
							},
						]
					},
					{
						xtype: 'panel',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: PSAFS.i18n.text.REQUESTS_OPEN_SINCE,
						defaults: {
							xtype: 'bcDisplayField',
							cls: 'right-aligned-displayField',
							labelSeparator: '',
							renderer: 'linkRenderer',
							labelWidth: 200,
							width: 276,
							height: 18
						},
						items: [
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.ONEDAYOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel.metadata.oneDayOldProtocolRequests,
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.TWODAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel.metadata.twoDaysOldProtocolRequests
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.THREEDAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel.metadata.threeDaysOldProtocolRequests
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.MOREDAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestResponsibilityOverviewOTOModel.metadata.moreDaysOldProtocolRequests
							}
						]
					}
				]
			}
		]
	}
});
