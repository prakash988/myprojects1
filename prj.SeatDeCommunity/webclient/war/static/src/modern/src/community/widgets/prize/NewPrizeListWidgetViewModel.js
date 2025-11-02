/**
 * NewPrizeList Widget ViewModel
 *
 * @author vladislav.kostka
 * @since 14. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.NewPrizeListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscNewPrizeListWidgetViewModel',

	requires: [
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'SDSC.store.InfiniteStore',
		'SDSC.modelGen.prize.NewPrizeItemOTOModel'
	],

	stores: {
		newPrizeListStore: {
			type: 'InfiniteStore',
			url: 'prize/readNewPrizeBrowseView.json',
			model: 'SDSC.modelGen.prize.NewPrizeItemOTOModel',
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
				responsedata: 'onNewPrizeBrowseViewResponseData'
			}
		}
	},

	data: {
		newPrizeListExportPermissionLevel: null,
		prizeAcceptanceDecidingPermissionLevel: null,
		selectedRecord: null,
		year: null
	}
});