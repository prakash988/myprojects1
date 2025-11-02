/**
 * Kam District BrowseTab ViewModel
 *
 * @author priyanka.khatawate
 * @since 04-02-2021
 */
Ext.define('PSAFS.view.admin.kamDistrict.KamDistrictBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsKamDistrictBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.admin.kamdistrict.KamDistrictItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'kamDistrict/readKamDistrictBrowseView.json',
			model: 'PSAFS.modelGen.admin.kamdistrict.KamDistrictItemOTOModel',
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

		kamDistrictMarketStore:{
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'kamDistrict/readAvailableMarketNameList.json'
		},

		kamDistrictResponsibleUserStore:{
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'kamDistrict/getAvailableResponsibleUserList.json',
			proxy:{
				extraParams:{
					marketId: '{marketId}',
					query: null
				}
			}
		},
		includedZipCodeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},
		excludedZipCodeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},
	},

	data: {
		selectedRecord: null,
		kamDistrictDetailDialogMode: undefined,
		kamDistrictCreationPermissionLevel: null
	}
});