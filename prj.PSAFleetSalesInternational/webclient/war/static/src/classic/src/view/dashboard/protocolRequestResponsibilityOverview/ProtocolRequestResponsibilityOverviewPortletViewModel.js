/**
 * Protocol Request Responsibility Portlet ViewModel
 *
 * @author priyanka.khatawate
 * @since 04-03-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestResponsibilityOverviewPortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/readProtocolRequestResponsibilityOverviewUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					query: null
				}
			}
		}
	},

	data: {
		protocolRequestResponsibilityOverviewData: null,
		viewProtocolRequestListPermissionLevel: null,
		responsibleUserId: null
	}
});