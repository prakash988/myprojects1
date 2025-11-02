/**
 * Financial Approval Authorization Rule BrowseTab
 *
 * @author petr.darbujan
 * @since 18.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalAuthorizationRuleBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleItemOTOModel',
		'PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTabController',
		'PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTabViewModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils'
	],


	viewModel: { type: 'psafsFinancialApprovalAuthorizationRuleBrowseTabViewModel' },
	controller: /*  */ 'psafsFinancialApprovalAuthorizationRuleBrowseTabController',

	title: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalAuthorizationRuleGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			enableLocking: true,
			listeners: {
				beforegridreconfigure: 'onBeforeGridReconfigure',
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBrowseViewOTOModel.metadata.financialApprovalAuthorizationRuleListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						bind: {
							behavior: '{btnNewCustomerBehavior}',
							permissionLevel: '{financialApprovalAuthorizationRuleCreationPermissionLevel}'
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
				const m = PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					// getCol({
					// 	text: PSAFS.i18n.text.MARKET,
					// 	tooltip: PSAFS.i18n.text.MARKET,
					// 	metadata: metaData.marketName,
					// 	filter: {
					// 		xtype: 'bcKeyValueCombo',
					// 		bind: {
					// 			store: '{marketNameStore}'
					// 		}
					// 	},
					// 	cellTooltip: true
					// }),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.CUSTOMERCATEGORYNAME,
						metadata: m.customerCategoryName,
						cellTooltip: true,
						filter: {
							xtype: 'bcKeyValueCombo',
							forceSelection: true,
							bind: {
								store: '{financialApprovalCustomerCategoryNameStore}'
							}
						},
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.AUTHORIZATIONRULESTATE,
						metadata: m.authorizationRuleState,
						cellTooltip: true,
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.FINANCINGTYPE,
						metadata: m.financingType,
						cellTooltip: true,
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.AUTHORIZATIONRULETYPE,
						metadata: m.authorizationRuleType,
						cellTooltip: true,
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.AUTHORIZATIONRULENAME,
						metadata: m.authorizationRuleName,
						cellTooltip: true,
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.MARKETCODES,
						metadata: m.marketCodes,
						cellTooltip: true,
						locked: true
					}),
					getCol({
						text: PSAFS.i18n.text.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab.grid.column.DESCRIPTION,
						metadata: m.description,
						cellTooltip: true,
						locked: true
					})
				]
			}  //columns end
		}  // browseGrid end
	],
});