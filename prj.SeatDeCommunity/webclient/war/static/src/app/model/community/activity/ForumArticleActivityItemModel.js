// Generated on 06.12.2016 09:53:09

Ext.define('SDSC.model.community.activity.ForumArticleActivityItemModel', {
	extend: 'SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel',

	requires: [
		'SDSC.model.community.forum.ForumArticleInfoModel',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel'
	],

	hasOne: [{
		name: SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel.metadata.member.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	}, {
		name: SDSC.modelGen.community.activity.ForumArticleActivityItemOTOModel.metadata.articleInfo.name,
		model: 'SDSC.model.community.forum.ForumArticleInfoModel'
	}]
});