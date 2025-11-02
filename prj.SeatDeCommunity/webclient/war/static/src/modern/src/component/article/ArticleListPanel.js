/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 23.04.2019
 */
Ext.define('SDSC.component.article.ArticleListPanel', {
	extend: 'Ext.dataview.Component',
	alias: 'widget.sdscArticleListPanel',

	requires: [
		'SDSC.view.community.article.ArticleDetail',
		'SDSC.component.article.ArticleNavigationModel'
	],

	plugins: {
		sdscPageSizeLoadingPlugin: true
	},

	itemTpl: '',

	navigationModel: {
		type: 'articlelist'
	},

	/**
	 * @event articleReplyPrepared
	 * Fires whenever article should be created
	 *
	 * @param {String} articleText text
	 */

	config: {
		/** @type {SDSC.common.RecordPositionInResultSetOTO||null} */
		articleRecordPosition: null
	},


	updateArticleRecordPosition: function (articleRecordPosition) {
		if (!articleRecordPosition) {
			return;
		}

		var me = this,
			store = me.getStore();

		if (store) {
			this.appendLoadEvent(this.getStore(), articleRecordPosition);
		} else {
			this.on({
				storechange: function (cmp, store) {
					me.appendLoadEvent(store, articleRecordPosition);
				},
				single: true
			});
		}
	},

	appendLoadEvent: function (store, recordPosition) {
		if (!store || !recordPosition) {
			return;
		}

		if (recordPosition && recordPosition.isRecordFound) {
			if (recordPosition.page > store.currentPage) {
				store.on({
					'load': function () {
						if (recordPosition && recordPosition.isRecordFound) {
							var total = store ? store.getTotalCount() : null;
							if (!(total === null ? false : total <= (store.currentPage * store.getPageSize()))) {
								if (recordPosition.page > store.currentPage) {
									store.nextPage({ addRecords: true });
								}
							}
						}
					}
				});
			}
		}
	},

	itemConfig: {
		xtype: 'sdscArticleDetail',
		cls: 'article_detail_body',
		bind: {
			article: '{record}',
			layoutIdent: '{layoutIdent}'
		},
		listeners: {
			painted: function (cmp) {
				var article = cmp.getArticle(),
					parent = cmp.up('sdscArticleListPanel');
				if (!parent) {
					return;
				}

				/** @type {SDSC.common.RecordPositionInResultSetOTO||null} */
				var articleRecordPosition = parent.getArticleRecordPosition();

				if (article && articleRecordPosition && article.id === articleRecordPosition.recordId) {
					document.getElementById(cmp.id).scrollIntoView();
					parent.setArticleRecordPosition(null);
				}
			},
			articleReplyPrepared: function (cmp, articleText) {
				var parent = cmp.up('sdscArticleListPanel');
				parent.fireEvent('articleReplyPrepared', articleText);
			},
			articleDeletion: function (cmp, record) {
				var parent = cmp.up('sdscArticleListPanel'),
					store = parent.getStore();

				if (record) {
					store.remove(record);
					parent.fireEvent('articleDeleted');
				}
			}
		}
	}
});