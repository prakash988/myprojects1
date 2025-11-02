/**
 * Financial Approval Tooltip Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalTooltipBrowseTabModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipItemOTOModel',
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/financialApproval/tooltip/readTooltipBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipItemOTOModel',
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
	}
});