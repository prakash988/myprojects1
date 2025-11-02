/**
 * ArticleDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 20-12-2018
 */
Ext.define('SDSC.view.community.common.ArticleDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscArticleDialogViewModel',
	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.i18n'
	],

	stores: {
		availableForumListStore: {
			type: 'bcKeyValueStore',
			url: 'forum/readAvailableForumListForNewTopic.json'
		},
		availableForumCategoryListStore: {
			type: 'bcKeyValueStore',
			url: 'forum/readAvailableForumCategoryListForNewTopic.json',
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
				return { forumId: forumId };
			}
		},
		forumCategoryComboBehavior: {
			bind: {
				forumTopicId: '{forumTopicId}',
				forumId: '{forumId}',
				isCategoryNameHidden: '{isCategoryNameHidden}',
				selectedForumId: '{selectedForumId}'
			},
			get: function (data) {
				if (data.isCategoryNameHidden) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN
				}

				if (data.forumTopicId || !data.forumId) {
					return BC.utils.BehaviorUtils.behaviors.READ_ONLY
				}

				return BC.utils.BehaviorUtils.behaviors.ENABLED
			}
		},
		isForumNameHidden: {//need to improve according to the usage
			bind: {
				enableAll: '{enableAll}',
				forumTopicId: '{forumTopicId}',
				isForumDetail: '{isForumDetail}',
				selectedForumId: '{selectedForumId}'
			},
			get: function (data) {
				if (data.enableAll) {
					return !data.enableAll;
				} else if (data.selectedForumId) {
					return true;
				} else if (data.forumTopicId) {
					return true;
				} else {
					return data.isForumDetail
				}
			}
		},
		isCategoryNameHidden: {//need to improve according to the usage
			bind: {
				enableAll: '{enableAll}',
				forumTopicId: '{forumTopicId}',
				isForumDetail: '{isForumDetail}',
				selectedForumId: '{selectedForumId}'
			},
			get: function (data) {
				if (data.enableAll) {
					return !data.enableAll;
				} else if (data.selectedForumId) {
					return false;
				} else if (data.forumTopicId) {
					return true;
				} else {
					return data.isForumDetail
				}
			}
		},
		isTopicNameHidden: {
			bind: {
				enableAll: '{enableAll}',
				forumTopicId: '{forumTopicId}',
				isForumDetail: '{isForumDetail}'
			},
			get: function (data) {
				if (data.enableAll) {
					return !data.enableAll;
				} else if (data.forumTopicId) {
					return true;
				} else {
					return !data.isForumDetail
				}
			}
		}
	},

	data: {
		enableAll: true,
		forumTopicId: null,
		isForumDetail: false,
		//----------------------------------------------
		newArticleText: '',
		articleTextEditing: false,
		forumId: null,
		forumCategoryId: null,
		selectedForumId: null
	}
});