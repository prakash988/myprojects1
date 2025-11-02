/**
 * ForumListView
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.view.ForumListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscForumListView',


	viewType: SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST,

	viewConfigurationUrl: 'forum/readForumListViewConfiguration.json'
});