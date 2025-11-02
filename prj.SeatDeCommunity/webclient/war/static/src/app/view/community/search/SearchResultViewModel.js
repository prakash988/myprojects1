/**
 * Search result view model
 *
 * @author simon.kohout
 * @since 26.05.2017
 */
Ext.define('SDSC.view.community.search.SearchResultViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSearchResultViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'SDSC.model.community.forum.ForumArticleSearchResultItemModel',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.search.SearchHistoryItemOTOModel',
		'SDSC.modelGen.community.search.SearchResultViewOTOModel'
	],

	formulas: {
		forumArticleSearchResultBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.community.search.SearchResultViewOTOModel.metadata.viewForumArticleSearchResultPermissionLevel.name, 'searchViewData'),

		memberSearchResultBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.community.search.SearchResultViewOTOModel.metadata.viewMemberSearchResultPermissionLevel.name, 'searchViewData'),

		searchHistoryBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.community.search.SearchResultViewOTOModel.metadata.viewSearchHistoryPermissionLevel.name, 'searchViewData')

	},

	stores: {
		forumArticleStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			model: 'SDSC.model.community.forum.ForumArticleSearchResultItemModel',
			url: 'forum/readForumArticleSearchResult.json',
			pageSize: 12,
			proxy: {
				extraParams: {
					searchPattern: '{searchValue}'
				}
			}
		},
		memberStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.member.MemberInfoModel',
			url: 'member/readMemberSearchResultBrowseView.json',
			tContext: '{tContext}',
			pageSize: 45,
			proxy: {
				extraParams: {
					searchPattern: '{searchValue}'
				}
			}
		},
		searchHistoryStore: {
			type: 'bcStore',
			model: 'SDSC.modelGen.community.search.SearchHistoryItemOTOModel',
			url: 'search/readSearchHistoryQueryBrowseView.json',
			tContext: '{tContext}',
			pageSize: 30
		}
	},

	data: {
		searchViewData: undefined,
		searchParams: undefined
	}
});