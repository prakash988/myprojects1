/**
 * Financial Approval Document Type - Dialog - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalDocumentTypeDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialog.TITLE
					: PSAFS.i18n.text.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		},
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		documentTypeId: null,                             //it is required when the dialogMode is "view" or "edit"

		//private ------------------------------------------------------------------------------------
		documentTypeDetail: null
	}
});