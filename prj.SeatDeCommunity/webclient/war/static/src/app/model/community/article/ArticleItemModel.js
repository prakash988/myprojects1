/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.article.ArticleItemModel', {
	extend: 'SDSC.modelGen.community.article.ArticleItemOTOModel',

	requires: [
		'BC.data.AjaxProxy',
		'BC.data.JsonReader',
		'BC.data.JsonWriter',
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.article.ArticleItemOTOModel'
	],

	mixins: ['BC.data.mixin.EditingFieldMixin'],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'topic/' + Ext.util.Base64.encode(Ext.JSON.encode({ articleId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleId.name,

	hasOne: {
		name: SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.author.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	},

	proxy: {
		type: 'bcAjaxProxy',
		reader: 'bcJsonReader',
		writer: {
			type: 'bcJsonWriter',
			dataExtractors: {
				update: function (record) {
					var mArticleItemOTOModel = SDSC.modelGen.community.article.ArticleItemOTOModel.metadata,
						/** @type {SDSC.community.article.ChangedArticleITO} */
						result = {};
					result.articleId = record.getId();
					result.changeTimestamp = record.get(mArticleItemOTOModel.changeTimestamp.name);
					result.articleText = record.get(mArticleItemOTOModel.text.name);
					return result;
				},
				destroy: function (record) {
					return {
						articleId: record.getId(),
						changeTimestamp: record.get(SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.changeTimestamp.name)
					};
				}
			}
		},
		idParam: SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleId.name,
		api: {
			read: 'article/readArticleItem.json',
			destroy: 'article/deleteArticle.json',
			update: 'article/updateArticle.json'
		}
	}
});