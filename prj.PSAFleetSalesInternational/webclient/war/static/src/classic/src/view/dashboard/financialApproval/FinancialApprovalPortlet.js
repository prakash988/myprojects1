/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 05.04.2023
 */
Ext.define('PSAFS.view.dashboard.financialApproval.FinancialApprovalPortlet', {
	extend: 'PSAFS.component.dashboard.Portlet',
	alias: 'part.psafsFinancialApprovalPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'PSAFS.modelGen.finance.approval.FinancialApprovalOverviewOTOModel',
		'PSAFS.view.dashboard.financialApproval.FinancialApprovalPortletController',
		'PSAFS.view.dashboard.financialApproval.FinancialApprovalPortletViewModel'
	],

	viewTemplate: {
		title: PSAFS.i18n.text.dashboard.FinancialApprovalPortlet.FinancialApprovalPortlet.TITLE,
		controller: /*  */ 'psafsFinancialApprovalPortletController',
		viewModel: { type: 'psafsFinancialApprovalPortletViewModel' },

		collapsible: false,
		width: 420,
		height: 250,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-financialApprovalPortlet-image',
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
				bindToRecord: 'financialApprovalOverviewData',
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
						padding: '0 0 5px 0',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.dashboard.financialApproval.FinancialApprovalPortlet.label.FINANCIALAPPROVALAUTHORIZATIONGROUP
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
								metadata: PSAFS.modelGen.finance.approval.FinancialApprovalOverviewOTOModel.metadata.authorizationGroup,
								bind: {
									store: '{authorizationGroupStore}'
								},
								listeners: {
									select: 'onAuthorizationGroupSelect'
								}
							}
						]
					},
					{
						xtype: 'panel',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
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
								fieldLabel: '- ' + PSAFS.i18n.text.dashboard.financialApproval.FinancialApprovalPortlet.label.PENDINGAUTHORIZATIONS,
								metadata: PSAFS.modelGen.finance.approval.FinancialApprovalOverviewOTOModel.metadata.pendingAuthorizations,
							}
						]
					}
				]
			}]
	}

});