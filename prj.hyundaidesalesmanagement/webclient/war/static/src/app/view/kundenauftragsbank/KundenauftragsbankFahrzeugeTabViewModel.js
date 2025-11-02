Ext.define('HDSM.view.kundenauftragsbank.KundenauftragsbankFahrzeugeTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmKundenauftragsbankFahrzeugeTabViewModel',

	requires: [
		'BC.data.GridStore',
		'HDSM.EnumMetadata',
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.utils.RequestUtils',
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewItemOTOModel',
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel'
	],

	stores: {
		kundenauftragsbankGridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'kundenauftragsbank/readKundenauftragsbankFahrzeugeBrowse.json',
			model: 'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewItemOTOModel',
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: '{filterObj}',
				reader: {
					totalProperty: 'data.' + HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel.metadata.data.name
				}
			}
		}
	},

	formulas: {
		filterObj: {
			bind: {
				gridConfigCode: '{gridConfigCode}',
				filterObj: '{cellData}'
			},
			/**
			 *
			 * @param {HDSM.kundenauftragsbank.KundenauftragsbankFahrzeugeFilterITO} data
			 * @return {HDSM.kundenauftragsbank.KundenauftragsbankFahrzeugeFilterITO}
			 */
			get: function (data) {
				return BC.utils.RequestUtils.encodeRequestParams(data);
			}
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.KundenauftragsbankFahrzeugeGridViewType.constants.DEFAULT.name,
		/** @type {HDSM.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewItemOTO} */
		cellData: undefined
	}
});