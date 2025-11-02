/**
 * Bonus Detail Payment Sub Tab ViewModel
 *
 * @author jakub.moravec
 * @since 04-08-2021
 */
Ext.define('PSAFS.view.bonus.detail.payment.BonusPaymentSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusPaymentSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		clientComboStore: {
			type: 'bcStore',
			url: 'bonus/readCustomerForNewBonus.json',
			proxy: {
				extraParams: {
					bonusId: '{bonusId}',
					excludedCustomerIdList: '{excludedCustomerIdList}'
				}
			}
		}
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		/* bonusId: is located in parent VM - BonusDetailViewModel */

		//---------------------------------------------------------------------------


		/** @type{PSAFS.bonus.payment.BonusPaymentDataOTO | null} */
		bonusPaymentSubTabData: null,
		excludedCustomerIdList: null
	}
});