/**
 * Category view model.
 *
 * @author jan.milota
 * @since 18.10.2016
 */
Ext.define('SDSC.view.community.forum.CategoryViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscCategoryViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel'
	],

	formulas: {

		createButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumTopicCreationPermissionLevel.name
		),
		pinToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryPinTogglingPermissionLevel.name
		),
		activityToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryActivityTogglingPermissionLevel.name
		),
		visibilityToggleButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryVisibilityTogglingPermissionLevel.name
		),
		deleteButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryDeletionPermissionLevel.name
		)
	},

	data: {
		forumCategoryId: undefined,
		categoryData: undefined,
		newTopicName: undefined,
		newTopicArticleText: undefined,
		articleTextEditing: false,
		searchParams: {
			searchMembers: false,
			searchForumArticles: true
		}
	}
});