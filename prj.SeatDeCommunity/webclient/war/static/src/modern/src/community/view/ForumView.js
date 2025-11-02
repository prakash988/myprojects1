/**
 * ForumView
 *
 * @author Sreeraj Rajappan
 * @since 17-12-2018
 */
Ext.define('SDSC.community.view.ForumView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscForumView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.FORUM,

	viewConfigurationUrl: 'forum/readForumViewConfiguration.json'
});