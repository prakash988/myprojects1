/**
 * CustomerContractPortletViewModel
 *
 * @author Sreeraj rajappan
 * @since 29-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerContractPortletViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContractPortletViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory'
	],

	stores: {
        responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerContractOverviewUsers.json',
			proxy: {
				extraParams: {
					responsibleUserRole: '{responsibleUserRole}',
					mandantContext: BC.User.mandantContext,
					query: null
				}
			}
        },

		userRoleStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
    },

	formulas: {
		responsibleUserRole: {
			bind: '{salesAreaResponsibleUserRole}',
			get: function (salesAreaResponsibleUserRole) {
				return Ext.isObject(salesAreaResponsibleUserRole) ? salesAreaResponsibleUserRole.id: salesAreaResponsibleUserRole;
			}
		}
	},

    data: {
		useDefault: true,
		contactPortletData: null,
		salesAreaResponsibleUserId: null,
		salesAreaResponsibleUserRole: null,
		responsibleUserRoleComboHidden: true,
		responsibleUserComboHidden: true,
		customerContractsInProgressHidden: true,
		separatorHidden: true,
		separatorModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
		contractReleaseNoteBehavior: BC.utils.BehaviorUtils.behaviors.ENABLED.name
	}
});