/**
 * CustomerInterest SubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 17-11-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerInterestSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerInterestDataOTOModel'
	],

	stores: {},

	formulas: {
		editBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.customer.CustomerInterestDataOTOModel.metadata.customerInterestDataModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		)
	},

    data: {
		customerInterestData: null,
		customerInterestGroupList: null,
		interestSlaveTabMode: BC.utils.BehaviorUtils.modes.view
    }
});