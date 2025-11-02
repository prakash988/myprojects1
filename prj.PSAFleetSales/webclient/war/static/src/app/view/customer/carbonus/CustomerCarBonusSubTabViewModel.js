/**
 * Customer Car BonusSub Tab ViewModel
 *
 * @author Adam Dressler
 * @since 02-15-2018
 */
Ext.define('PSAFS.view.customer.carbonus.CustomerCarBonusSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCarBonusSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel'
	],

	stores: {
		customerCarBonusStoreDetail: {
			type: 'bcGridStore',
			url: 'car/readCarBonusApplicationBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel',
			listeners: {
				load: 'customerCarBonusStoreLoad',
				responsedata: 'onCustomerCarBonusStorereponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					customerId: '{customerId}',
					carBonusApplicationId: '{carBonusApplicationId}',
					salesContractDateFrom: '{salesContractDateFrom}',
					salesContractDateTo: '{salesContractDateTo}'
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
		}
	},

	data: {
		//public
		gridConfig: PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.DEFAULT.name,
		carBonusApplicationId: null,
		salesContractDateFrom: null,
		salesContractDateTo: null,
		// private
		carBonusSelection: null,
		carBonusApplicationListExportPermissionLevel: null
	}

});