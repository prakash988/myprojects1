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
					responsibleKamUserName: '{responsibleKamUserName}',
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
		marketNameStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableFilterMarketNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		kamDistrictStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableFilterKamDistrictNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},

		salesAreaStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableFilterSalesAreaNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		customerBusinessTypeStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableFilterCustomerBusinessTypeNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
		paymentTermLeadTimeTypeNameStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableFilterPaymentTermLeadTimeTypeNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		}
	},

	formulas: {

		btnNewCustomerBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata.customerCreationPermissionLevel.name
		)
	},

	data: {
		responsibleKamUserName: null,
		customerClassificationName: null,
		onlyDirectCustomerCare: null,
		customerCreationPermissionLevel: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerGridViewType.constants.DEFAULT.name
		},
		pagingLoadParams: {
			url: 'customer/readCustomerBrowseTotalCount.json'
		},
		workflowData: null
	}
});