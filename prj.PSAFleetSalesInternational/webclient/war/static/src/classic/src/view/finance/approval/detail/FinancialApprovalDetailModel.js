/**
 * Financial Approval Detail Model
 *
 * @author bretislav.kindl
 * @since 17.05.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.FinancialApprovalDetailModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalDetailModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel',
	],

	stores: {},

	formulas: {
		stateButtonText: {
			bind: '{financialApprovalRecord.' + PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.state.name + '}',
			get: function (value) {
				if (value && value.hasOwnProperty('text')) {
					return value.text;
				} else {
					return '';
				}
			}
		},

		stateModificationVisibility: {
			bind: '{financialApprovalRecord.' + PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.financialApprovalStateModificationPermissionLevel.name + '}',
			get: function (value) {
				return (BC.utils.BehaviorUtils.isEnabled(value));
			}
		},
	},

	data: {
		financialApprovalId: null,
		tabMode: BC.utils.BehaviorUtils.modes.view,
		financialApprovalRecord: null,
		customerId: null,
		protocolId: null,
		protocolRequestId: null,
		profitabilityStudyId: null
	}
});