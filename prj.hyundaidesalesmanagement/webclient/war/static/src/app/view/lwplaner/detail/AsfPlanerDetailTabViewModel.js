/**
 * Asf planer detail tab view model
 *
 * @author Ladislav Solana
 * @since 07-Mar-19
 */

Ext.define('HDSM.view.lwplaner.detail.AsfPlanerDetailTabViewModel', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTabViewModel',
	alias: 'viewmodel.hdsmAsfPlanerDetailTabViewModel',

	requires: [
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	data: {
		eventColors: {
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name,
				value: '#008000',
				headerColumn: 1,
				text: HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_ERFULLT
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name,
				value: '#808080',
				headerColumn: 1,
				text: HDSM.i18n.text.KARENZZEIT_ZUM_ERSETZEN_DES_AUSSTELLUNGSFAHRZEUG

			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name,
				value: '#FFA500',
				headerColumn: 2,
				text: HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_DURCH_AUSNAHMEGENEHMIGUNG_ERFULLT

			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name,
				value: '#FF0000',
				headerColumn: 2,
				text: HDSM.i18n.text.AUSSTELLUNGSFAHRZEUG_RICHTLINIE_NICHT_ERFULLT
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_RED.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_RED.name,
				value: '#E88E88',
				headerColumn: 0
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_GREEN.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.LIGHT_GREEN.name,
				value: '#90EE90',
				headerColumn: 0
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.WHITE.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.WHITE.name,
				value: '#FFFFFF',
				headerColumn: 0
			}
		}
	}
});
