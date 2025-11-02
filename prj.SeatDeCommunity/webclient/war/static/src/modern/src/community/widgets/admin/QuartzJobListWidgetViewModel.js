/**
 *
 * @author simon.kohout
 * @since 03.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscQuartzJobListWidgetViewModel',

	requires: [
		'BC.ToMetadata',
		'BCQRZ.modelGen.job.QuartzJobItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		quartzJobListStore: {
			type: 'InfiniteStore',
			url: 'admin/readQuartzJobBrowseView.json',
			model: 'BCQRZ.modelGen.job.QuartzJobItemOTOModel',
			//autoLoad: false
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {}
});