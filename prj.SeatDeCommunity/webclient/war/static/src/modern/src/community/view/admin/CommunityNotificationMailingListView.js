/**
 * CommunityNotificationMailingListView
 *
 * @author ilja.meleskevic
 * @since 19/03/2024
 */
Ext.define('SDSC.community.view.admin.CommunityNotificationMailingListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscCommunityNotificationMailingListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.COMMUNITY_NOTIFICATION_MAILING_LIST,

	viewConfigurationUrl: 'admin/readCommunityNotificationMailingListViewConfiguration.json'
});