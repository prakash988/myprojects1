/**
 * Benefit Browse Tab ViewModel
 *
 * @author Vivek.gn
 * @since 27-05-2021
 */
Ext.define('PSAFS.view.admin.benefit.BenefitBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBenefitBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'PSAFS.modelGen.admin.benefit.BenefitItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/readBenefitBrowseView.json',
			model: 'PSAFS.modelGen.admin.benefit.BenefitItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		},

		benefitMarketStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableMarketNameList.json'
		}
	},

	data: {
		selectedRecord: null,
		benefitDetailDialogMode: null,
		benefitCreationPermissionLevel: null,
		benefitDetailData: null
	}
});