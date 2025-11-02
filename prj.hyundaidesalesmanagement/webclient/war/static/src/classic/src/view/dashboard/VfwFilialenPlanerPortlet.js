/**
 * Vfw Planer Portlet
 *
 * @author Ladislav Solana
 * @since 18-Feb-19
 */
Ext.define('HDSM.view.dashboard.VfwFilialenPlanerPortlet', {
	extend: 'HDSM.view.dashboard.PlanerPortlet',
	alias: 'part.hdsmVfwFilialenPlanerPortlet',

	requires: [
		'HDSM.view.dashboard.VfwFilialenPlanerPortletViewModel'
	],

	uses: [
		'HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTab',
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailTab',
	],

	viewTemplate: {

		title: HDSM.i18n.text.VORFUHRWAGEN_FILIALEN_PLANER,

		viewModel: {
			type: 'hdsmVfwFilialenPlanerPortletViewModel'
		},

		getPlanerBrowseTabConfig: function () {
			return {
				xtype: 'hdsmVfwFilialenPlanerBrowseTab'
			};
		},

		getPlanerDetailTabConfig: function () {
			return {
				xtype: 'hdsmVfwFilialenPlanerDetailTab'
			};
		}
	}
});
