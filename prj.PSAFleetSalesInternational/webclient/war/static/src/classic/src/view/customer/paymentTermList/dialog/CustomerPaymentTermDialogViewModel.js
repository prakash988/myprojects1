/**
 * Customer Payment Term Dialog ViewModel
 *
 * @author bretislav.kindl
 * @since 30.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPaymentTermDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
	],

	stores: {
		paymentTermLeadTimeStore: {
			type: 'bcKeyValueStore',
			url: 'paymentTerm/readAvailablePaymentTermLeadTimeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			}
		},

		paymentTermLeadTimeTypeStore: {
			type: 'bcKeyValueStore',
			url: 'paymentTerm/readAvailablePaymentTermLeadTimeTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			}
		}
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode){
				return PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		}
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		customerPaymentTermId: null,
		dialogData: null,
	}
});