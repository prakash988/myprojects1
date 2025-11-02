/**
 * Financial Approval Document Type - BrowseTab
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalDocumentTypeBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel',
		'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeItemOTOModel',
		'PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTabController',
		'PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTabViewModel',
	],


	viewModel: { type: 'psafsFinancialApprovalDocumentTypeBrowseTabViewModel' },
	controller: /*  */ 'psafsFinancialApprovalDocumentTypeBrowseTabController',

	title: PSAFS.i18n.text.view.finance.approval.documentType.browse.FinancialApprovalDocumentTypeBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalDocumentTypeGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel.metadata.financialApprovalDocumentTypeListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						bind: {
							behavior: '{btnNewCustomerBehavior}',
							permissionLevel: '{financialApprovalDocumentTypeCreationPermissionLevel}'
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
					text: PSAFS.i18n.text.view.finance.approval.documentType.browse.FinancialApprovalDocumentTypeBrowseTab.column.FINANCIALAPPROVALDOCUMENTTYPENAME,
					metadata: PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeItemOTOModel.metadata.financialApprovalDocumentTypeName,
					cellTooltip: true
				}),

			]
		}  // browseGrid end
	],
});