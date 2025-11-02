/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 17.12.2018
 */
Ext.define('SDSC.view.community.article.ArticleDetailViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscArticleDetailViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.community.article.ArticleItemOTOModel',
		'SDSC.modelGen.community.member.MemberExtendedInfoOTOModel'
	],

	stores: {},

    data: {
		article: null
    },

	formulas: {
		likeButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'article.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleLikingPermissionLevel.name
		),

		editButtonBehavior: {
			bind: {
				pl: '{article.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleModificationPermissionLevel.name + '}',
				e: '{article._editing}'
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
				pl: '{article.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.articleDeletionPermissionLevel.name + '}',
				e: '{article._editing}'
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
		}
	}
});