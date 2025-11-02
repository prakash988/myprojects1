/**
 * Retail Forecasting Portlet controller
 *
 * @author rulda
 * @since cca 1-Jan-2021
 */

Ext.define('HDSM.view.dashboard.RetailForecastingPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmRetailForecastingPortletViewModel',

	requires: [
		'BC.data.Store',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
	],

	stores: {
		stichtageStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/getAlleStichtage.json'
		},
		geoTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/getGeoTypeList.json',
		},
		regionStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/getRegionList.json',
		},
		distriktStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/distriktForStichtagList.json',
			listeners: {
				beforeload: function (store, operation, options) {
					return store.proxy.extraParams.aIdStichtag != null;
				}
			},
			proxy: {
				extraParams: {
					aIdStichtag: '{combos.currentStichtageId}',
				}
			}
		},
		chartStore: {
			type: 'bcStore',
			proxy: 'memory',
			listeners: {
				datachanged: 'onChartDataChanged'
			}
		}
	},

	formulas: {
		// currentStichtageId: {
		// 	bind: '{combos.currentStichtage}',
		// 	get: (currentStichtage) => {
		// 		return currentStichtage != null ? (currentStichtage.idStichtag || currentStichtage.data.idStichtag) : null;
		// 	}
		// },

		// currentStichtage: {
		// 	bind: '{combos.currentStichtage}',
		// 	get: (currentStichtage) => {
		// 		return currentStichtage != null ? (currentStichtage.data || currentStichtage) : null;
		// 	}
		// },

		nachLabelText: {
			bind: '{combos.currentGeoType}',
			get: (currentGeoType) => {
				if (currentGeoType != null) {
					switch (currentGeoType.id) {
						case 'REGION':
							return HDSM.i18n.text.NACH_REGION;
						case 'DISTRIKT':
							return HDSM.i18n.text.NACH_DISTRIKT;
					}
				}
				return HDSM.i18n.text.NACH_HAENDLERNETZ;
			}
		},

		// benutzerRetailForecastingRecht: function (/*get*/) {
		// 	return BC.Benutzer.rights.BCnRetailForecastVertriebKanalRecht;
		// },

		chartMaximumMinimum: {
			bind: '{chartData}',
			get: (chartData) => {
				let currentMaximum = 0;
				// 16% of the screen reserved for the label
				const labelReserve = .16;
				if (Array.isArray(chartData)) {
					for (const item of chartData) {
						currentMaximum = Math.max(currentMaximum, Math.max(item.forecast , item.ziel));
					}
				}

				// Calculating reserve for the label on right side of graph
				if (currentMaximum > 0) {
					currentMaximum = Math.ceil(currentMaximum / (1 - labelReserve));
				}

				return currentMaximum;
			}
		},
		chartHeight: {
			bind: {
				chartData: '{chartData}',
				combos: '{combos}'
			},
			get: (data) => {
				if (Array.isArray(data.chartData)) {
					const defaultHeight = 230,
						chartLength = data.chartData.length;

					if (data.combos.currentGeoType.id === 'HAENDLERNETZ_GESAMT') {
						return defaultHeight;
					}

					if (chartLength === 0) {
						return 0;
					}

					return Math.max(defaultHeight, chartLength * 16 + 50);
				}
			}
		}
	},

	data: {
		//currentStichtageId: null,
		combos: {
			currentStichtage: null,
			currentStichtageId: null,
			currentGeoType: null,
			currentRegion: null,
			currentDistrict: null,
			currentDistrictId: null
		},
		preselectedYear: null,
		lastParams: null,
		nachLabelText: null,
		hideControls: true,
		firstRender: true
	}
});
