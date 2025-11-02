/**
 * Published Promote Action Portlet ViewModel
 *
 * @author ilja.meleskevic
 * @since 17/10/2023
 */
Ext.define('SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPublishedPromoteActionPortletViewModel',

	data: {
		publishedPromoteActionPortletData: {
			publishedSince: new Date(),
			publishedUntil: new Date()
		},
		loadingPending: true
	}

});