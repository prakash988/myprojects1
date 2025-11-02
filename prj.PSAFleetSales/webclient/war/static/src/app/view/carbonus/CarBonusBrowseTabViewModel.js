/**
 * Customer Car BonusSub Tab ViewModel
 *
 * @author Adam Dressler
 * @since 02-15-2018
 */
Ext.define('PSAFS.view.carbonus.CarBonusBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarBonusBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel'
	],

	stores: {
		customerCarBonusStore: {
			type: 'bcGridStore',
			url: 'car/readCarBonusApplicationBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					customerId: '{customerId}'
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
		customerId: null,
		customerCarBonusSelection: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.DEFAULT.name
	}
});