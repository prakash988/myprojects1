/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumArticleInfoModel', {
	extend: 'SDSC.modelGen.community.forum.ForumArticleInfoOTOModel',

	requires: [
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.forum.ForumArticleInfoOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'topic/' + Ext.util.Base64.encode(Ext.JSON.encode({
				articleId: this.getId(),
				forumTopicId: this.get(SDSC.modelGen.community.forum.ForumArticleInfoOTOModel.metadata.forumTopicId.name)
			}));
	},

	idProperty: SDSC.modelGen.community.forum.ForumArticleInfoOTOModel.metadata.articleId.name,

	hasOne: {
		name: SDSC.modelGen.community.forum.ForumArticleInfoOTOModel.metadata.author.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	}
});