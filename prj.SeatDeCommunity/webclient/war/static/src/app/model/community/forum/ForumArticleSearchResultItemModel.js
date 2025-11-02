/**
 * Forum article search result model
 *
 * @author simon.kohout
 * @since 29.05.2017
 */
Ext.define('SDSC.model.community.forum.ForumArticleSearchResultItemModel', {
	extend: 'SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel',

	requires: [
		'Ext.util.Base64',
		'SDSC.model.community.forum.ForumCategoryInfoModel',
		'SDSC.model.community.forum.ForumInfoModel',
		'SDSC.model.community.forum.ForumTopicInfoModel',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel'
	],

	toUrl: function () {
		/**
		 * @type {SDSC.model.community.forum.ForumTopicInfoModel}
		 */
		var forumTopic = this.getForumTopic();

		return 'topic/' + Ext.util.Base64.encode(Ext.JSON.encode({
			articleId: this.getId(),
			forumTopicId: forumTopic.getId()
		}));
	},

	idProperty: SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.articleId.name,

	hasOne: [{
		name: SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.author.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	}, {
		name: SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.forum.name,
		model: 'SDSC.model.community.forum.ForumInfoModel'
	}, {
		name: SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.forumCategory.name,
		model: 'SDSC.model.community.forum.ForumCategoryInfoModel'
	}, {
		name: SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.forumTopic.name,
		model: 'SDSC.model.community.forum.ForumTopicInfoModel'
	}
	]


});