/**
 * Lw planer scheduler data
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.AsfPlanerSchedulerData', {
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
					return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_VORAUSSICHTLICH_ERFULLT__WENN_FAHRZEUGE_WEITERHIN_BESTELLT_BZW__NICHT_ZUGELASSEN;
				} else {
					return HDSM.i18n.text.text.lwPlaner.tip.lightgreen.TEXT;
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
						return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.ERFULLT;
					} else {
						return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_ERFULLT;
					}
				} else {
					return HDSM.i18n.text.GULTIGER_AUSSTELLUNGSFAHRZEUG;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name]: {
			getDescription: function (res, event, schedulerIndex) {
				// we show different tooltip texts for events in uebersicht and model set tabs
				if (schedulerIndex === 0 || res.isRichtlinie) {
					return  HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_ERFULLT_WEGEN_KARENZZEITEN
				} else {
					return HDSM.i18n.text.KARENZZEIT_ZUM_ERSETZEN_EINES_AUSSTELLUNGSFAHRZEUGS
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name]: {
			bgCls: 'planer-event-red',
			getDescription: function (res, event) {
				if (res.isStichtagsmessung) {
					/** @type {HDSM.planer.detail.PlanerStichtagmessungEventOTO} */
					const eventData = event;
					return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.NICHT_EINGEHALTEN;
				} else {
					return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_NICHT_EINGEHALTEN;
				}
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_RED.name]: {
			getDescription: function () {
				return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_VORAUSSICHTLICH_NICHT_ERFULLT__WENN_KEINE_NEUEN_FAHRZEUGE_BESTELLT_WERDEN;
			}
		},
		[HDSM.EnumMetadata.planer.PlanerEventColor.constants.WHITE.name]: {
			getDescription: function () {
				return HDSM.i18n.text.KEINE_AUSSTELLUNGSFAHRZEUG_MESSUNG;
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
						return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_WAR_ZUM_STICHTAG + ` ${BC.utils.DateUtils.formatDate(eventData.stichtag, HDSM.utils.SchedulerHelper.displayDateFormat)} ` + HDSM.i18n.text.ERFULLT_WEGEN_EINER_AUSNAHMEGENEHMIGUNG;
					} else {
						return HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_ERFULLT_WEGEN_AUSNAHMEGENEHMIGUNGEN;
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
