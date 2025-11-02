/**
 * Fbc-Vfw planer scheduler data
 *
 * @author Jakub Moravec
 * @since 19-Oct-21
 */

Ext.define('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerSchedulerData', {
	extend: 'HDSM.view.planer.detail.PlanerSchedulerData',

	requires: [
		'BC.utils.DateUtils',
		'HDSM.i18n',
		'HDSM.utils.SchedulerHelper'
	],

	colorMapper: {
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_GREEN.name]: {
			getDescription: function (res, event, schedulerIndex) {
				// we show different tooltip texts for events in uebersicht and model set tabs
				if (schedulerIndex === 0 || res.isRichtlinie) {
					return HDSM.i18n.text.fbcVfwPlaner.tip.summary.lightgreen.TEXT;
				} else {
					return HDSM.i18n.text.vfwPlaner.tip.lightgreen.TEXT;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name]: {
			getDescription: function (res, event, schedulerIndex) {
				// we show different tooltip texts for events in uebersicht and model set tabs
				if (schedulerIndex === 0 || res.isRichtlinie) {
					if (res.isStichtagsmessung) {
						/** @type {HDSM.planer.detail.PlanerStichtagmessungEventOTO} */
						const eventData = event;
						return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.ERFULLT;
					} else {
						return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_ERFULLT;
					}
				} else {
					return HDSM.i18n.text.GULTIGER_FBC_VORFUHRWAGEN;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name]: {
			getDescription: function (res, event, schedulerIndex) {
				// we show different tooltip texts for events in uebersicht and model set tabs
				if (schedulerIndex === 0 || res.isRichtlinie) {
					return HDSM.i18n.text.FBC_VORFUHRWAGENS_RICHTLINIE_ERFULLT_WEGEN_KARENZZEITEN
				} else {
					return HDSM.i18n.text.KARENZZEIT_ZUM_ERSETZEN_EINES_FBC_VORFUHRWAGEN;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name]: {
			bgCls: 'planer-event-red',
			getDescription: function (res, event) {
				if (res.isStichtagsmessung) {
					/** @type {HDSM.planer.detail.PlanerStichtagmessungEventOTO} */
					const eventData = event;

					return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.NICHT_EINGEHALTEN;
				} else {
					return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_NICHT_EINGEHALTEN;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_RED.name]: {
			getDescription: function () {
				return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_VORAUSSICHTLICH_NICHT_ERFUELLT;
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.WHITE.name]: {
			getDescription: function () {
				return HDSM.i18n.text.KEINE_FBC_VORFUEHRWAGEN_MESSUNG;
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name]: {
			bgCls: 'planer-event-orange',
			getDescription: function (res, event, schedulerIndex) {
				// we show different tooltip texts for events in uebersicht and model set tabs
				if (schedulerIndex === 0 || res.isRichtlinie) {
					if (res.isStichtagsmessung) {
						/** @type {HDSM.planer.detail.PlanerStichtagmessungEventOTO} */
						const eventData = event;
						return HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.ERFULLT_WEGEN_EINER_AUSNAHMEGENEHMIGUNG;
					} else {
						return HDSM.i18n.text.FBC_VORFUHRWAGENRICHTLINIE_ERFULLT_WEGEN_AUSNAHMEGENEHMIGUNGEN;
					}
				} else {
					/** @type {HDSM.planer.detail.PlanerAusnahmegenehmigungResourceOTO} */
					const resData = res;
					return HDSM.i18n.text.AUSNAHMEGENEHMIGUNG + ` ${resData.idAusnahmegenehmigung}<br />` + HDSM.i18n.text.ERFASST_DURCH + ` ${resData.benutzerName} ` + HDSM.i18n.text.AM + ` ${BC.utils.DateUtils.formatDate(resData.date, HDSM.utils.SchedulerHelper.displayDateFormat)}`;
				}
			}
		}
	},

});
