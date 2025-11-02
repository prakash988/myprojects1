/**
 * Car Model Browse Grid ViewModel
 *
 * @author ilja.meleskevic
 * @since 7/12/2023
 */
Ext.define('SDBP.view.carModel.browse.CarModelBrowseGridViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarModelBrowseGridViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'SDBP.modelGen.admin.car.CarModelItemOTOModel',
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'carmodel/readCarModelBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.car.CarModelItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData',
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		availableCarBrandListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'carmodel/getAvailableCarBrandList.json',
			model: 'BC.model.KeyValueModel',
			addEmptyValue: true
		},
	},

	data: {
		selectedRecord: null
	}
});
