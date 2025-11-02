/**
 * Forum article search result list widget
 *
 * @author simon.kohout
 * @since 29.05.2017
 */
Ext.define('SDSC.component.community.search.ForumArticleSearchResultListWidget', {
	extend: 'SDSC.component.common.AbstractListWidget',
	alias: 'widget.sdscForumArticleSearchResultListWidget',

	mixins: ['Ext.util.StoreHolder'],

	requires: [
		'SDSC.component.community.search.ForumArticleSearchResultContainer'
	],

	bodyPadding: 10,

	getRecordComponent: function (record) {
		return {
			xtype: 'sdscForumArticleSearchResultContainer',
			forumArticleSearchResultItem: record
		}
	}

});