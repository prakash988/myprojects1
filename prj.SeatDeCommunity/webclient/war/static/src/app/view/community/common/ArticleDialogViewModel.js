/**
 * ArticleDialog ViewModel
 *
 * @author petr.darbujan
 * @since 09.08.2017
 */
Ext.define('SDSC.view.community.common.ArticleDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscArticleDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'SDSC.i18n'
	],


	stores:{
		availableForumListStore:{
			type: 'bcKeyValueStore',
			url: 'forum/readAvailableForumList.json'
		},
		availableForumCategoryListStore:{
			type: 'bcKeyValueStore',
			url: 'forum/readAvailableForumCategoryList.json',
			remoteFilter: true,
			proxy: {
				extraParams: '{availableForumCategoryListParams}'
			}
		}
	},

	formulas: {
		title: {
			bind: '{forumTopicId}',
			get: function (forumTopicId) {
				return (forumTopicId)
					? SDSC.i18n.text.KEY24
					: SDSC.i18n.text.KEY1
			}
		},
		availableForumCategoryListParams: {
			bind: '{forumId}',
			get: function (forumId) {
				return { forumId: forumId};
			}
		}
	},

	data: {
		forumTopicId: null,
		//----------------------------------------------
		newArticleText: '',
		articleTextEditing: true,
		forumId: null,
		forumCategoryId: null

	}
});