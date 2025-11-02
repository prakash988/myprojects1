/**
 * Forum Category Widget ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 19-12-2018
 */
Ext.define('SDSC.community.widgets.forum.category.ForumCategoryDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscForumCategoryDetailWidgetViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'SDSC.model.community.forum.ForumInfoModel',
		'SDSC.model.community.forum.ForumTopicItemModel',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		forumCategoryGridStore: {
			type: 'InfiniteStore',
			url: 'forum/readForumTopicBrowseView.json',
			model: 'SDSC.modelGen.community.forum.ForumTopicItemOTOModel',
			autoLoad: false,
			pageSize: 12,
			proxy: {
				extraParams: {
					forumCategoryId: '{forumCategoryId}'
				}
			}
		},
		forumStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.forum.ForumInfoModel'
		},
		categoryDetailStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.forum.ForumTopicItemModel'
		},
		memberStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel'
		}
	},

	data: {
		categoryDetail: null,
		forumCategoryId: undefined,
		forumName: null,
		forumCategoryName: null,
		forumLink: null,
		forumItemLink: null,
		selectedRecord: null
	}
});