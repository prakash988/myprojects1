/**
 * Financial Approval Request Type - Dialog - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalRequestTypeDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialog.TITLE
					: PSAFS.i18n.text.view.admin.financialApproval.requestType.dialog.FinancialApprovalRequestTypeDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		},
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		requestTypeId: null,                             //it is required when the dialogMode is "view" or "edit"

		//private ------------------------------------------------------------------------------------
		requestTypeDetail: null
	}
});