/**
 * Customer Contact report dialog view model
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.CustomerContactReportSetupDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContactReportSetupDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'PSAFS.i18n'
	],

	stores: {
		kamStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readCustomerContactListReportUsers.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			},
			addEmptyValue: true,
			emptyValueText: PSAFS.i18n.text.common.text.ALL
		},
		classificationStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerClassificationList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			},
			addEmptyValue: true,
			emptyValueText: PSAFS.i18n.text.common.text.ALL
		}
	},

	data: {
		dialogRecord: null
	}
});