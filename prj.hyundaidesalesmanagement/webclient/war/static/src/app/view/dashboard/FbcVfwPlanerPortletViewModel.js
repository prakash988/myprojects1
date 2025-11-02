/**
 * VfwPlaner Portlet viewModel
 *
 * @author juraj.mosko
 * @since 28.03.2019
 */
Ext.define('HDSM.view.dashboard.FbcVfwPlanerPortletViewModel', {
	extend: 'HDSM.view.dashboard.PlanerPortletViewModel',
	alias: 'viewmodel.hdsmFbcVfwPlanerPortletViewModel',

	requires: [],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);
	},

	formulas: {
		benutzerPlanerRecht: function (get) {
			return BC.Benutzer.rights.BCnVfwPlanerRecht;
		},
	},

	data: {
		planerType: 'fbcvfw',
		portletIconCls: 'hdsm-dashboard-fbcvfw-portlet-button-icon'
	}
});