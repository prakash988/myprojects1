/**
 * Protocol Request Overview Portlet
 *
 * @author priyanka.khatawate
 * @since 25-02-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortlet', {
	extend: 'PSAFS.component.dashboard.Portlet',
	alias: 'part.psafsProtocolRequestOverviewPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel',
		'PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel',
		'PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortletController',
		'PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortletViewModel'
	],


	viewTemplate: {
		title: PSAFS.i18n.text.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortlet.TITLE,
		controller: /*  */ 'psafsProtocolRequestOverviewPortletController',
		viewModel: { type: 'psafsProtocolRequestOverviewPortletViewModel' },

		collapsible: false,
		width: 420,
		height: 250,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-protocolRequestOverview-image',
			handler: 'onPortletButtonClick',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0'

		},
		listeners: {
			refresh: 'onRefresh'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				bindToRecord: 'protocolRequestOverviewData',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				bodyPadding: '10 0',
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'hbox'
						},
						padding: '0 0 2px 0',
						items: [
							{
								xtype: 'bcKeyValueCombo',
								metadata: [PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.ownerAssignmentFilter,
									PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel.metadata.filterType],
								width: 120,
								minChars: 3,
								editable: true,
								allowBlank: false,
								forceSelection: true,
								bind: {
									store: '{filterTypeStore}'
								},
								listeners: {
									select: 'onFilterTypeSelect'
								}
							},
							{
								xtype: 'bcKeyValueCombo',
								metadata: [PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.ownerAssignmentFilter,
									PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel.metadata.ownerUser],
								permissionLevel: [PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.ownerAssignmentFilter,
									PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel.metadata.ownerUserFiledPermissionLevel],
								width: 150,
								padding: '0 0 0 5px',
								minChars: 3,
								allowBlank: false,
								forceSelection: true,
								editable: true,
								hideTrigger: true,
								queryCaching: false,
								queryParam: 'query',
								bind: {
									store: '{ownerUserStore}'
								},
								listeners: {
									select: 'onOwnerSelect'
								}
							},
							{
								xtype: 'bcKeyValueCombo',
								metadata: [PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.ownerAssignmentFilter,
									PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel.metadata.ownerArea],
								permissionLevel: [PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.ownerAssignmentFilter,
									PSAFS.modelGen.system.OwnerAssignmentFilterOTOModel.metadata.ownerAreaFieldPermissionLevel],
								width: 150,
								padding: '0 0 0 5px',
								allowBlank: false,
								forceSelection: true,
								editable: true,
								minChars: 2,
								hideTrigger: true,
								queryParam: 'query',
								queryCaching: false,
								bind: {
									store: '{ownerAreaStore}'
								},
								listeners: {
									select: 'onOwnerSelect'
								}
							},
						]
					},
					{
						xtype: 'panel',
						reference: 'statusPanel',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: PSAFS.i18n.text.protocolRequestOverviewPortlet.STATUSCONTAINER_TITLE,
						defaults: {
							xtype: 'bcDisplayField',
							cls: 'right-aligned-displayField',
							labelSeparator: '',
							renderer: 'linkRenderer',
							labelWidth: 200,
							width: 276,
							height: 18
						}
					},
					{
						xtype: 'panel',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: PSAFS.i18n.text.protocolRequestOverviewPortlet.OPENSINCECONTAINER_TITLE,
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
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.oneDayOldProtocolRequests,
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.TWODAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.twoDaysOldProtocolRequests
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.THREEDAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.threeDaysOldProtocolRequests
							},
							{
								fieldLabel: '- ' + PSAFS.i18n.text.protocolRequestOverviewPortlet.openSinceContainer.MOREDAYSOLDPROTOCOLREQUESTS,
								metadata: PSAFS.modelGen.protocol.request.ProtocolRequestOverviewOTOModel.metadata.moreDaysOldProtocolRequests
							}
						]
					},
				]
			}
		]
	}
});