/**
 * SalesAnalysis BrowseTab ViewModel
 *
 * @author Marek Svoboda
 * @since 2021-03-04
 */
Ext.define('PSAFS.view.sales.SalesAnalysisBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSalesAnalysisBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'PSAFS.modelGen.sales.SalesAnalysisItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'sales/readSalesAnalysisBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.sales.SalesAnalysisItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				/*extraParams: {
					mandantContext: '{mandantContext}'
				},*/
				actionMethods: {
					create: 'POST',
					read: 'POST',
					update: 'POST',
					destroy: 'POST'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		marketNameStore: {
			type: 'bcKeyValueStore',
			url: 'sales/readAvailableFilterMarketNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		/*salesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readAvailableFilterSalesAreaNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true,
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}*/
	},

	data: {
		selectedRecord: null,
		salesAnalysisListExportPermissionLevel: null,
		selectedSalesDataUpdatePermissionLevel: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.SalesAnalysisGridViewType.constants.DEFAULT.name
	}
});