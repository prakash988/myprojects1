/**
 * Financial Approval Tooltip Browse Tab
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalTooltipBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTOModel',
		'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipItemOTOModel',
		'PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTabController',
		'PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTabModel'
	],


	viewModel: {
		type: 'psafsFinancialApprovalTooltipBrowseTabModel'
	},

	controller: 'psafsFinancialApprovalTooltipBrowseTabController',

	title: PSAFS.i18n.text.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalTooltipGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTOModel.metadata.financialApprovalTooltipListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTOModel.metadata.financialApprovalTooltipCreationPermissionLevel.name + '}'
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
			columns: function () {
				const metaData = PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab.columns.FINANCIALAPPROVALFIELDTYPE,
						tooltip: PSAFS.i18n.text.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab.columns.financialApprovalFieldType.TOOLTIP,
						metadata: metaData.financialApprovalFieldType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab.columns.TOOLTIP,
						tooltip: PSAFS.i18n.text.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab.columns.tooltip.TOOLTIP,
						metadata: metaData.tooltip,
						cellTooltip: true,
						flex: 1
					}),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
				]
			}  //columns end
		}  // browseGrid end
	]
});