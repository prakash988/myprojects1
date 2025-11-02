/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumCategoryItemModel', {
	extend: 'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel',

	requires: [
		'SDSC.model.community.forum.ForumArticleInfoModel',
		'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'category/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumCategoryId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.forumCategoryId.name,

	hasOne: {
		name: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.lastArticle.name,
		model: 'SDSC.model.community.forum.ForumArticleInfoModel'
	}
});