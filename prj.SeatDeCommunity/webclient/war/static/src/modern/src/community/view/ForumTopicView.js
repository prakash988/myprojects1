/**
 *
 * @author adam.dressler
 * @since 13.12.2018
 */
Ext.define('SDSC.community.view.ForumTopicView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscForumTopicView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.FORUM_TOPIC,

	viewConfigurationUrl: 'forum/readForumTopicViewConfiguration.json'
});