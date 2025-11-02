/**
 * Central Account List BrowseTab ViewModel
 *
 * @author ilja.meleskevic
 * @since 10/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCentralAccountListBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'centralAccount/readCentralAccountBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.centralaccount.CentralAccountItemOTOModel',

			listeners: {
				responsedata: 'onGridStoreResponseData',
				datachanged: 'onGridStoreDataChanged'
			},
			proxy: {
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		newCentralAccountId: null
	}
});