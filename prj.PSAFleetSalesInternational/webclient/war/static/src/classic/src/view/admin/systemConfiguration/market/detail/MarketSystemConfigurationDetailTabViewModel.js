/**
 * Market System Configuration Detail Tab - ViewModel
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMarketSystemConfigurationDetailTabViewModel',

	requires: [
		'BC.store.KeyValueStore'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'systemConfiguration/readAvailableFilterMarketNameList.json',
			addEmptyValue: true,
			tContext: '{tContext}',
		},
	},

	formulas: {},

	data: {
		marketDetail: null,
		defaultActiveTab: undefined
	}
});