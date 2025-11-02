/**
 * Catgory controller.
 *
 * @author jan.milota
 * @since 18.10.2016
 */
Ext.define('SDSC.view.community.forum.CategoryController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCategoryController',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.util.History',
		'SDSC.model.community.forum.ForumCategoryViewModel',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel'
	],

	onRefresh: function () {

		var v = this.getView(),
			vm = this.getViewModel();

		if (!v.rendered) {
			v.on({ render: this.onRefresh, scope: this, single: true });
			return;
		}

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/readCategoryView.json',
				tContext: vm.get('tContext'),
				params: {
					forumCategoryId: vm.get('forumCategoryId')
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					vm.set('categoryData', new SDSC.model.community.forum.ForumCategoryViewModel(result.data));
					// Notify here so the loading mask is shown throughout the whole reconfiguration process
					vm.notify();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onItemDoubleClick: function (grid, record) {
		this.redirectTo(record, false);
	},

	onCreateTopicButtonClick: function () {
		var vm = this.getViewModel();
		vm.set('newTopicName', null);
		vm.set('newTopicArticleText', null);
		vm.set('articleTextEditing', true);
		this.getView().getTopicDialog().show();
	},

	onCreateTopic: function () {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getTopicDialog(),
			/** @type {SDSC.community.forum.NewForumTopicITO} */
			params = {};

		v.setLoading();
		dlg.setLoading();

		Ext.suspendLayouts();
		vm.set('articleTextEditing', false);
		vm.notify();

		params.forumCategoryId = vm.get('forumCategoryId');
		params.forumTopicName = vm.get('newTopicName');
		params.articleText = vm.get('newTopicArticleText');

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
				url: 'forum/createTopic.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					Ext.resumeLayouts();
					me.onRefresh();
				}
			})
			.always(function () {
				v.setLoading(false);
				dlg.setLoading(false);
			})
			.done();
	},

	onCreateTopicCancel: function () {
		this.getView().getTopicDialog().hide();
	},

	onBeforeImageCropDialogShow: function () {
		this.getView().getTopicDialog().hide();
	},

	onImageCropDialogHide: function () {
		this.getView().getTopicDialog().show();
	},

	onTogglePin: function () {

		var me = this,
			vm = me.getViewModel();

		me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleCategoryPin.json',
				tContext: vm.get('tContext'),
				params: {
					forumCategoryId: vm.get('forumCategoryId'),
					changeTimestamp: vm.get('categoryData').get(SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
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
				url: 'forum/toggleCategoryActivity.json',
				tContext: vm.get('tContext'),
				params: {
					forumCategoryId: vm.get('forumCategoryId'),
					changeTimestamp: vm.get('categoryData').get(SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
			})
			.done();
	},

	onToggleVisibility: function () {

		var me = this,
			vm = me.getViewModel();

		me.getView().setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleCategoryVisibility.json',
				tContext: vm.get('tContext'),
				params: {
					forumCategoryId: vm.get('forumCategoryId'),
					changeTimestamp: vm.get('categoryData').get(SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.changeTimestamp.name)
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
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
				me.getViewModel().get('categoryData')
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

	onToggleTopicFavourite: function (grid, record) {
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicFavouriteFlag.json',
				tContext: this.getViewModel().get('tContext'),
				params: {
					forumTopicId: record.getId()
				}
			})
			.then(function (result) {
				if (result.success) {
					var mForumTopicItemOTOModel = SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata;
					record.set(mForumTopicItemOTOModel.favourite.name, !record.get(mForumTopicItemOTOModel.favourite.name), { dirty: false });
				}
			})
			.done();
	},

	onToggleTopicNotification: function (grid, record) {
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleTopicNotification.json',
				tContext: this.getViewModel().get('tContext'),
				params: {
					forumTopicId: record.getId()
				}
			})
			.then(function (result) {
				if (result.success) {
					var mForumTopicItemOTOModel = SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata;
					record.set(mForumTopicItemOTOModel.notified.name, !record.get(mForumTopicItemOTOModel.notified.name), { dirty: false });
				}
			})
			.done();
	}
});
