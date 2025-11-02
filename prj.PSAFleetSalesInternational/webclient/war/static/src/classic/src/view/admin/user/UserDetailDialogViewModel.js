/**
 * User Detail Dialog View Model
 *
 * @author bretislav.kindl
 * @since 07.09.2020
 */
Ext.define('PSAFS.view.admin.user.UserDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsUserDetailDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.UserDetailOTOModel'
	],

	formulas: {
		editBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'userDetailRecord.' + PSAFS.modelGen.admin.UserDetailOTOModel.metadata.userModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		userSalesAreaCheckboxDisabled: {
			bind: '{newsDialogMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view;
			}
		}
	},

	data: {
		userDetailRecord: null,
		newsDialogMode: BC.utils.BehaviorUtils.modes.view,
		userId: null,
		modeTitle: null
	}
});