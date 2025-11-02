/**
 * ForumArticleSearchResultList Widget
 *
 * @author petr.darbujan
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.search.ForumArticleSearchResultListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscForumArticleSearchResultListWidget',

	requires: [
		'Ext.dataview.Component',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.forum.ForumArticleAuthor',
		'SDSC.component.forum.ForumArticleInfoText',
		'SDSC.component.forum.ForumBreadcrumbs',
		'SDSC.community.dataview.plugin.ListPaging', //already used
		'SDSC.i18n',
		'SDSC.view.component.ImageBox'
	],

	controller: /*  */ 'sdscForumArticleSearchResultListWidgetController',
	viewModel: { type: 'sdscForumArticleSearchResultListWidgetViewModel' },

	title: SDSC.i18n.text.SUCHERLEBNISSE_FORUM,
	flex: 1,

	listeners: {
		refresh: 'onRefresh'
	},

	/**
	 * @param {SDSC.community.search.SearchResultContextDataOTO|null} newData
	 */
	updateWidgetContextData: function (newData) {
		this.getViewModel().set('searchQuery', newData ? newData.searchQuery : '');
	},

	items: [
		{
			xtype: 'componentdataview',
			plugins: {
				sdscListPaging: true
			},
			bind: {
				store: '{searchResultStore}'
			},
			listeners: {
				select: function (component, record) {
					component.lookupController().redirectTo(record, true);
				}
			},
			itemTpl: null,
			itemConfig: {
				layout: 'hbox',
				viewModel: true,
				padding: 10,
				items: [
					{
						xtype: 'sdscImageBox',
						bind: {
							imageId: '{record.author.memberImageId}',
							member: '{record.author}'
						},
						itemId: 'memberImageBox',
						imageSize: 50,
						style: {
							cursor: 'pointer'
						}
					},
					{
						xtype: 'container',
						flex: 1,
						margin: '0 0 0 15',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [

							{
								xtype: 'sdscForumBreadcrumbs',
								bind: {
									forum: '{record.forum}',
									category: '{record.forumCategory}',
									topic: '{record.forumTopic}'
								}
							},
							{
								xtype: 'sdscForumArticleAuthor',
								bind: {
									memberInfo: '{record.author}',
									createdAt: '{record.createdAt}'
								}

							},
							{
								xtype: 'sdscForumArticleInfoText',
								bind: {
									forumArticleSearchResultItem: '{record}'
								}
							}
						]
					},
					{
						xtype: 'button',
						cls: 'icon-button-no-padding',
						iconCls: 'x-fal fa-arrow-right base-font-size'
					}
				]
			}
		}
	]
});
