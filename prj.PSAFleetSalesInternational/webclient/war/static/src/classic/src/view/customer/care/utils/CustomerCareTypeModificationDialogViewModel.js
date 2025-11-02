/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCareTypeModificationDialogViewModel',

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'PSAFS.i18n'
	],

	stores: {
		customerBusinessTypeStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerBusinessTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					customerCareType: '{customerCareTypeData.customerCareType}'
				}
			}
		},
		customerOriginListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerOriginList.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					customerCareType: '{customerCareTypeData.customerCareType}'
				}
			}
		},
	},

	formulas: {
		validUntilFieldLabel: function (get) {
			return (get('originalCareType') === PSAFS.EnumMetadata.customer.CustomerMarketDependentCareType.constants.DEALER.name)
				? PSAFS.i18n.text.customer.caretypemodification.field.label.LOCALPROTOCOLVALIDUNTIL
				: PSAFS.i18n.text.customer.caretypemodification.field.label.NATIONALPROTOCOLVALIDUNTIL
		}
	},

	data: {
		customerCareTypeData: null,
		originalCareType: null,
		message: null,
		customerId: null
	}
});