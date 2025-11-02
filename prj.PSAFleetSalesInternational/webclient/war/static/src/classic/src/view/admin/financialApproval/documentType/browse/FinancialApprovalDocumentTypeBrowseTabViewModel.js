/**
 * Financial Approval Document Type - BrowseTab - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalDocumentTypeBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/financialApproval/documentType/readDocumentTypeBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeItemOTOModel',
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
		financialApprovalDocumentTypeListExportPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		financialApprovalDocumentTypeCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN
	}
});