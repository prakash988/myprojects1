/**
 * Retail-Forecasting - Übersicht tab view model
 *
 * @author roman.klimes
 * @since 11.11.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingUebersichtTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmRetailForecastingUebersichtTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'HDSM.model.retailforecasting.RetailForecastingUebersichtModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
		'HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel'
	],

	stores: {
		uebersichtStore: {
			type: 'tree',
			root: {
				visible: false
			},
			proxy: {
				type: 'memory'
			},
			model: 'HDSM.model.retailforecasting.RetailForecastingUebersichtModel'
		},
		yearStore: {
			type: 'bcPrimitiveValueStore',
			url: 'retailforecasting/readStichtagYears4Combo.json',
			tContext: '{tContext}'
		},
		monatStichtagStore: {
			type: 'bcKeyValueStore',
			url: 'retailforecasting/readStichtagForYear4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			proxy: {
				extraParams: {
					jahr: '{filterData.' + HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year.name + '}'
				}
			}
		}
	},

	data: {
		filterData: undefined,
		modellSetList: undefined,
		modellSetColumnId: undefined,
		filterAnwendenDisabled: true
	}
});