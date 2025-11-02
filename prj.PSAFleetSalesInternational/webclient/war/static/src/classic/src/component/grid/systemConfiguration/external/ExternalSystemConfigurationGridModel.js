/**
 * External System Configuration Grid ViewModel
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */
Ext.define('PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGridModel', {
		extend: 'Ext.app.ViewModel',
		alias: 'viewmodel.psafsExternalSystemConfigurationGridModel',

		requires: [
			'BC.ToMetadata',
			'BC.data.GridStore',
			'BC.modelGen.datalist.BaseDataListOTOModel',
			'PSAFS.modelGen.admin.system.ExternalSystemConfigurationItemOTOModel'
		],

		stores: {
			gridStore: {
				type: 'bcGridStore',
				url: 'systemConfiguration/readExternalSystemConfigurationBrowse.json',
				model: 'PSAFS.modelGen.admin.system.ExternalSystemConfigurationItemOTOModel',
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
			//------------------------------------------------------------------------------------------------
			selectedRecord: null,
		}
	}
);