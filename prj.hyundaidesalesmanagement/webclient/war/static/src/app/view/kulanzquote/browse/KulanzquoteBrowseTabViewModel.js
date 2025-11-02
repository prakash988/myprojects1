/**
 * Kulanzquote browse tab view model
 */
Ext.define('HDSM.view.kulanzquote.browse.KulanzquoteBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmKulanzquoteBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'Ext.data.proxy.Memory'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'HDSM.modelGen.anfrage.KulanzquoteBrowseViewItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'anfrage/readKulanzquoteBrowse.json',
			model: HDSM.modelGen.anfrage.KulanzquoteBrowseViewItemOTOModel,
			proxy: {
				extraParams: {
					jahr: '{selectedYear}'
				},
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
			url: 'anfrage/readBrowseDealers.json'
		},

		jahrComboStore: {
			type: 'bcPrimitiveValueStore',
			addEmptyValue: false,
			tContext: '{tContext}',
			url: 'anfrage/readKulanzQuoteJahrCombo.json'
		}
	},

	data: {
		gridConfigCode: 'DEFAULT',
		selectedYear: new Date().getFullYear(),
		currentRecord: null
	}
});