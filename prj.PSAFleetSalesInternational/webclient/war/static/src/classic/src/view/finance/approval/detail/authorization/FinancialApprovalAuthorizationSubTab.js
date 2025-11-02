/**
 * Financial Approval Request Sub Tab
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsFinancialApprovalAuthorizationSubTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowse',
		'PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationSubTabController'
	],

	controller: 'psafsFinancialApprovalAuthorizationSubTabController',

	title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationSubTab.TITLE,

	viewModel: {
		data: {
			gridConfig: {
				gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalAuthorizationGridViewType.constants.DEFAULT.name
			}
		}
	},

	items: [
		{
			xtype: 'psafsFinancialApprovalAuthorizationBrowse',
			reference: 'financialApprovalAuthorizationBrowse'
		}
	]
});