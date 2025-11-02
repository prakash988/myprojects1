/**
 * Financial Approval Tooltip Dialog Model
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalTooltipDialogModel',

	requires: [
		'BC.data.Store',
		'BC.model.LocalizedEnumModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	stores: {
		availableFinancialApprovalFieldTypeStore: {
			type: 'bcStore',
			url: 'admin/financialApproval/tooltip/readAvailableFinancialApprovalFieldTypeList.json',
			tContext: '{tContext}',
			model: 'BC.model.LocalizedEnumModel',
			proxy: {
				extraParams: {
					financialApprovalTooltipId: '{financialApprovalTooltipId}'
				}
			}
		},
	},

	formulas: {
		title: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return PSAFS.i18n.text.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		}
	},

	data: {
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		financialApprovalTooltipId: null
	}
});