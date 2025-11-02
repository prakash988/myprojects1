/**
 * CustomerSubsidiaryDetailDialogViewModel
 *
 * @author bretislav.kindl
 * @since 15.03.2021
 */
Ext.define('PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSubsidiaryDetailDialogViewModel',

	requires: [
		'BC.data.Store',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryKeyValueOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	stores: {
		customerStore: {
			type: 'bcStore',
			url: 'customerSubsidiary/readAvailableSubsidiaryList.json',
			model: 'PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryKeyValueOTOModel',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					validSince: '{subsidiaryDetail.validSince}',
					validUntil: '{subsidiaryDetail.validUntil}',
					query: null
				}
			}
		}
	},

	formulas: {
		// dialogCustomerComboBoxDisabled: {
		// 	bind: {
		// 		validSince: '{subsidiaryDetail.validSince}',
		// 		validUntil: '{subsidiaryDetail.validUntil}',
		// 		mode: '{dialogMode}'
		// 	},
		// 	get: function (data) {
		// 		return (data.dialogMode !== BC.utils.BehaviorUtils.modes.view) || (data.validSince === null && data.validUntil === null);
		// 	}
		// },

		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode){
				return PSAFS.i18n.text.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		}
	},

	data: {
		/** @type {PSAFS.customer.subsidiary.CustomerSubsidiaryDetailOTO} */
		subsidiaryDetail: null,
		dialogMode: undefined
	}
});