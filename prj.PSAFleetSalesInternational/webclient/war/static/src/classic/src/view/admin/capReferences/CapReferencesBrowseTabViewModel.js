/**
 * Cap References Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 14.02.2022
 */
Ext.define('PSAFS.view.admin.capReferences.CapReferencesBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCapReferencesBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.admin.CapReferenceBrowseViewOTOModel',
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'capReferences/readCapReferenceBrowseView.json',
			model: 'PSAFS.modelGen.admin.CapReferenceItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
	},

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.CapReferenceGridViewType.constants.DEFAULT.name,
		selectedRecord: null,
		capReferenceDetailData: null,
		capReferenceDetailDialogMode: null
	}
});