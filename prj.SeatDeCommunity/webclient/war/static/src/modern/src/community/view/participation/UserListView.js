/**
 * UserList View
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.view.participation.UserListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscUserListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.USER_LIST,

	viewConfigurationUrl: 'participation/readUserListViewConfiguration.json'
});