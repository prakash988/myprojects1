/**
 * This class is the view model for the Main view of the application.
 */
Ext.define('PSAFS.view.main.MainViewModel', {
	extend: 'Ext.app.ViewModel',

	alias: 'viewmodel.psafsMainViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.session.UserActionPermissionsOTOModel',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	formulas: {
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
		)
	},

	data: {
		userName: null,
		users: BC.User,
		mandantContext: BC.User.mandantContext,
		userActionPermissions: {
			viewCustomerListPermissionLevel: 'ENABLED',
			viewContactListPermissionLevel: 'ENABLED',
			viewDealerListPermissionLevel: 'ENABLED',
			viewCustomerContractListPermissionLevel: 'ENABLED',
			viewCarBonusApplicationListPermissionLevel: 'ENABLED',
			viewNewsListPermissionLevel: 'ENABLED'
		}
	}
});
