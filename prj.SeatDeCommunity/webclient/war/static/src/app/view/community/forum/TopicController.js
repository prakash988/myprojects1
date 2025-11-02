/**
 * Topic controller.
 *
 * @author jan.milota
 * @since 21.10.2016
 */
Ext.define('SDSC.view.community.forum.TopicController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTopicController',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.util.History',
		'SDSC.model.community.forum.ForumTopicViewModel',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	onActivate: function () {

		var me = this,
			vm = me.getViewModel();

		me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/visitTopic.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('forumTopicId')
				}
			})
			.then(function (result) {
				return result.success ? me.onRefresh() : Ext.Deferred.rejected(result);
			})
			.then(function () {
				vm.set('scrollTarget', vm.get('articleId'));
				vm.set('articleId', null);
			})
			.done();
	},

	onRefresh: function (viewOnly) {

		var v = this.getView(),
			vm = this.getViewModel();

		if (!v.rendered) {
			v.on({ render: this.onRefresh, scope: this, single: true });
			return;
		}

		v.setLoading();
		vm.set('scrollTarget', null);

		return BC.utils.RequestUtils
			.ajax({
				url: 'forum/readTopicView.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('forumTopicId'),
					articleId: vm.get('articleId'),
					recordCount: vm.get('pageSize')
				}
			})
			.then(function (result) {

				/** @type {SDSC.community.forum.ForumTopicViewOTO} */
				var data = result.data;

				if (result.success && data) {

					vm.set('topicData', new SDSC.model.community.forum.ForumTopicViewModel(data));

					return viewOnly === true ?
						Ext.Deferred.resolved() :
						data.articleRecordPosition ?
							vm.getStore('articleStore').loadPage(data.articleRecordPosition.page || 1) :
							vm.getStore('articleStore').reload();
				}
			})
			.always(v.setLoading.bind(v, false));
	},

	onDeactivate: function () {
		var vm = this.getViewModel();
		if (vm) {
			vm.getStore('articleStore').each(function (item) {
				item.cancelEdit();
			});
		}
	},

	onToggleFavourite: function () {
		var vm = this.getViewModel();
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicFavouriteFlag.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData').getId()
				}
			});
	},

	onToggleNotification: function () {
		var vm = this.getViewModel();
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicNotification.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('topicData').getId()
				}
			});
	},

	onCreateArticleButtonClick: function () {
		var vm = this.getViewModel();
		vm.set('newArticleText', null);
		vm.set('articleTextEditing', true);
		vm.set('imageFile', null);
		vm.set('imageCropData', null);
		this.getView().getArticleDialog().show();
	},

	onCreateArticle: function () {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getArticleDialog(),
			/** @type {SDSC.community.forum.NewForumArticleITO} */
			params = {};

		v.setLoading();
		dlg.setLoading();

		Ext.suspendLayouts();
		vm.set('articleTextEditing', false);
		vm.notify();

		params.forumTopicId = vm.get('forumTopicId');
		params.articleText = vm.get('newArticleText');

		if (!params.articleText) {
			BC.utils.MessageUtils.showWarning(SDSC.i18n.text.KEY71);
			vm.set('articleTextEditing', true);
			Ext.resumeLayouts();
			v.setLoading(false);
			dlg.setLoading(false);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/createArticle.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					Ext.resumeLayouts();
					me.onRefresh().done();
				}
				else {
					vm.set('articleTextEditing', true);
				}
			}, vm.set.bind(vm, 'articleTextEditing', false))
			.always(function () {
				v.setLoading(false);
				dlg.setLoading(false);
			})
			.done();
	},

	onCreateArticleCancel: function () {
		var vm = this.getViewModel();
		this.getView().getArticleDialog().hide();
		vm.set('articleTextEditing', false);
	},

	onBeforeImageCropDialogShow: function () {
		this.getView().getArticleDialog().hide();
	},

	onImageCropDialogHide: function () {
		this.getView().getArticleDialog().show();
	},

	onTogglePin: function () {

		var me = this,
			vm = me.getViewModel();

		me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
			url: 'forum/toggleTopicPin.json',
			tContext: vm.get('tContext'),
			params: {
				forumTopicId: vm.get('forumTopicId'),
				changeTimestamp: vm.get('topicData').get(SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.changeTimestamp.name)
			}
		})
			.then(function (result) {
				if (result.success) {
					me.onRefresh(true).done();
				}
			})
			.done();
	},

	onToggleActivity: function () {

		var me = this,
			vm = me.getViewModel();

		me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicActivity.json',
				tContext: vm.get('tContext'),
				params: {
					forumTopicId: vm.get('forumTopicId'),
					changeTimestamp: vm.get('topicData').get(SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh(true).done();
				}
			})
			.done();
	},

	onEnableVisibility: function () {
		this.getView().getVisibilityDialog().hide();
		this.doToggleVisibility(true);
	},

	onCancelEnableVisibility: function () {
		this.getView().getVisibilityDialog().hide();
	},

	onToggleVisibility: function () {

		var me = this,
			vm = me.getViewModel(),
			topicData = vm.get('topicData'),
			mForumTopicViewOTOModel = SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata;

		if (topicData.get(mForumTopicViewOTOModel.visible.name)) {
			this.doToggleVisibility(false);
		}
		else {
			this.getView().getVisibilityDialog().show();
		}
	},

	doToggleVisibility: function (visible) {

		var me = this,
			vm = me.getViewModel(),
			topicData = vm.get('topicData'),
			mForumTopicViewOTOModel = SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata,
			/** @type {SDSC.community.common.ChangedVisibilityITO} */
			ito = {};

		me.getView().setLoading();

		ito.dataId = topicData.getId();
		ito.changeTimestamp = topicData.get(mForumTopicViewOTOModel.changeTimestamp.name);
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
					me.onRefresh(true).done();
				}
			})
			.done();
	},

	onDelete: function () {

		var me = this;

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.setLoading();
				me.getViewModel().get('topicData')
					.erase()
					.then(function (result) {
						if (result.success) {
							v.destroy();
							Ext.util.History.back();
						}
					})
					.done();
			}
		});
	},

	onQuote: function (cmp, selectedText, author, changeDate) {

		var vm = this.getViewModel(),
			mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata;

		if (vm.get('topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumArticleCreationPermissionLevel.name) !==
			BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.utils.MessageUtils.showWarning(SDSC.i18n.text.KEY55);
			return;
		}

		vm.set('newArticleText',
			'<a href="#' + author.toUrl() + '">' + author.get(mMemberInfoOTOModel.displayName.name) + '</a> ' + SDSC.i18n.text.KEY48 + ' ' +
			BC.utils.DateUtils.formatDate(changeDate, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds) + ':' +
			'<blockquote>' + (selectedText || '').replace(/(?:\r\n|\r|\n)/g, '<br/>') + '</blockquote>'
		);
		vm.set('articleTextEditing', true);

		this.getView().getArticleDialog().show();
	}
});
