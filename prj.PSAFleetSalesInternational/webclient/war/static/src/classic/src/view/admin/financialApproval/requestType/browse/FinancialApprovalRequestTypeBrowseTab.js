/**
 * Financial Approval Request Type - BrowseTab
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.requestType.browse.FinancialApprovalRequestTypeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalRequestTypeBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeBrowseViewOTOModel',
		'PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeItemOTOModel',
		'PSAFS.view.admin.financialApproval.requestType.browse.FinancialApprovalRequestTypeBrowseTabController',
		'PSAFS.view.admin.financialApproval.requestType.browse.FinancialApprovalRequestTypeBrowseTabViewModel',
	],


	viewModel: { type: 'psafsFinancialApprovalRequestTypeBrowseTabViewModel' },
	controller: /*  */ 'psafsFinancialApprovalRequestTypeBrowseTabController',

	title: PSAFS.i18n.text.view.finance.approval.requestType.browse.FinancialApprovalRequestTypeBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalRequestTypeGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeBrowseViewOTOModel.metadata.financialApprovalRequestTypeListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						bind: {
							behavior: '{btnNewCustomerBehavior}',
							permissionLevel: '{financialApprovalRequestTypeCreationPermissionLevel}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onDetailClick',
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true,
			},
			columns: [
				BC.utils.ClassicGridUtils.getColumnByType({
					text: PSAFS.i18n.text.view.finance.approval.requestType.browse.FinancialApprovalRequestTypeBrowseTab.column.FINANCIALAPPROVALREQUESTTYPENAME,
					metadata: PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeItemOTOModel.metadata.financialApprovalRequestTypeName,
					cellTooltip: true
				}),

			]
		}  // browseGrid end
	],
});