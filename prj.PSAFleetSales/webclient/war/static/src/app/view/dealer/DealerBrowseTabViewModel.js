/**
 * Dealer BrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.dealer.DealerItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'dealer/readDealerBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.dealer.DealerItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		kamSalesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readSalesAreaNameList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					kamSalesArea: true,
					mandantContext: '{mandantContext}'
				}
			}
		},

		dealerSalesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readSalesAreaNameList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					kamSalesArea: false,
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		dealerListExportPermissionLevel: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.DealerGridViewType.constants.DEFAULT.name
	}
});