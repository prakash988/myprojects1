/**
 * Lw Planer Portlet
 *
 * @author juraj.mosko
 * @since 28.03.2019
 */
Ext.define('HDSM.view.dashboard.LwPlanerPortlet', {
	extend: 'HDSM.view.dashboard.PlanerPortlet',
	alias: 'part.hdsmLwPlanerPortlet',

	requires: [
		'HDSM.view.dashboard.LwPlanerPortletViewModel'
	],

	uses: [
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTab',
		'HDSM.view.lwplaner.detail.LwPlanerDetailTab'
	],

	viewTemplate: {

		title: HDSM.i18n.text.common.menu.label.LAGERWAGEN_PLANER,

		viewModel: {
			type: 'hdsmLwPlanerPortletViewModel'
		},

		getPlanerBrowseTabConfig: function () {
			return {
				xtype: 'hdsmLwPlanerBrowseTab'
			};
		},

		getPlanerDetailTabConfig: function () {
			return {
				xtype: 'hdsmLwPlanerDetailTab'
			};
		}
	}
});
