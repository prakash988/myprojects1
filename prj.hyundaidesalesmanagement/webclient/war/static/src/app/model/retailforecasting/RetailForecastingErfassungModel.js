/**
 * Retail-Forecasting Erfassung model
 *
 * @author roman.klimes
 * @since 11.05.2020
 */
Ext.define('HDSM.model.retailforecasting.RetailForecastingErfassungModel', {
	// extend: 'HDSM.modelGen.retailforecast.ForecastItemOTOModel',
	extend: 'Ext.data.Model',

	requires: [
		'HDSM.EnumMetadata'
	],

	fields: BC.utils.RecordUtils.convertFieldsToRecord({

		children: { dataType: 'BCiForecastItemOTO[]', name: 'children' },
		distriktZiel: { dataType: 'Integer', name: 'distriktZiel' },
		expanded: { dataType: 'Boolean', name: 'expanded' },
		forecastWertNodeTyp: { dataType: 'BCnForecastWertNodeTyp', name: 'forecastWertNodeTyp' },
		haendlerIst: { dataType: 'Long', name: 'haendlerIst' },
		haendlerZiel: { dataType: 'Integer', name: 'haendlerZiel' },
		idItem: { dataType: 'Long', name: 'idItem' },
		idRFStichtagDistrikt: { dataType: 'Long', name: 'idRFStichtagDistrikt' },
		leaf: { dataType: 'Boolean', name: 'leaf' },
		modellSetWertValues: { dataType: 'Map', name: 'modellSetWertValues' },
		name: { dataType: 'String', name: 'name' },
		status: { dataType: 'BCnRFStichtagDistriktStatus', name: 'status' },
		total: { dataType: 'Integer', name: 'total' },
		totalFCVorig: { dataType: 'Integer', name: 'totalFCVorig' },
		anteilKanaleFCVorig: { dataType: 'Integer', name: 'anteilKanaleFCVorig' },
		veraenderungFCVorigVsFCAktuell: { dataType: 'Integer', name: 'veraenderungFCVorigVsFCAktuell' },

		anteilKanale: {
			dataType: 'Integer', name: 'anteilKanale', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.total ? 100 : null;
					case levels.VERTRIEB_KANAL.name:
						return data.parentTotal ? 100 * data.total / data.parentTotal : null;
					default:
						return null;
				}
			}
		},
		zielErreichungDistriktZiel: {
			dataType: 'Double', name: 'zielErreichungDistriktZiel', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.distriktZiel ? 100 * data.total / data.distriktZiel : null;
					default:
						return null;
				}
			}
		},
		diffDistriktZiel: {
			dataType: 'Integer', name: 'diffDistriktZiel', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.distriktZiel ? data.total - data.distriktZiel : null;
					default:
						return null;
				}
			}
		},
		zielErreichung: {
			dataType: 'Double', name: 'zielErreichung', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.haendlerZiel ? 100 * data.total / data.haendlerZiel : null;
					default:
						return null;
				}
			}
		},
		diffHaendlerZiel: {
			dataType: 'Integer', name: 'diffHaendlerZiel', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.haendlerZiel ? data.total - data.haendlerZiel : null;
					default:
						return null;
				}
			}
		},
		zielErreichung80Perc: {
			dataType: 'Double', name: 'zielErreichung80Perc', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.diffHaendlerZiel80Perc ? 100 * data.total / Math.ceil(data.haendlerZiel * 0.8) : null;
					default:
						return null;
				}
			}
		},
		diffHaendlerZiel80Perc: {
			dataType: 'Integer', name: 'diffHaendlerZiel80Perc', calculate: function (data) {
				const levels = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants;

				switch (data.forecastWertNodeTyp) {
					case levels.DISTRIKT.name:
					case levels.HAENDLER.name:
						return data.haendlerZiel ? data.total - Math.ceil(data.haendlerZiel * 0.8) : null;
					default:
						return null;
				}
			}
		}
	}).concat({ name: 'parentTotal', type: 'int', defaultValue: null, allowNull: true, persist: false })
});