/**
 * CustomerPersonInterestSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonInterestSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerPersonInterestSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	stores: {},

	formulas: {
    	checkBoxesDisabled: {
			bind: '{dialogMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view
			}
		}
	},

    data: {}
});