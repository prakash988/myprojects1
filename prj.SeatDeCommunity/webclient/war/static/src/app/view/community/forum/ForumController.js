/**
 * Forum controller.
 *
 * @author jan.milota
 * @since 03.10.2016
 */
Ext.define('SDSC.view.community.forum.ForumController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumController',

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.forum.ForumInfoOTOModel',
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
				url: 'forum/readForumView.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success && result.data) {
					vm.set('forumData', result.data);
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

	onForumItemsOrderButtonClick: function () {
		this.getView().getForumOrderingDialog().show();
	},

	onForumItemsOrder: function () {

		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getForumOrderingDialog(),
			idName = SDSC.modelGen.community.forum.ForumInfoOTOModel.metadata.forumId.name,
			ids = [];

		dlg.setLoading();

		vm.getStore('forumItemStore').each(function (record) {
			ids.push(record.get(idName));
		});

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/orderForumList.json',
				tContext: vm.get('tContext'),
				params: {
					forumIds: Ext.JSON.encode(ids)
				}
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					me.onRefresh();
				}
			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onForumItemsOrderCancel: function () {
		this.getView().getForumOrderingDialog().hide();
		this.getViewModel().getStore('forumItemStore').reload();
	},

	onCreateForumButtonClick: function () {
		this.getView().getForumDialog().show();
	},

	onCreateForum: function () {

		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getForumDialog(),
			/** @type {SDSC.community.forum.NewForumITO} */
			ito = {};

		dlg.setLoading();

		ito.forumName = vm.get('newForumName');

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/createForum.json',
				tContext: vm.get('tContext'),
				params: ito
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					me.onRefresh();
				}
			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCreateForumCancel: function () {
		this.getView().getForumDialog().hide();
	},

	onCreateCategoryButtonClick: function () {
		this.getView().getCategoryDialog().show();
	},

	onCreateCategory: function () {

		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getCategoryDialog(),
			/** @type {SDSC.community.forum.NewForumCategoryITO} */
			ito = {};

		dlg.setLoading();

		ito.forumId = vm.get('newCategoryForumId');
		ito.forumCategoryName = vm.get('newCategoryName');

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/createCategory.json',
				tContext: vm.get('tContext'),
				params: ito
			})
			.then(function (result) {
				if (result.success) {
					dlg.hide();
					me.onRefresh();
				}
			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCreateCategoryCancel: function () {
		this.getView().getCategoryDialog().hide();
	},

	onForumActivityToggle: function (forumId, changeTimestamp) {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumActivity.json',
				tContext: vm.get('tContext'),
				params: {
					forumId: forumId,
					changeTimestamp: changeTimestamp
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			})
			.done();
	},

	onForumVisibilityToggle: function (forumId, changeTimestamp) {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumVisibility.json',
				tContext: vm.get('tContext'),
				params: {
					forumId: forumId,
					changeTimestamp: changeTimestamp
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
				else {
					v.setLoading(false);
				}
			})
			.done();
	},

	onForumDelete: function (forumId, changeTimestamp) {

		var me = this;

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.setLoading();
				BC.utils.RequestUtils
					.ajax({
						url: 'forum/deleteForum.json',
						tContext: me.getViewModel().get('tContext'),
						params: {
							forumId: forumId,
							changeTimestamp: changeTimestamp
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onRefresh();
						}
						else {
							v.setLoading(false);
						}
					})
					.done();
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