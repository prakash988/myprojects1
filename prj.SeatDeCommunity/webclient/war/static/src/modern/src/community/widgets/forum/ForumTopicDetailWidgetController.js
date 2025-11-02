/**
 *
 * @author adam.dressler
 * @since 13.12.2018
 */
Ext.define('SDSC.community.widgets.forum.ForumTopicDetailWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumTopicDetailWidgetController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Base64',
		'Ext.util.History',
		'SDSC.i18n',
		'SDSC.model.community.forum.ForumTopicViewModel',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel'
	],

	onWidgetInit: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			viewParams = this.getView().getViewParams() || {},
			layoutIdent = this.getView().layoutIdent;

		viewParams.recordCount = 20;
		vm.set('layoutIdent', layoutIdent);
		vm.set('showVerticalMenu', layoutIdent !== 2);

		if (!view.rendered) {
			view.on({ render: me.onWidgetInit, scope: me, single: true });
			return;
		}

		// view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/readForumTopicDetail.json',
				tContext: vm.get('tContext'),
				params: viewParams
			})
			.then(function (result) {
				/** @type {SDSC.community.forum.ForumTopicViewOTO} */
				var data = result.data;
				if (result.success && data) {
					me.visitTopic(data.forumTopicId)
					vm.set('topicData', data);
					vm.set('forumTopicId', data.forumTopicId);
					vm.notify();

					vm.getStore('articleStore').reload();
					vm.set('articleRecordPosition', data.articleRecordPosition);

					vm.set('forumsLink', BC.utils.LinkUtils.generateLink(SDSC.i18n.text.FOREN, function () {
						me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, true);
					}));

					if (data.forum) {
						vm.set('forumLink', BC.utils.LinkUtils.generateLink(data.forum.forumName, function () {
							me.redirectTo('forum/' + Ext.util.Base64.encode(Ext.JSON.encode({
								forumId: data.forum.forumId
							})), true);
						}))
					}

					if (data.forumCategory) {
						vm.set('forumCategoryLink', BC.utils.LinkUtils.generateLink(data.forumCategory.forumCategoryName, function () {
							me.redirectTo('category/' + Ext.util.Base64.encode(Ext.JSON.encode({
								forumCategoryId: data.forumCategory.forumCategoryId
							})), true);
						}))
					}

				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))
			.done();
	},

	visitTopic: function(forumTopicId) {
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/visitTopic.json',
				params: {
					forumTopicId: forumTopicId
				}
			})
			.then()
			.done();
	},

	onToggleFavourite: function (btn) {
		var v = this.getView(),
			vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicFavouriteFlag.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData.forumTopicId')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('topicData.favourite', !vm.get('topicData.favourite'));
					v.viewRefreshFn();
				}
			})
			.done();
	},

	onToggleNotification: function () {
		var vm = this.getViewModel();
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicNotification.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData.forumTopicId')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('topicData.notified', !vm.get('topicData.notified'));
				}
			})
			.done();
	},

	onCreateArticleButtonClick: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			dlg = v.getArticleDialog();

		dlg.getViewModel().set('forumTopicId', vm.get('topicData.forumTopicId'));
		dlg.getViewModel().set('enableAll', false);
		dlg.getViewModel().set('isForumDetail', true);

		dlg.addListener('datachanged', function () {
			v.fireEvent('onWidgetInit');
		});

		dlg.show();
	},

	onTogglePin: function () {
		var me = this,
			vm = me.getViewModel();

		// me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicPin.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData.forumTopicId'),
					changeTimestamp: vm.get('topicData.changeTimestamp')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
					vm.set('topicData.pinned', !vm.get('topicData.pinned'));
				}
			})
			.done();
	},


	onToggleActivity: function () {
		var me = this,
			vm = me.getViewModel();

		// me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicActivity.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData.forumTopicId'),
					changeTimestamp: vm.get('topicData.changeTimestamp')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
				}
			})
			.done();
	},

	onToggleVisibility: function () {
		var me = this,
			vm = me.getViewModel(),
			isVisible = vm.get('topicData.visible'),
			dlg = this.getView().down('bcDialogWindow');

		if (isVisible) {
			this.doToggleVisibility(false);
		} else {
			this.onShowDialog();
			// dlg.center();
		}
	},

	onShowDialog: function () {
		var view = this.getView(),
			dialog = this.dialog;

		if (!dialog) {
			dialog = Ext.apply({
				ownerCmp: view
			}, view.dialog);

			this.dialog = dialog = Ext.create(dialog);
		}

		dialog.show();
	},

	onEnableVisibility: function () {
		this.dialog.hide();
		this.doToggleVisibility(true);
	},

	onCancelEnableVisibility: function () {
		this.dialog.hide();
	},

	doToggleVisibility: function (visible) {
		var me = this,
			vm = me.getViewModel(),
			/** @type {SDSC.community.common.ChangedVisibilityITO} */
			ito = {};

		// me.getView().setLoading();

		ito.dataId = vm.get('topicData.forumTopicId');
		ito.changeTimestamp = vm.get('topicData.changeTimestamp');
		ito.visible = visible;
		ito.visibleSince = vm.get('newVisibleSince') || null;

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicVisibility.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(ito)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('newVisibleSince', null);
					me.onWidgetInit();
				}
			})
			.done();
	},

	// onArticleStoreLoad: function (store) {
	// 	var me = this,
	// 		articlesPanel = this.getView().down('#articlesPanel'),
	// 		articleId = this.getView().getViewParams() && this.getView().getViewParams().articleId,
	// 		loadNextButton = this.loadNextButton,
	// 		storeTotalItemCount = store.currentPage === 1 ? store.count() : ((store.currentPage - 1) * store.pageSize) + store.count(),
	// 		articleElementId;
	//
	// 	if (store.currentPage === 1) {
	// 		articlesPanel.removeAll();
	// 	}
	//
	// 	store.getData().each(function (article) {
	// 		var articleDetail = articlesPanel.add({
	// 			xtype: 'sdscArticleDetail',
	// 			articleId: article.get('articleId'),
	// 			article: article,
	// 			layoutIdent: me.getViewModel().get('layoutIdent'),
	// 			cls: 'article_detail_body'
	// 		});
	//
	// 		articlesPanel.add({
	// 			html: '<div style="background-color: #eff2f0; height: 6px; width: 1000px"> </div>'
	// 		});
	//
	// 		if (article.getId() === articleId) {
	// 			articleElementId = articleDetail.id;
	// 			articleDetail.on('painted', function () {
	// 				document.getElementById(articleElementId).scrollIntoView();
	// 				me.getView().getViewParams().articleId = null;
	// 			})
	// 		}
	// 	});
	//
	// 	if (articleId && !articleElementId) {
	// 		store.nextPage();
	// 	}
	//
	// 	if (storeTotalItemCount < store.totalCount) {
	// 		loadNextButton = articlesPanel.add({
	// 			xtype: 'button',
	// 			ui: 'action round',
	// 			text: SDSC.i18n.text.MEHR_LADEN___,
	// 			handler: function () {
	// 				store.nextPage();
	// 				loadNextButton.destroy();
	// 			}
	// 		});
	// 		this.loadNextButton = loadNextButton
	// 	} else {
	// 		loadNextButton && loadNextButton.destroy();
	// 	}
	// },

	onDelete: function () {
		var me = this;
		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				// v.setLoading();
				Ext.create('SDSC.model.community.forum.ForumTopicViewModel', me.getViewModel().get('topicData'))
					.erase()
					.then(function (result) {
						if (result.success) {
							v.destroy();
							Ext.util.History.back();
						}
					});
			}
		});
	},

	/**
	 * @param {String} articleText
	 */
	onArticleReply: function (articleText) {
		var v = this.getView(),
			vm = this.getViewModel(),
			dlg = v.getArticleDialog();

		dlg.getViewModel().set('forumTopicId', vm.get('topicData.forumTopicId'));
		dlg.getViewModel().set('enableAll', false);
		dlg.getViewModel().set('isForumDetail', true);
		dlg.getViewModel().set('newArticleText', articleText);


		dlg.addListener('datachanged', function () {
			v.fireEvent('onWidgetInit');
		});

		dlg.show();
	}
});
