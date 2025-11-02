/**
 * Haendler detail tab view model
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 * @abstract
 */
Ext.define('HDSM.view.haendler.detail.HaendlerDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmHaendlerDetailTabViewModel',

	requires: [
		'HDSM.i18n'
	],

	formulas: {
		title: {
			bind: '{headerDetailData}',
			get: function (data) {
				if (data !== null) {
					return HDSM.i18n.text.HANDLER + ' ' + data.haendlerNummer;
				}
				return null;
			}
		},
		haendler: {
			bind: '{headerDetailData}',
			get: function (data) {
				if (data !== null) {
					return (data.haendlerNummer ? data.haendlerNummer : '') + ' / ' + (data.haendlerName ? data.haendlerName : '');
				}
				return null;
			}
		},
		haendlerGrp: {
			bind: '{headerDetailData}',
			get: function (data) {
				if (data !== null) {
					return (data.hauptHaendlerNummer ? data.hauptHaendlerNummer : '') + ' / ' + (data.hauptHaendlerName ? data.hauptHaendlerName : '');
				}
				return null;
			}
		},
		hauptPoolingHdlHidden: {
			bind: '{headerDetailData}',
			get: function (data) {
				return !(data.hauptPoolingHaendlerNummer && data.hauptPoolingHaendlerName);

			}
		},
		hauptPoolingHaendler: {
			bind: '{headerDetailData}',
			get: function (data) {
				if (data.hauptPoolingHaendlerNummer && data.hauptPoolingHaendlerName) {
					return (data.hauptPoolingHaendlerNummer ? data.hauptPoolingHaendlerNummer : '') + ' / ' + (data.hauptPoolingHaendlerName ? data.hauptPoolingHaendlerName : '');
				}
				return '';
			}
		}
	},

	data: {
		/** @type {HDSM.haendler.HaendlerDetailHeaderOTO} */
		headerDetailData: {},
		tabPermissions: undefined
	}
});
