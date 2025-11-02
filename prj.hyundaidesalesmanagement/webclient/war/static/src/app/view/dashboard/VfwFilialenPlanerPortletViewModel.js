/**
 * VfwFilialenPlaner Portlet viewModel
 *
 * @author juraj.mosko
 * @since 28.03.2019
 */
Ext.define('HDSM.view.dashboard.VfwFilialenPlanerPortletViewModel', {
	extend: 'HDSM.view.dashboard.PlanerPortletViewModel',
	alias: 'viewmodel.hdsmVfwFilialenPlanerPortletViewModel',

	requires: [],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);
	},

	formulas: {
		benutzerPlanerRecht: function (get) {
			return BC.Benutzer.rights.BCnVfwFillialenPlanerRecht;
		},
	},

	data: {
		planerType: 'vfwf',
		portletIconCls: 'hdsm-dashboard-vfw-filial-portlet-button-icon'
	}
});