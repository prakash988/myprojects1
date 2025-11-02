/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.community.view.MemberListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscMemberListView',

	requires: [
		'SDSC.community.view.MemberListViewController',
		'SDSC.community.view.MemberListViewViewModel'
	],

	controller: /*  */ 'sdscMemberListViewController',
	viewModel: { type: 'sdscMemberListViewViewModel' },

	minHeight: 150,

	viewType: SDSC.EnumMetadata.view.ViewType.constants.MEMBER_LIST,

	viewConfigurationUrl: 'member/readMemberListViewConfiguration.json'
});