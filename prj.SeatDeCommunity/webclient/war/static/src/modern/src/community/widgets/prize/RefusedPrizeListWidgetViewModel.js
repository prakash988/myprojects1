/**
 * RefusedPrizeList Widget ViewModel
 *
 * @author User
 * @since 10-05-2019
 */
Ext.define('SDSC.community.widgets.prize.RefusedPrizeListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscRefusedPrizeListWidgetViewModel',

	requires: [
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'SDSC.modelGen.prize.RefusedPrizeItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	data: {
		year: null,
		selectedRecord: null,
		refusedPrizeListExportPermissionLevel: null
	},
	stores: {
		refusedPrizeListStore: {
			type: 'InfiniteStore',
			url: 'prize/readRefusedPrizeBrowseView.json',
			model: 'SDSC.modelGen.prize.RefusedPrizeItemOTOModel',
			proxy: {
				extraParams: {
					year: '{year}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onRefusedPrizeListResponseData'
			}
		}
	}
});