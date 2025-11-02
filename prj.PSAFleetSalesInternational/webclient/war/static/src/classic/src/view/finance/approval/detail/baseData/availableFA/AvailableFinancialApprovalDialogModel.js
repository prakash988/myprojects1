/**
 * Available Financial Approval Dialog Model
 *
 * @author petr.darbujan
 * @since 28.08.2024
 */
Ext.define('PSAFS.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsAvailableFinancialApprovalDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.finance.approval.AvailableFinancialApprovalItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'finance/readAvailableFinancialApprovalBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.finance.approval.AvailableFinancialApprovalItemOTOModel',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					mandantId: '{mandantId}',
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			// listeners: {
			//     responsedata: 'onGridStoreResponseData'
			// }
		},
	},

	data: {
		// public -------------------------------------------
		customerId: null,
		protocolId: null,
		protocolRequestId: null,
		profitabilityStudyId: null,
		mandantId: null,

		// private----------------------------------------------
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.AvailableFinancialApprovalGridViewType.constants.DEFAULT.name
		},
	}
});