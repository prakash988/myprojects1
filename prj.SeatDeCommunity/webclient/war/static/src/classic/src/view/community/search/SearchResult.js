/**
 * Search result
 *
 * @author simon.kohout
 * @since 26.05.2017
 */
Ext.define('SDSC.view.community.search.SearchResult', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSearchResult',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.common.Widget',
		'SDSC.component.community.member.MemberTableWidget',
		'SDSC.component.community.search.ForumArticleSearchResultListWidget',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.component.community.search.SearchHistoryListWidget',
		'SDSC.i18n',
		'SDSC.view.community.search.SearchResultController',
		'SDSC.view.community.search.SearchResultViewModel'
	],

	controller: 'sdscSearchResultController',
	viewModel: { type: 'sdscSearchResultViewModel' },

	listeners: {
		activate: 'onRefresh'
	},
	padding: '0 10 0 10',


	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	items: [{
		xtype: 'container',
		flex: 3,
		margin: '0 0 10 0',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [{
			xtype: 'sdscForumArticleSearchResultListWidget',
			flex: 1,
			margin: '10 0 0 0',
			title: SDSC.i18n.text.KEY76,
			listeners: {
				refresh: 'onForumArticleRefresh'
			},
			bind: {
				store: '{forumArticleStore}',
				behavior: '{forumArticleSearchResultBehavior}'
			}
		}, {
			xtype: 'sdscMemberTableWidget',
			flex: 1,
			margin: '10 0 0 0',
			scrollable: true,
			title: SDSC.i18n.text.KEY73,
			listeners: {
				refresh: 'onMemberRefresh'
			},
			bind: {
				store: '{memberStore}',
				behavior: '{memberSearchResultBehavior}'
			}
		}]
	}, {
		xtype: 'container',
		flex: 1,
		margin: '10 0 10 10',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [{
			xtype: 'sdscWidget',
			title: SDSC.i18n.text.KEY31,
			bodyPadding: 15,
			margin: '0 0 10 0',
			items: [{
				xtype: 'sdscSearchContainer',
				bind: {
					searchParams: '{searchParams}'
				}
			}]
		}, {
			xtype: 'sdscSearchHistoryListWidget',
			title: SDSC.i18n.text.KEY77,
			flex: 1,
			bind: {
				store: '{searchHistoryStore}',
				searchParams: '{searchParams}',
				behavior: '{searchHistoryBehavior}'
			},
			listeners: {
				refresh: 'onSearchHistoryRefresh'
			}
		}]
	}
	]
});
