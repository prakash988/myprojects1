/**
 * Financial Approval Request Detail Dialog Model
 *
 * @author bretislav.kindl
 * @since 08.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalRequestDetailDialogModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerKeyValueOTOModel'
	],

	stores: {
		availableFinancialApprovalRequestTypeStore: {
			type: 'bcStore',
			url: 'finance/readAvailableFinancialApprovalRequestTypeList.json',
			model: 'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
			tContext: '{tContext}'
		},
		financialApprovalAuthorizationGroupListStore: {
			type: 'bcStore',
			url: 'finance/readAvailableFinancialApprovalGroupList.json',
			tContext: '{tContext}',
			autoLoad: true,
			proxy: {
				extraParams: {
					financialApprovalId: '{financialApprovalId}'
				}
			}
		}
	},

	formulas: {
		newMessageDataModeBehaviour: function (get) {
			var financialApprovalRequestMessageCreationPermissionLevel = get('financialApprovalRequestDialogData.financialApprovalRequestMessageCreationPermissionLevel');

			if (BC.utils.BehaviorUtils.isEnabled(financialApprovalRequestMessageCreationPermissionLevel)) {
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
			}
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		}
	},

	data: {
		financialApprovalRequestDialogData: {},
		availableFinancialApprovalRequestTypeSelect: null,
		newMessageData: {},
		financialApprovalRequestId: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});