/**
 * Market Mandant System Configuration Grid ViewModel
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */
Ext.define('PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGridModel', {
		extend: 'Ext.app.ViewModel',
		alias: 'viewmodel.psafsMarketMandantSystemConfigurationGridModel',

		requires: [
			'BC.ToMetadata',
			'BC.data.GridStore',
			'BC.modelGen.datalist.BaseDataListOTOModel',
			'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationItemOTOModel'
		],

		stores: {
			gridStore: {
				type: 'bcGridStore',
				url: 'systemConfiguration/readMarketMandantSystemConfigurationBrowse.json',
				model: 'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationItemOTOModel',
				listeners: {
					responsedata: 'onGridStoreResponseData'
				},
				proxy: {
					extraParams: {
						marketId: '{marketId}'
					},
					reader: {
						rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
						totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name
					}
				},
				tContext: '{tContext}'
			},

		},

		data: {
			// customerId is optional a locate  in the patent VM (CustomerDetailViewModel) when this view is reused as Customer's subTab
			//------------------------------------------------------------------------------------------------
			selectedRecord: null,
		}
	}
);