/**
 * Fbc-Vfw Planer Portlet
 *
 * @author Jakub Moravec
 * @since 19-Oct-21
 */
Ext.define('HDSM.view.dashboard.FbcVfwPlanerPortlet', {
	extend: 'HDSM.view.dashboard.PlanerPortlet',
	alias: 'part.hdsmFbcVfwPlanerPortlet',

	requires: [
		'HDSM.view.dashboard.FbcVfwPlanerPortletViewModel'
	],

	uses: [
		'HDSM.view.fbcvfwplaner.browse.FbcVfwPlanerBrowseTab',
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailTab',
	],

	viewTemplate: {

		title: HDSM.i18n.text.FLEET_BUSINESS_CENTER_VORFUHRWAGEN_PLANER,

		viewModel: {
			type: 'hdsmFbcVfwPlanerPortletViewModel'
		},

		getPlanerBrowseTabConfig: function () {
			return {
				xtype: 'hdsmFbcVfwPlanerBrowseTab'
			};
		},

		getPlanerDetailTabConfig: function () {
			return {
				xtype: 'hdsmFbcVfwPlanerDetailTab'
			};
		}
	}
});
