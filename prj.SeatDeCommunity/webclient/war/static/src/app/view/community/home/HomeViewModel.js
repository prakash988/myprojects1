/**
 * Home view model.
 *
 * @author jan.milota
 * @since 05.10.2016
 */
Ext.define('SDSC.view.community.home.HomeViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscHomeViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.store.community.activity.ActivityStore'
	],

	stores: {

		loggedInMemberStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: 'member/readLoggedInMemberBrowseView.json',
			tContext: '{tContext}',
			pageSize: 45
		},

		newMemberStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: 'member/readNewMemberBrowseView.json',
			tContext: '{tContext}',
			pageSize: 45
		},

		activityStore: {
			type: 'sdscActivityStore',
			tContext: '{tContext}',
			pageSize: 12
		}
	},

	data: {
		searchParams: {
			searchMembers: true,
			searchForumArticles: true
		},
		test: undefined
	}
});