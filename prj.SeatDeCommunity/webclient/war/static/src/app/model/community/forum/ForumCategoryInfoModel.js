/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumCategoryInfoModel', {
	extend: 'SDSC.modelGen.community.forum.ForumCategoryInfoOTOModel',

	requires: [
		'SDSC.modelGen.community.forum.ForumCategoryInfoOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'category/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumCategoryId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.forum.ForumCategoryInfoOTOModel.metadata.forumCategoryId.name

});