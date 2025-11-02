/**
 * Fbc-Vfw planer detail tab view model
 *
 * @author Jakub Moravec
 * @since 19-Oct-21
 */
Ext.define('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailTabViewModel', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTabViewModel',
	alias: 'viewmodel.hdsmFbcVfwPlanerDetailTabViewModel',

	requires: [
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	data: {
		eventColors: {
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name,
				value: '#008000',
				text: HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_ERFULLT,
				headerColumn: 1
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.GREY.name,
				value: '#808080',
				headerColumn: 1,
				text: HDSM.i18n.text.KARENZZEIT_ZUM_ERSETZEN_DES_FBC_VFW,

			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name,
				value: '#FFA500',
				headerColumn: 2,
				text: HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_DURCH_AUSNAHMEGENEHMIGUNG_ERFULLT,
			},
			[HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name]: {
				color: HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name,
				value: '#FF0000',
				headerColumn: 2,
				text: HDSM.i18n.text.FBC_VORFUHRWAGEN_RICHTLINIE_NICHT_ERFULLT,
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
