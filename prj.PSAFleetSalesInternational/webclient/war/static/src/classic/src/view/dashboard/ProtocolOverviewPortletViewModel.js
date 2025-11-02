/**
 * ProtocolOverviewPortlet view model
 *
 * @author bretislav.kindl
 * @since 25.02.2021
 */
Ext.define('PSAFS.view.dashboard.ProtocolOverviewPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolOverviewPortletViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		protocolOverviewUsersStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readProtocolOverviewUsers.json',
			proxy: {
				extraParams: {
					customerCareUserRole: '{customerCareUserRole.id}',
					query: null
				}
			}
		},
		ownerTypeStore: {
			type: 'bcLocalizedEnumStore',
			enumName: PSAFS.EnumMetadata.customer.CustomerCareUserRole.systemName
		}
	},

	formulas: {
		customerCareUserRoleFilterBehaviour: {
			bind: {
				customerCareUserRoleFilterModificationPermissionLevel: '{customerCareUserRoleFilterModificationPermissionLevel}'
			},
			get: function (data) {
				if (data.customerCareUserRoleFilterModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.customerCareUserRoleFilterModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}

				if (data.customerCareUserRoleFilterModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},
		viewProtocolListBehaviour: {
			bind: {
				viewProtocolListPermissionLevel: '{viewProtocolListPermissionLevel}'
			},
			get: function (data) {
				if (data.viewProtocolListPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.viewProtocolListPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}

				if (data.viewProtocolListPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		}
	},

	data: {
		customerCareUserRole: null,
		ownerUserId: null,
		viewProtocolListPermissionLevel: null,
		customerCareUserRoleFilterModificationPermissionLevel: null
	}
});