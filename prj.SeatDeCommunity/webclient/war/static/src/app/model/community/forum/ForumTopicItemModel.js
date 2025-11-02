/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumTopicItemModel', {
	extend: 'SDSC.modelGen.community.forum.ForumTopicItemOTOModel',

	requires: [
		'SDSC.model.community.forum.ForumArticleInfoModel',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'topic/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumTopicId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.forumTopicId.name,

	hasOne: {
		name: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.lastArticle.name,
		model: 'SDSC.model.community.forum.ForumArticleInfoModel'
	}
});