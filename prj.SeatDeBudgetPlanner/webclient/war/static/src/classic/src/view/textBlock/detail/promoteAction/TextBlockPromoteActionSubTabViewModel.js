/**
 * TocTextBlockPromoteAction Slave Tab ViewModel
 *
 * @author ilja.meleskevic
 * @since 10/10/2023
 */
Ext.define('SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpTextBlockPromoteActionSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.TocTextBlockPromoteActionItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'textBlock/readTocTextBlockPromoteActionBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.TocTextBlockPromoteActionItemOTOModel',

			listeners: {
				responsedata: 'onGridStoreResponseData',
			},
			proxy: {
				extraParams: {
					tocTextBlockId: '{tocTextBlockId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
	},

	data: {
		selectedRecord: null,
		gridConfigCode: SDBP.EnumMetadata.grid.TocTextBlockPromoteActionGridViewType.constants.DEFAULT.name,
	}
});