/**
 * Contract BrowseTab ViewModel
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.contract.ContractBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsContractBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerContractItemOTOModel'
	],

	uses: [
		'PSAFS.modelGen.customer.contract.CustomerContractBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerContractBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerContractItemOTOModel',
			proxy: {
				extraParams: {
					salesAreaResponsibleUserName: '{salesAreaResponsibleUserName}',
					salesAreaResponsibleUserRole: '{salesAreaResponsibleUserRole}',
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + PSAFS.modelGen.customer.contract.CustomerContractBrowseViewOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + PSAFS.modelGen.customer.contract.CustomerContractBrowseViewOTOModel.metadata.data.name
				}
			}
		},

		contractTypeNameStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'customer/readAvailableCustomerContractTypeListForFilter.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		statusStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'customer/readAvailableCustomerContractStateListForFilter.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		kamSalesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readSalesAreaNameList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					kamSalesArea: true,
					mandantContext: '{mandantContext}'
				}
			}
		},

		dealerSalesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readSalesAreaNameList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					kamSalesArea: false,
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		salesAreaResponsibleUserName: null,
		salesAreaResponsibleUserRole: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerContractGridViewType.constants.DEFAULT.name
		}

	}
});