/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 13.12.2018
 */
Ext.define('SDSC.community.widgets.forum.ForumTopicDetailWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscForumTopicDetailWidgetViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.model.community.article.ArticleItemModel',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		articleStore: {
			type: 'InfiniteStore',
			url: 'forum/readArticleBrowseView.json',
			model: 'SDSC.model.community.article.ArticleItemModel',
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
		forumTopicId: null,
		articleRecordPosition: null,
		topicData: null
	}
});