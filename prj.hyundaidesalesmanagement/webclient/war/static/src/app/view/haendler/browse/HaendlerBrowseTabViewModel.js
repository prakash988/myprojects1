/**
 * Haendler browse tab view model
 *
 * @author jakub.moravec
 * @since 02.04.2019
 */
Ext.define('HDSM.view.haendler.browse.HaendlerBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmHaendlerBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'HDSM.modelGen.haendler.HaendlerBrowseViewItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'haendler/readHaendlerBrowse.json',
			model: HDSM.modelGen.haendler.HaendlerBrowseViewItemOTOModel,
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},
		dealersStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'haendler/readBrowseDealers.json'
		}
	},

	data: {
		gridConfigCode: 'DEFAULT',
		currentRecord: null
	}
});