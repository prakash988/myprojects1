/**
 * HighlightList ViewModel
 *
 * @author petr.darbujan
 * @since 06.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscHighlightListWidgetViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'Ext.data.proxy.Memory',
		'SDSC.i18n',
		'SDSC.modelGen.community.highlight.HighlightItemOTOModel',
		'SDSC.store.InfiniteStore'
	],


	stores: {
		highlightListStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.community.highlight.HighlightItemOTOModel',
			url: 'highlight/readHighlightBrowseView.json',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onHighlightListResponseData',
				beforeload: 'onHighlightListBeforeLoad'
			}
		},

		activeFilterStore: {
			type: 'bcStore',
			model: 'BC.model.KeyValueModel',
			proxy: {
				type: 'memory'
			},
			data: [
				{ id: null, text: SDSC.i18n.text.ALLE },
				{ id: true, text: SDSC.i18n.text.KEY103 },
				{ id: false, text: SDSC.i18n.text.KEY192 }
			]
		}
	},

	data: {
		highlightIto: null,
		highlightText: null,
		isEdit: false,
		activeFilterValue: null
	}
});
