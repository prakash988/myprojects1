/**
 * Member list view model.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.view.community.member.MemberListViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMemberListViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.member.MemberListViewOTOModel',
		'SDSC.store.community.activity.ActivityStore'
	],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {

		memberStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: 'member/readMemberBrowseView.json',
			tContext: '{tContext}',
			pageSize: 45,
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onMemberBrowseResponseData'
			}
		},

		memberSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'member/findMembers.json'
		},

		activityStore: {
			type: 'sdscActivityStore',
			tContext: '{tContext}',
			pageSize: 12
		}
	},

	formulas: {

		memberTableWidgetHidden: {
			bind: '{memberListData.' + SDSC.modelGen.community.member.MemberListViewOTOModel.metadata.viewMemberListPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberActivityListHidden: {
			bind: '{memberListData.' + SDSC.modelGen.community.member.MemberListViewOTOModel.metadata.viewMemberActivityListPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},

		memberSearchHidden: {
			bind: '{memberListData.' + SDSC.modelGen.community.member.MemberListViewOTOModel.metadata.viewMemberSearchPermissionLevel.name + '}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		}
	},

	data: {
		memberTableTitle: undefined,
		memberListData: undefined,
		searchParams: {
			searchMembers: true,
			searchForumArticles: false
		}
	}
});