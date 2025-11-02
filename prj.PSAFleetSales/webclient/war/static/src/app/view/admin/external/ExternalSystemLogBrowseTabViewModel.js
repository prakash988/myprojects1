/**
 * ExternalSystemLogBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 16-02-2018
 */
Ext.define('PSAFS.view.admin.external.ExternalSystemLogBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsExternalSystemLogBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/readExternalSystemLogBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.extsys.ExternalSystemLogItemOTOModel',
			listeners: {
				responsedata: 'onGridResponse'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {
		gridConfigCode: PSAFS.EnumMetadata.grid.ExternalSystemLogGridViewType.constants.DEFAULT.name
	}
});