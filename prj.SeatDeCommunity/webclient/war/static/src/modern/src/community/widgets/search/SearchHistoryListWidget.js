/**
 * SearchHistoryList Widget
 *
 * @author petr.darbujan
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.search.SearchHistoryListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscSearchHistoryListWidget',

	requires: [
		'Ext.dataview.Component',
		'Ext.util.Base64',
		'SDSC.component.Link',
		'SDSC.i18n'
	],

	uses: [
		'BC.data.Store',
		'SDSC.modelGen.community.search.SearchHistoryItemOTOModel'
	],

	title: SDSC.i18n.text.LETZTE_SUCHFRAGEN,

	listeners: {
		refresh: function () {
			this.down('componentdataview').getStore().reload();
		}
	},

	//flex: 1,

	items: [
		{
			xtype: 'componentdataview',
			margin: '0 12',
			store: {
				type: 'bcStore',
				model: 'SDSC.modelGen.community.search.SearchHistoryItemOTOModel',
				url: 'search/readSearchHistoryQueryBrowseView.json'
			},

			itemConfig: {
				xtype: 'sdscLink',
				callback: function (query) {
					var controller = this.lookupController();
					return function () {
						controller.redirectTo('search/' + Ext.util.Base64.encode(Ext.JSON.encode({
							searchForumArticles: true,
							searchMembers: true,
							searchGalleries: true,
							searchQuery: query
						})), true);
					}
				}
			},

			itemDataMap: {
				'#': {
					value: 'query'
				}
			}
		}
	]
});
