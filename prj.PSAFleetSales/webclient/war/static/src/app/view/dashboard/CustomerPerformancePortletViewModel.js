/**
 * CustomerPerformancePortletViewModel
 *
 * @author Sreeraj Rajappan
 * @since 22-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerPerformancePortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPerformancePortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel'
	],

	stores: {
		chartValueStore: {
			model: 'PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		quarterChartValueStore: {
			model: 'PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		yearChartValueStore: {
			model: 'PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		usersOverviewStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerPerformanceOverviewUsers.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		customersOverviewStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerPerformanceOverviewCustomers.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		customerContractStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableCustomerContractTypesPerformanceOverview.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		usersOverviewComboHidden: {
			bind: '{customerPerformanceOverviewData.customerPerformanceOverviewType}',
			get: function (overviewType) {
				if (Ext.isObject(overviewType)) {
					return overviewType.id !== PSAFS.EnumMetadata.customer.performance.CustomerPerformanceOverviewType.constants.KAM.name;
				} else {
					return true;
				}
			}
		},
		customersOverviewComboHidden: {
			bind: '{customerPerformanceOverviewData.customerPerformanceOverviewType}',
			get: function (overviewType) {
				if (Ext.isObject(overviewType)) {
					return overviewType.id !== PSAFS.EnumMetadata.customer.performance.CustomerPerformanceOverviewType.constants.CUSTOMER.name;
				} else {
					return true;
				}
			}
		},
		customerContractComboHidden: {
			bind: '{customerPerformanceOverviewData.customerPerformanceOverviewType}',
			get: function (overviewType) {
				if (Ext.isObject(overviewType)) {
					return overviewType.id !== PSAFS.EnumMetadata.customer.performance.CustomerPerformanceOverviewType.constants.CUSTOMER_CONTRACT_TYPE.name;
				} else {
					return true;
				}
			}
		}
	},

	data: {
		relevantDataType: null,
		customerType: null,
		overviewType: null,
		userId: null,
		customerId: null,
		customerContractTypeId: null,
		customerPerformanceOverviewData: null,
		selectedComboId: null,
		mandantContext: BC.User.mandantContext,
		colors: ["#FF0000", "#92D050", "#A6A6A6"]
	}
});