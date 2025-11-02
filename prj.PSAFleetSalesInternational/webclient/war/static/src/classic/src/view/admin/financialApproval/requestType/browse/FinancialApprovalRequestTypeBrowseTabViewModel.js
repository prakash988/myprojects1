/**
 * Financial Approval Request Type - BrowseTab - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.requestType.browse.FinancialApprovalRequestTypeBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalRequestTypeBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/financialApproval/requestType/readRequestTypeBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.finance.request.FinancialApprovalRequestTypeItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		financialApprovalRequestTypeListExportPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		financialApprovalRequestTypeCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN
	}
});