/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyOverview.TrophyOverviewWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscTrophyOverviewWidgetViewModel',

	requires: [
		'SDSC.i18n'
	],

	stores: {},

	formulas: {

		widgetTitle: {
			bind: '{year}',
			get: function (year) {
				return Ext.String.format(SDSC.i18n.text.TROPHAEN__0_, year);
			}
		}

	},


	data: {
		year: null
	}
});
