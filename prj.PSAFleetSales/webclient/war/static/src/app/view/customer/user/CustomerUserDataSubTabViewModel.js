/**
 * CustomerUserDataSubTabViewModel
 *
 * @author petr.darbujan
 * @since 18.10.2018
 */
Ext.define('PSAFS.view.customer.user.CustomerUserDataSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerUserDataSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	stores: {},

    data: {
		customerUserData: null,
		slaveTabMode: BC.utils.BehaviorUtils.modes.view

    }
});