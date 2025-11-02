/**
 * ForumArticleInfoText
 *
 * @author petr.darbujan
 * @since 04.02.2019
 */
Ext.define('SDSC.component.forum.ForumArticleInfoText', {
	extend: 'Ext.Component',
	alias: 'widget.sdscForumArticleInfoText',


	requires: [
		'BC.utils.LinkUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel'
	],

	config:{

		/**
		 * @cfg {SDSC.model.community.forum.ForumArticleSearchResultItemModel}
		 */
		forumArticleSearchResultItem: null

	},

	/**
	 * @param {SDSC.model.community.forum.ForumArticleSearchResultItemModel} forumArticleSearchResultItem
	 */
	updateForumArticleSearchResultItem: function (forumArticleSearchResultItem) {
		var text = '';
		text += forumArticleSearchResultItem.get(SDSC.modelGen.community.forum.ForumArticleSearchResultItemOTOModel.metadata.text.name);
		text += ' [ ';
		text += BC.utils.LinkUtils.generateLink(
			SDSC.i18n.text.KEY50,
			this.lookupController().redirectTo.bind(null, forumArticleSearchResultItem));
		text += ' ] <br>';

		this.setHtml(text);
	}
});