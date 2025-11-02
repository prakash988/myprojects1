/**
 * UserDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 22-12-2017
 */
Ext.define('PSAFS.view.common.user.UserDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsUserDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerUserDetailOTOModel'
	],

	stores: {
		salutationListStore: {
			type: 'bcKeyValueStore',
			url: 'system/readSalutationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					userContext: '{mandantContext}' || BC.userContext
				}
			}
		}
	},

	formulas: {

		deleteBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		editBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		passwordBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserPasswordSendingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

    data: {
		dialogRecord: null,
		infoForNewCustomerUser: null,
		customerUserId: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
    }
});