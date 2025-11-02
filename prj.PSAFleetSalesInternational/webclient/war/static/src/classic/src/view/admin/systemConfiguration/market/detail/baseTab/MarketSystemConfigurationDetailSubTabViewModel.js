/**
 * Market System Configuration Detail - SubTab ViewModel
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMarketSystemConfigurationDetailSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		preferredLanguageStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'systemConfiguration/readAvailableLanguageList.json'
		}
	},

	data: {
		marketSystemConfigurationBaseData: null,
		subTabMode: BC.utils.BehaviorUtils.modes.view
	}
});