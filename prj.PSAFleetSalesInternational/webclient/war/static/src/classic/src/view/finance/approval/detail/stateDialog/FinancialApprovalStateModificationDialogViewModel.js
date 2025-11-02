/**
 * Financial Approval State Modification Dialog View Model
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalStateModificationDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
	],

	stores: {
		stateStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableFinancialApprovalStateList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					financialApprovalId: '{financialApprovalId}'
				}
			}
		}
	},
	data: {
		stateRecord: null
	}
});