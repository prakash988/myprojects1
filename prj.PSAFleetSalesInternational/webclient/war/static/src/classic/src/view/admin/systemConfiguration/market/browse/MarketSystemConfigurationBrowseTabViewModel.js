/**
 * Market System Configuration Browse Tab - view model
 *
 * @author mariia.myhulia
 * @since 11.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMarketSystemConfigurationBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'systemConfiguration/readMarketSystemConfigurationBrowse.json',
			model: 'PSAFS.modelGen.admin.system.MarketSystemConfigurationItemOTOModel',

			proxy: {
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name
				}
			},
			tContext: '{tContext}'
		},

	},

	data: {
		//------------------------------------------------------------------------------------------------
		selectedRecord: null,
	}
});