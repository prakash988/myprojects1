/**
 * @author simon.kohout
 * @since 03.12.2019
 */
Ext.define('SDSC.community.view.admin.UserAccountGroupListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscUserAccountGroupListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.USER_ACCOUNT_GROUP_LIST,

	viewConfigurationUrl: 'admin/readUserAccountGroupListViewConfiguration.json'
});