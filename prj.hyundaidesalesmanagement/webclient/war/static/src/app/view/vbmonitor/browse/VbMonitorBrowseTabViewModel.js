/**
 * Vb Monitor browse tab view model
 *
 * @author vladislav.kostka
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.browse.VbMonitorBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmVbMonitorBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.vbmonitor.VbMonitorBrowseItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'vbMonitor/readBrowse.json',
			model: HDSM.modelGen.vbmonitor.VbMonitorBrowseItemOTOModel,
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: HDSM.EnumMetadata.grid.VbMonitorGridViewType.constants.DEFAULT.name
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		},
		dealersStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'vbMonitor/readBrowseDealers.json'
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.VbMonitorGridViewType.constants.DEFAULT
	}
});