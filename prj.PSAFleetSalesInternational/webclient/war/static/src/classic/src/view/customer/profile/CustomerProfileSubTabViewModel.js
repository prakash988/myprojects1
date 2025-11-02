/**
 * CustomerProfile SubTab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-11-2017
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerProfileSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils'
	],

	data: {
		//customerId    - it is located in parent viewModel
		year: null,
		profileSlaveTabMode: BC.utils.BehaviorUtils.modes.view,
		// private -----------------------------------------------------------------
		modificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		customerProfileData: null
	}
});