/**
 * Financial Approval Request Browse Model
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowseModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalAuthorizationBrowseModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel',
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'finance/financialApprovalAuthorizationBrowseView.json',
			model: 'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					financialApprovalId: '{financialApprovalId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		}
	},

	data: {
		//------------------------------------------------------------------------------------------------
		selectedRecord: null,
		approvalWorkflowDialogRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalAuthorizationGridViewType.constants.DEFAULT.name
		}
	}
});