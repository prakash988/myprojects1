/**
 * Customer Subsidiary Browse SubTab ViewModel
 *
 * @author petr.darbujan
 * @since 09.02.2022
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSubsidiaryBrowseSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customerSubsidiary/readCustomerSubsidiaryBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerId: '{customerId}'   // customerId is located in a parent VM
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		createPermissionLevel: null,
		exportPermissionLevel: null,
		importPermissionLevel: null
	}
});