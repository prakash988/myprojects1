/**
 * CustomerARCADSubTabViewModel
 *
 * @author bretislav.kindl
 * @since 29.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerRrdiNumberSubTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerRrdiNumberRelationItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readRrdiBrowse.json',
			model: 'PSAFS.modelGen.customer.CustomerRrdiNumberRelationItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		}
	},


	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerRrdiNumberRelationGridViewType.constants.DEFAULT.name,
		selectedRecord: null,
		customerRrdiNumberRelationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN
	}
});