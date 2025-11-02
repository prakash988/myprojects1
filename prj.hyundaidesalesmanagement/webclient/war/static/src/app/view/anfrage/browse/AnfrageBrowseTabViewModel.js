/**
 * Anfrage browse tab view model
 */
Ext.define('HDSM.view.anfrage.browse.AnfrageBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.data.Store',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel',
		'HDSM.modelGen.common.CommonString4ComboOTOModel'
	],

	stores: {
		anfrageStore: {
			type: 'bcGridStore',
			url: 'anfrage/readAnfrageBrowse.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel',
			proxy: {
				extraParams: {
					gridConfigCode: '{gridConfigCode}',
					filteringEntity: '{filteringEntity}',
					filterValue: '{filterValue}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},
		anfragetypFilterStore: {
			type: 'bcStore',
			url: 'anfrageanlass/readAnfrageTypCombo.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		zustaendigFilterStore: {
			type: 'bcStore',
			url: 'anfrage/readZustaendigFilterCombo.json',
			model: 'HDSM.modelGen.common.CommonString4ComboOTOModel',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		erstelltVonFilterStore: {
			type: 'bcStore',
			url: 'anfrage/readErstelltVonFilterCombo.json',
			model: 'HDSM.modelGen.common.CommonString4ComboOTOModel',
			tContext: '{tContext}',
			addEmptyValue: true
		}
	},

	formulas: {},

	data: {
		selectedRecord: null,
		filterValue: null,
		filteringEntity: null,
		gridConfigCode: HDSM.EnumMetadata.grid.AnfrageGridViewType.constants.DEFAULT.name
	}
});