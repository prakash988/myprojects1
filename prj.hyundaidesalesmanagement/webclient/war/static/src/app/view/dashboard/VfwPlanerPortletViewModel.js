/**
 * VfwPlaner Portlet viewModel
 *
 * @author juraj.mosko
 * @since 28.03.2019
 */
Ext.define('HDSM.view.dashboard.VfwPlanerPortletViewModel', {
	extend: 'HDSM.view.dashboard.PlanerPortletViewModel',
	alias: 'viewmodel.hdsmVfwPlanerPortletViewModel',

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
		planerType: 'vfw',
		portletIconCls: 'hdsm-dashboard-vfw-portlet-button-icon'
	}
});