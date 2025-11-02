/**
 * Contact portlet view model
 *
 * @author adam.dressler
 * @since 01.12.2017
 */

Ext.define('PSAFS.view.dashboard.ContactPortletViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContactPortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore'
	],

	stores: {
		contactComboStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactOverviewUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: BC.userContext
				}
			}
        }
    },

    data: {
		contactOverviewForOtherUsersPermissionLevel: null,
		contactComboStoreSelection: null,
		customerContactPortletData: null
	},

    formulas: {
		contactComboHidden: {
			bind: '{contactOverviewForOtherUsersPermissionLevel}',
			get: function (permissionLevel) {
				return permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
			}
		}
    }
});