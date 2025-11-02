/**
 *
 * @author adam.dressler
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberTableWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMemberTableWidgetViewModel',

	requires: [
		'BC.data.GridStore',
		'SDSC.model.community.member.MemberInfoModel'
	],

	stores: {
		memberStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: '{widgetStoreUrl}',
			 proxy: {
				 extraParams: {
					 memberListType: '{memberListType}'
				 }
			 },
			listeners: {
				responsedata: 'onMemberBrowseResponseData'
			}
		}
	},

	formulas: {
		widgetStoreUrl: function (get) {
			switch (get('widgetType')) {
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_CONTACT_LIST.name:
					return 'member/readMemberBrowseModernView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_LIST.name:
					return'member/readMemberBrowseModernView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_PENDING_CONTACT_LIST.name:
					return'member/readMemberBrowseModernView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_SEARCH_RESULT.name:
					return 'member/readMemberSearchResultModernView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.LOGGED_IN_MEMBER_LIST.name:
					return 'member/readLoggedInMemberBrowseView.json';
				case SDSC.EnumMetadata.view.WidgetType.constants.NEW_MEMBER_LIST.name:
					return 'member/readNewMemberBrowseView.json';
				default:
					return 'member/readMemberBrowseModernView.json';
			}
		},
		memberListType: function (get) {
			switch (get('widgetType')) {
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_PENDING_CONTACT_LIST.name:
					return SDSC.EnumMetadata.community.member.MemberListType.constants.PENDING_CONTACTS.name;
				case SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_CONTACT_LIST.name:
					return SDSC.EnumMetadata.community.member.MemberListType.constants.ACCEPTED_CONTACTS.name;
				default:
					return SDSC.EnumMetadata.community.member.MemberListType.constants.ALL.name;
			}
		}
	},

	data: {
		widgetType: null,
		title: 'vm title'
	}
});