/**
 * Financial Approval Detail
 *
 * @author bretislav.kindl
 * @since 17.05.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.FinancialApprovalDetail', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalDetail',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.field.Confidential',
		'PSAFS.component.plugin.MarketMandantLogoPlugin',
		'PSAFS.component.plugin.OriginTypeLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel',
		'PSAFS.view.finance.approval.detail.FinancialApprovalDetailController',
		'PSAFS.view.finance.approval.detail.FinancialApprovalDetailModel',
		'PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationSubTab',
		'PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTab',
		'PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestSubTab'
	],

	/**
	 * @event datachanged
	 */

	viewModel: {
		type: 'psafsFinancialApprovalDetailModel'
	},

	controller: 'psafsFinancialApprovalDetailController',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	title: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.TITLE,


	bbar: [
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{financialApprovalRecord.' + PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.financialApprovalDeletionPermissionLevel.name + '}',
			}
		}),
		'->',
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'financialApprovalRecord',
			scrollable: true,
			plugins: [
				{
					ptype: 'psafsMarketMandantLogoPlugin',
					bindToRecordName: 'financialApprovalRecord'
				},
				{
					ptype: 'psafsOriginTypeLogoPlugin',
					bindToRecordName: 'financialApprovalRecord'
				}
			],
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			height: 130,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
			},
			items: [
				{
					flex: 2,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 140,
						labelStyle: 'line-height: 14px;',
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.CUSTOMERCODE,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.customerCode,
							fieldStyle: 'font-weight: bold;',
							labelStyle: 'font-weight: bold;',
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.CUSTOMERLEGALNAME,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.customerLegalName,
							renderer: 'customerLegalNameRenderer',
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.ZIPANDCITY,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.zipAndCity,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.CUSTOMERNATIONALIDENT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.customerNationalIdent,
							tooltip: true
						},
						{
							xtype: 'psafsConfidentialField',
							bind: {
								hidden: '{!financialApprovalRecord.confidential}'
							}
						},
					]
				},
				{
					flex: 2,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 140,
						labelStyle: 'line-height: 14px;',
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.PROFITABILITYSTUDYCODE,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.profitabilityStudyCode,
							renderer: 'profitabilityStudyCodeRenderer',
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.PROTOCOL_REQUEST_CODE,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.protocolRequestCode,
							renderer: 'protocolRequestCodeRenderer',
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.PROTOCOLCODE,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.protocolCode,
							renderer: 'protocolCodeRenderer',
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.PROFITABILITYSTUDYCREATEDAT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.profitabilityStudyCreatedAt,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.RESPONSIBLEUSERNAME,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.responsibleUserName,
							tooltip: true
						},
						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.STATE,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							height: 18,
							padding: '0 0 8 0',
							bind: {
								hidden: '{stateModificationVisibility}'
							},
							hidden: true,
							items: [
								{
									xtype: 'bcDisplayField',
									hideEmptyLabel: true,
									metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.state,
									fieldStyle: 'font-weight: bold;',
								},
								{
									xtype: 'bcDisplayField',
									metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.cancellationReason,
									hideEmptyLabel: true,
									renderer: 'cancellationReasonRenderer',
								}
							]
						},

						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.view.financialApproval.detail.FinancialApprovalDetail.header.STATE,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							height: 28,
							padding: '0 0 8 0',
							bind: {
								hidden: '{!stateModificationVisibility}'
							},
							hidden: true,
							items: [
								{
									xtype: 'button',
									reference: 'statusButton',
									cls: 'lastGroupApproved',
									formLine: true,
									bind: {
										text: '{stateButtonText}',
										tooltip: '{stateButtonText}',
									},
									handler: 'stateButtonClick'
								},
								{
									xtype: 'bcDisplayField',
									metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.cancellationReason,
									hideEmptyLabel: true,
									renderer: 'cancellationReasonRenderer',
								}
							]
						},
					]
				},
				{
					flex: 2,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 220,
						labelStyle: 'line-height: 14px;',
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.financialApproval.detail.FinancialApprovalDetail.header.CUSTOMERCATEGORYNAME,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.customerCategoryName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.financialApproval.detail.FinancialApprovalDetail.header.CARUTILIZATIONTYPE,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.carUtilizationType,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.financialApproval.detail.FinancialApprovalDetail.header.APPROVALTYPENAME,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.financialApprovalTypeName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.financialApproval.detail.FinancialApprovalDetail.header.FINANCIALAPPROVALAUTHORIZATIONRULENAMES,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.financialApprovalAuthorizationRuleNames,
							tooltip: true
						}
					]
				},
				{
					width: 320,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 130,
						labelStyle: 'line-height: 14px;',
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedDateColumn.TEXT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.changedAt,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedByUserColumn.TEXT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.changedByUserName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdDateColumn.TEXT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.createdAt,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdByUserColumn.TEXT,
							metadata: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.createdByUserName,
							tooltip: true
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			flex: 1,
			height: 300,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			defaultActiveTabPermissionName: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.viewFinancialApprovalBaseDataPermissionLevel.name,
			tabItems: [
				{
					xtype: 'psafsFinancialApprovalBaseDataSubTab',
					tabPermissionName: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.viewFinancialApprovalBaseDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsFinancialApprovalAuthorizationSubTab',
					tabPermissionName: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.viewFinancialApprovalAuthorizationListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsFinancialApprovalRequestSubTab',
					tabPermissionName: PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.viewFinancialApprovalRequestListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{financialApprovalRecord}'
			},
			listeners: {
				activetabmodechange: 'onActiveSubTabModeChange'
			}
		}
	]
}, function (Class) {
	BC.utils.LinkUtils.registerNamedLink(PSAFS.EnumMetadata.system.ViewType.constants.FINANCIAL_APPROVAL_DETAIL.name, function (idFA) {
		PSAFS.MainTabPanel.openTab({
			xtype: Class.xtype,
			viewModel: {
				data: {
					financialApprovalId: idFA
				}
			}
		});
	})
});