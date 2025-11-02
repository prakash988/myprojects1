/**
 *
 * @author adam.dressler
 * @since 03.06.2019
 */
Ext.define('PSAFS.view.admin.car.ExternalCarBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsExternalCarBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.modelGen.car.ExternalCarItemOTOModel'
	],

	stores: {
		externalCarGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.car.ExternalCarItemOTOModel',
			url: 'car/readExternalCarBrowseView.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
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
		}
	},

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.ExternalCarGridViewType.constants.DEFAULT.name
	}
});