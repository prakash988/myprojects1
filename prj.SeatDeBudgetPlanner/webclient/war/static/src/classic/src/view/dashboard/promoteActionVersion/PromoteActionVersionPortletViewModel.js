/**
 * Version Overview Portlet ViewModel
 *
 * @author User
 * @since 09-06-2020
 */
Ext.define('SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionVersionPortletViewModel',

	stores: {},

	data: {
		versionOverviewPortletData: null,
		completeVersionOverviewName: null
	}
});