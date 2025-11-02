/**
 * Protocol Request Overview Portlet ViewModel
 *
 * @author priyanka.khatawate
 * @since 25-02-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestOverviewPortletViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		filterTypeStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/readAvailableProtocolRequestOverviewFilterList.json',
			tContext: '{tContext}',
			proxy: {
				reader: {
					transform: function (data) {
						if (Ext.isArray(data.data)) {
							data.data.forEach(function (item) {
								item.id = item.filterType.id;
								item.text = item.filterType.text;
							});
						}
						return data;
					}
				}
			}
		},

		ownerUserStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/findProtocolRequestOverviewUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					filterType: '{protocolRequestOverviewData.ownerAssignmentFilter.filterType}'
				}
			}
		},

		ownerAreaStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/findProtocolRequestOverviewOwnerAreas.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					filterType: '{protocolRequestOverviewData.ownerAssignmentFilter.filterType}'
				}
			}
		}

	},

	data: {
		protocolRequestOverviewData: null,
		viewProtocolRequestListPermissionLevel: null,
		ownerAssignmentFilter: null,
		// customerCareUserRole: null,
		// ownerUserId: null,
		defaultView: true
	}
});