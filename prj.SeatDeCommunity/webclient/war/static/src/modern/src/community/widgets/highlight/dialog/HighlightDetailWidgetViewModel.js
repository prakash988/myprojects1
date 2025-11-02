/**
 * HighlightList ViewModel
 *
 * @author petr.darbujan
 * @since 06.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.dialog.HighlightDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscHighlightDetailWidgetViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'SDSC.modelGen.community.highlight.HighlightItemOTOModel'
	],



	stores: {
		highlightListStore: {
			type: 'bcGridStore',
			model: 'SDSC.modelGen.community.highlight.HighlightItemOTOModel',
			url: 'highlight/readHighlightBrowseView.json',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onHighlightListResponseData'
			}

		}
	},

	data: {
		highlightIto: null,
		highlightText: null,
		isEdit: false,
		editing: false
	}
});