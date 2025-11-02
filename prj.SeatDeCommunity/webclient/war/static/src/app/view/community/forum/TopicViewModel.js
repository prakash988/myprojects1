/**
 * Topic view model.
 *
 * @author jan.milota
 * @since 21.10.2016
 */
Ext.define('SDSC.view.community.forum.TopicViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscTopicViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'SDSC.model.community.article.ArticleItemModel',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel'
	],

	stores: {

		articleStore: {
			type: 'bcStore',
			url: 'forum/readArticleBrowseView.json',
			model: 'SDSC.model.community.article.ArticleItemModel',
			tContext: '{tContext}',
			pageSize: '{pageSize}',
			proxy: {
				extraParams: {
					forumTopicId: '{forumTopicId}'
				}
			}
		}
	},

	formulas: {

		createButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumArticleCreationPermissionLevel.name
		),
		pinToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicPinTogglingPermissionLevel.name
		),
		activityToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicActivityTogglingPermissionLevel.name
		),
		visibilityToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicVisibilityTogglingPermissionLevel.name
		),
		deleteButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicDeletionPermissionLevel.name
		)
	},

	data: {
		pageSize: 20,

		forumTopicId: undefined,
		articleId: undefined,
		topicData: undefined,
		newArticleText: undefined,
		scrollTarget: undefined,
		newVisibleSince: undefined,
		searchParams: {
			searchMembers: false,
			searchForumArticles: true
		}
	}
});