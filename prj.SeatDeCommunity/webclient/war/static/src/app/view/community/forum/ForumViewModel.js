/**
 * Forum view model.
 *
 * @author jan.milota
 * @since 07.10.2016
 */
Ext.define('SDSC.view.community.forum.ForumViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscForumViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDSC.modelGen.community.forum.ForumInfoOTOModel',
		'SDSC.modelGen.community.forum.ForumViewOTOModel'
	],

	stores: {

		forumItemStore: {
			type: 'bcStore',
			model: 'SDSC.modelGen.community.forum.ForumInfoOTOModel',
			autoLoad: true,
			proxy: {
				type: 'memory',
				// The data are in the proxy so we can reload the store and refresh the order of the records easily
				data: '{forumData.' + SDSC.modelGen.community.forum.ForumViewOTOModel.metadata.forumList.name + '}'
			}
		}
	},

	formulas: {

		createButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'forumData.' + SDSC.modelGen.community.forum.ForumViewOTOModel.metadata.forumCreationPermissionLevel.name
		),

		forumOrderingButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'forumData.' + SDSC.modelGen.community.forum.ForumViewOTOModel.metadata.forumListOrderingPermisssionLevel.name
		)
	},

	data: {
		forumId: undefined,
		forumData: undefined,
		newForumName: undefined,
		newCategoryName: undefined,
		newCategoryForumId: undefined,
		searchParams: {
			searchMembers: false,
			searchForumArticles: true
		}
	}
});