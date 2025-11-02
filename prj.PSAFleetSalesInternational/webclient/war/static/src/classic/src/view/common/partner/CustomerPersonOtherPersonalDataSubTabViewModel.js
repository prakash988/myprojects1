/**
 * CustomerPersonOtherPersonalDataSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPersonOtherPersonalDataSubTabViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory'
	],

	stores: {
		emailSupportTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
	},

	data: {
		personalData: null,
		selectedSupportType: null,
		noEmailReasonModeBehavior: null,
		emailSupportTypeModeBehavior: null,
		isActiveModeBehavior: null,
		isMainModeBehavior: null
	}
});