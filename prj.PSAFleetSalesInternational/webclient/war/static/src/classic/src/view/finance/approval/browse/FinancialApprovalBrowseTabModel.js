/**
 * Financial Approval Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 13.05.2022
 */
Ext.define('PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalBrowseTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'PSAFS.modelGen.finance.approval.FinancialApprovalItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'finance/financialApprovalBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.finance.approval.FinancialApprovalItemOTOModel',
			proxy: {
				extraParams: {
					financialApprovalAuthorizationGroupId: '{financialApprovalAuthorizationGroupId}',
					protocolId: '{protocolId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		},
		clientComboStore: {
			type: 'bcStore',
			url: 'finance/readCustomerForNewBonus.json'
		},
		availableFilterFinancialApprovalAuthorizationGroupStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableFilterFinancialApprovalGroupList.json',
			tContext: '{tContext}'
		}
	},


	data: {
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalGridViewType.constants.DEFAULT.name
		},
		selectedClient: null,
		selectedRecord: null,
		simplifiedCustomerCreationPermissionLevel: 'HIDDEN',
		financialApprovalCreationPermissionLevel: 'HIDDEN',
		financialApprovalReportGenerationPermissionLevel: 'HIDDEN',
		financialApprovalAuthorizationGroupId: null,
		protocolId: null
	}
});