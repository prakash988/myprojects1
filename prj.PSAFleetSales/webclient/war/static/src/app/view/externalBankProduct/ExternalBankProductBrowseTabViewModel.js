/**
 * ExternalBankProduct BrowseTab ViewModel
 *
 * @author User
 * @since 27-06-2019
 */
Ext.define('PSAFS.view.externalBankProduct.ExternalBankProductBrowseTabViewModel',{
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsExternalBankProductBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.contact.ContactItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'system/readExternalBankProductBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.contact.ContactItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	}
});