/**
 * Financial Approval Request Sub Tab
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsFinancialApprovalRequestSubTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowse',
		'PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestSubTabController'
	],

	controller: 'psafsFinancialApprovalRequestSubTabController',

	title: PSAFS.i18n.text.view.financialApproval.detail.subTabs.financialApprovalRequest.FinancialApprovalRequestSubTab.TITLE,

	viewModel: {
		data: {
			gridConfig: {
				gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalRequestGridViewType.constants.DEFAULT.name
			}
		}
	},

	items: [
		{
			xtype: 'psafsFinancialApprovalRequestBrowse',
			reference: 'financialApprovalRequestBrowse'
		}
    ]
});