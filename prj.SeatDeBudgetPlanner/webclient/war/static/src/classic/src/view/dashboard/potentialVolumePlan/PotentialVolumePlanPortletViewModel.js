/**
 * Potential Volume Plan Portlet ViewModel
 *
 * @author petr.darbujan
 * @since 26.10.2021
 */
Ext.define('SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPotentialVolumePlanPortletViewModel',

	data: {
		/** @type {SDBP.planning.volume.potential.PotentialVolumePlanOverviewOTO | null} */
		portletData: null
	}
});