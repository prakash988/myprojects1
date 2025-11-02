/**
 * Split Customer contract period View model
 *
 * @author Vivek
 * @since 09-10-2019
 */
Ext.define('PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplitViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContractPeriodSplitViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store'
	],

	stores: {
		contractTypeStore: {
			type: 'bcStore',
			url: 'admin/readAvailableCustomerContractTypeList.json',
			tContext: '{tContext}',
			addEmptyValue: true,
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			}
		}
	},

	data: {
		contractPeriodCount: 0,
		contractTypeSelection: null,
		contractPeriodSplitStrategySelection: null,
		CarModelMappingText: null
	}
});