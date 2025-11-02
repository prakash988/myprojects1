/**
 * AnfrageAnlass browse tab view model
 *
 * @author jakub.moravec
 * @since 02.04.2019
 */
Ext.define('HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageAnlassBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.store.KeyValueStore',
		'HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel',
		'HDSM.modelGen.common.CommonString4ComboOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readAnfrageAnlassBrowse.json',
			model: HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel,
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},
		anfrageTypStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readAnfrageTypCombo.json',
			model: HDSM.modelGen.common.CommonString4ComboOTOModel,
			addEmptyValue: true
		},
	},

	data: {
		gridConfigCode: 'DEFAULT',
		currentRecord: null
	}
});