/**
 * ForumDetailWidgetViewModel
 *
 * @author Sreeraj Rajappan
 * @since 17-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscForumDetailWidgetViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'SDSC.model.community.forum.ForumCategoryItemModel',
		'SDSC.model.community.forum.ForumTopicItemModel',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		categoryListGridStore: {
			type: 'InfiniteStore',
			url: 'forum/readForumCategoryBrowseView.json',
			model: 'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel',
			autoLoad: false,
			pageSize: 12,
			proxy: {
				extraParams: {
					forumId: '{forumId}'
				}
			}
		},
		categoryDetailStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.forum.ForumTopicItemModel'
		},
		categoryStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.forum.ForumCategoryItemModel'
		},
		memberStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel'
		}
	},

	data: {
		forumId: undefined,
		forumName: null,
		forumLink: null,
		selectedRecord: null,
		forumDetail: null
	}
});