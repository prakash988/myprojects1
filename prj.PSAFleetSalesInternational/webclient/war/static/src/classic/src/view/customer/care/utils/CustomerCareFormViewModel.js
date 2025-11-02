/**
 * Customer Care Form ViewModel
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareFormViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCareFormViewModel',

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		customerBranchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerBranchList.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			},
			listeners: {
				load: 'onBranchStoreLoad'
			}
		},
		customerCategoryStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerCategoryList.json',
			tContext: '{tContext}'
		},
		customerBusinessClassificationStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerBusinessClassificationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerCareData.customerId}',
				}
			}
		},
		customerTrafficLightStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerTrafficLightList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerCareData.customerId}',
				}
			}
		}
	},

	formulas: {

		// editButton
		customerCareDataBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareDataModificationPermissionLevel.name
		),

		customerBranchExperienceLabel: function (get) {
			return (get('customerCareData.internationalCustomer'))
				? PSAFS.i18n.text.INTERNATIONAL_BRAND_EXPERIENCE
				: PSAFS.i18n.text.NATIONAL_BRAND_EXPERIENCE
		},

		trafficLightLabel: function (get) {
			return (get('customerCareData.internationalCustomer'))
				? PSAFS.i18n.text.INTERNATIONAL_TRAFFIC_LIGHT
				: PSAFS.i18n.text.NATIONAL_TRAFFIC_LIGHT
		}

	},

	data: {
		customerCareStoreCount: null,
		fieldDescriptorList: null
	},
});