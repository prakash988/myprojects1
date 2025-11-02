/**
 * Financial Approval Types
 *
 * @author bretislav.kindl
 * @since 04.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalTypes',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeItemOTOModel',
		'PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTabController',
		'PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTabModel'
	],


	viewModel: { type: 'psafsFinancialApprovalTypesModel' },
	controller: /*  */ 'psafsFinancialApprovalTypesController',

	title: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.TITLE,

	listeners: {
		activate: 'onActivateRefresh'
	},


	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			handler: 'onBtnCreate',
			modeBehavior: null,
			bind: {
				behavior: '{createBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel.metadata.financialApprovalTypeListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.FINANCIALAPPROVALTYPECODE,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.financialApprovalTypeCode.TOOLTIP,
						metadata: metaData.financialApprovalTypeCode
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.FINANCIALAPPROVALTYPENAME,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.FINANCIALAPPROVALTYPENAME,
						metadata: metaData.financialApprovalTypeName
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.MARKETNAME,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							forceSelection: true,
							bind: {
								store: '{marketNameStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.MANDANT,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.MANDANT,
						metadata: metaData.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'financialApprovalType/readAvailableFilterMandantList.json'
						},
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.CUSTOMERCATEGORYNAMES,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.CUSTOMERCATEGORYNAMES,
						metadata: metaData.customerCategoryNames,
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.CARUTILIZATIONTYPE,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.CARUTILIZATIONTYPE,
						metadata: metaData.carUtilizationType,
					}),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.HIGHESTRANKING,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.HIGHESTRANKING,
						metadata: metaData.highestRanking,
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.ISUSED,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.ISUSED,
						metadata: metaData.isUsed,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.FINANCIALAPPROVALSTATE,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalTypes.FinancialApprovalTypes.column.tooltip.FINANCIALAPPROVALSTATE,
						metadata: metaData.financialApprovalTypeState
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});