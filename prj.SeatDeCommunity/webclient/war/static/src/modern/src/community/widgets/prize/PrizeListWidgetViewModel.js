/**
 * PrizeList Widget ViewModel
 *
 * @author priyanka.khatawate
 * @since 27-05-2019
 */

Ext.define('SDSC.community.widgets.prize.PrizeListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscPrizeListWidgetViewModel',

	requires: [
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'SDSC.i18n',
		'SDSC.modelGen.prize.PrizeItemOTOModel',
		'SDSC.store.InfiniteStore'
	],


	data: {
		year: null,
		active: null,
		salesmanSelection: null,
		selectedRecord: null,
		prizeListExportPermissionLevel: null,
		prizeImportPermissionLevel: null,
		prizeModificationPermissionLevel: null,
		/* Active grid filters */
		filterYear: null,
		filterActive: null,
		filterSalesmanId: null
	},
	stores: {
		prizeListStore: {
			type: 'InfiniteStore',
			url: 'prize/readPrizeBrowseView.json',
			model: 'SDSC.modelGen.prize.PrizeItemOTOModel',
			proxy: {
				extraParams: {
					year: '{filterYear}',
					active: '{filterActive}',
					salesmanId: '{filterSalesmanId}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onPrizeListResponseData'
			}
		},
		activeFilterStore: {
			type: 'bcStore',
			model: 'BC.model.KeyValueModel',
			proxy: {
				type: 'memory'
			},
			data: [
				{ id: true, text: SDSC.i18n.text.KEY103 },
				{ id: false, text: SDSC.i18n.text.KEY192 },
				{ id: null, text: SDSC.i18n.text.ALLE }
			]
		},
		salesmanStore: {
			type: 'bcKeyValueStore',
			url: 'competition/readAvailableSalesmanList.json'
		}
	}
});