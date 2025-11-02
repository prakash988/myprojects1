/**
 * Vfw Planer Portlet
 *
 * @author Ladislav Solana
 * @since 18-Feb-19
 */
Ext.define('HDSM.view.dashboard.VfwPlanerPortlet', {
	extend: 'HDSM.view.dashboard.PlanerPortlet',
	alias: 'part.hdsmVfwPlanerPortlet',

	requires: [
		'HDSM.view.dashboard.VfwPlanerPortletViewModel'
	],

	uses: [
		'HDSM.view.vfwplaner.browse.VfwPlanerBrowseTab',
		'HDSM.view.vfwplaner.detail.VfwPlanerDetailTab',
	],

	viewTemplate: {

		title: HDSM.i18n.text.VORFUHRWAGEN_PLANER,

		viewModel: {
			type: 'hdsmVfwPlanerPortletViewModel'
		},

		getPlanerBrowseTabConfig: function () {
			return {
				xtype: 'hdsmVfwPlanerBrowseTab'
			};
		},

		getPlanerDetailTabConfig: function () {
			return {
				xtype: 'hdsmVfwPlanerDetailTab'
			};
		}
	}
});
