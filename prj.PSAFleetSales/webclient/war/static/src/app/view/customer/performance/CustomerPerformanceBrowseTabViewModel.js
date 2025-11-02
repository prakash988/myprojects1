/**
 * CustomerPerformanceBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 13-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerPerformanceBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPerformanceBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerPerformanceBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: '{extraParams}',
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
		}
	},

	formulas: {
		extraParams: {
			bind: {
				gridConfig: '{gridConfig}',
				mandantContext: '{mandantContext}',
				params: '{params}'
			},
			get: function (data) {
				var params = {};

				if (data.gridConfig === PSAFS.EnumMetadata.grid.CustomerPerformanceGridViewType.constants.DEFAULT.name) {
					params.mandantContext = data.mandantContext;
				} else {
					params.relevantDataType = data.params.relevantDataType;
					params.customerType = data.params.customerType;
					params.overviewType = data.params.overviewType;
					params.userId = data.params.userId;
					params.customerId = data.params.customerId;
					params.customerContractTypeId = data.params.customerContractTypeId;
					params.mandantContext = data.mandantContext;
				}

				return params;
			}
		}
	},

	data: {
		selectedRecord: null,
		currentYear: null,
		summaryData: null,
		params: {},
		gridConfig: PSAFS.EnumMetadata.grid.CustomerPerformanceGridViewType.constants.DEFAULT.name
	}
});