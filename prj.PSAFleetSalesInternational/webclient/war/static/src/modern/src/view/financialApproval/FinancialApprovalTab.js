/**
 * Financial Approval Tab
 *
 * @author bretislav.kindl
 * @since 07.08.2022
 */
Ext.define('PSAFS.view.financialApproval.FinancialApprovalTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsFinancialApprovalTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.financialApproval.FinancialApprovalTabController'
	],

	controller: 'psafsFinancialApprovalTabController',

	title: PSAFS.i18n.text.view.financialApproval.FinancialApprovalTab.TITLE,

	listeners: {
		initialize: 'onRefresh'
	}

});