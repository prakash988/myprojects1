/**
 * Car Model Browse Grid ViewModel
 *
 * @author ilja.meleskevic
 * @since 7/12/2023
 */
Ext.define('SDBP.view.carModelSet.browse.CarModelSetBrowseGridViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarModelSetBrowseGridViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'SDBP.modelGen.admin.car.CarModelSetItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'carmodel/readCarModelSetBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.car.CarModelSetItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData',
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {
		selectedRecord: null
	}
});
