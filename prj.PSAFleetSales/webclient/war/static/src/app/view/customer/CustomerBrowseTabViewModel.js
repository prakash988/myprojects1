/**
 * CustomerBrowseTab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.customer.CustomerBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerItemOTOModel'
	],

	stores: {

		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					salesAreaResponsibleUserName: '{salesAreaResponsibleUserName}',
					customerClassificationName: '{customerClassificationName}',
					onlyDirectCustomerCare: '{onlyDirectCustomerCare}',
					mandantContext: '{mandantContext}'

				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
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

	formulas: {

		btnNewCustomerBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata.customerCreationPermissionLevel.name
		)

	},

	data: {
		salesAreaResponsibleUserName: null,
		customerClassificationName: null,
		onlyDirectCustomerCare: null,
		customerCreationPermissionLevel: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerGridViewType.constants.DEFAULT.name
		},
		workflowData: null
	}
});