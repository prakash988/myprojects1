/**
 * Article detail view model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.view.community.article.ArticleDetailViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscArticleDetailViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.community.article.ArticleItemOTOModel',
		'SDSC.modelGen.community.member.MemberExtendedInfoOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {},

	formulas: {

		likeButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'articleData.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleLikingPermissionLevel.name
		),

		editButtonBehavior: {
			bind: {
				pl: '{articleData.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleModificationPermissionLevel.name + '}',
				e: '{articleData._editing}'
			},
			get: function (val) {
				var hidden = val.e || val.pl === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return {
					hidden: hidden,
					disabled: hidden || val.pl !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}
			}
		},

		deleteButtonBehavior: {
			bind: {
				pl: '{articleData.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleDeletionPermissionLevel.name + '}',
				e: '{articleData._editing}'
			},
			get: function (val) {
				var hidden = val.e || val.pl === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return {
					hidden: hidden,
					disabled: hidden || val.pl !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}
			}
		},

		authorHtml: {
			bind: {
				author: '{author}'
			},
			get: function (val) {

				var author = val.author;
				if (!author) {
					return '';
				}

				var mMemberExtendedInfoOTOModel = SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata,
					displayName = author.get(mMemberExtendedInfoOTOModel.displayName.name),
					permissionLevel = author.get(mMemberExtendedInfoOTOModel.memberViewingPermissionLevel.name);

				return BC.EnumMetadata.permissionLevel.constants.ENABLED.name === permissionLevel ? '<a href="javascript:void(0);">' + displayName + "</a>" : displayName;

			}
		},
	},

	data: {
		articleData: undefined,
		author: undefined,
		articleContext: SDSC.EnumMetadata.community.ArticleContext.constants.FORUM.name,
		textSelection: undefined,
		layoutIdent: null
	}
});