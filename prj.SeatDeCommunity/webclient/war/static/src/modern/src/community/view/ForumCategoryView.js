/**
 * ForumCategoryView
 *
 * @author Sreeraj Rajappan
 * @since 19-12-2018
 */
Ext.define('SDSC.community.view.ForumCategoryView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscForumCategoryView',


	viewType: SDSC.EnumMetadata.view.ViewType.constants.FORUM_CATEGORY,

	viewConfigurationUrl: 'forum/readForumCategoryViewConfiguration.json'
});