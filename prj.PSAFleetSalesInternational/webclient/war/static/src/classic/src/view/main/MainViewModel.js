/**
 * This class is the view model for the Main view of the application.
 */
Ext.define('PSAFS.view.main.MainViewModel', {
	extend: 'Ext.app.ViewModel',

	alias: 'viewmodel.psafsMainViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.session.UserActionPermissionsOTOModel',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	stores: {
		userLanguageStore: {
			type: 'bcKeyValueStore',
			url: 'system/readAvailableLanguageList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		// userActionPermissions: {
		// 	bind: '{userSessionInfo}',
		// 	/** @param {PSAFS.session.UserSessionInfoOTO} val */
		// 	get: function (val) {
		// 		return val.userActionPermissions;
		// 	}
		// },
		isCustomerContext: {
			bind: '{users}',
			get: function (users) {
				return users[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
			}
		},
		changeUserRolePermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.changeUserRolePermissionLevel.name
		),

		changeUserPasswordPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.changeUserPasswordPermissionLevel.name
		),

		changeUserLanguagePermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.changeUserLanguagePermissionLevel.name
		)
	},

	data: {
		/**
		 * @type{PSAFS.session.UserSessionInfoOTO} data
		 */
		userSessionInfo: null,
		userName: null,
		users: BC.User,
		mandantContext: BC.User.mandantContext,
		userActionPermissions: BC.User.userActionPermissions,
		userLanguageSelection: null,
		marketName: null   /** Globally used in the application, e.g. @link {PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialog} */
	}
});
