/**
 * ForumListController
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumListController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.MessageUtils',
		'Ext.util.Base64',
		'SDSC.view.community.common.ArticleDialog'
	],

	uses: [
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.forum.ForumItemOTOModel'
	],

	onRefresh: function () {
		this.getStore('forumListStore').reload()
		//this.getView().down('componentdataview').getStore().reload();
	},

	/**
	 * @param {BC.data.GridStore}store
	 * @param {SDSC.community.forum.ForumBrowseViewOTO} responseData
	 */
	onForumListStoreResponseData: function (store, responseData) {
		var vm = this.getViewModel();

		vm.set('forumCreationPermissionLevel', responseData ? responseData.data.forumCreationPermissionLevel : BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
		vm.set('forumListOrderingPermissionLevel', responseData ? responseData.forumListOrderingPermissionLevel : BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
		vm.set('forumTopicCreationPermissionLevel', responseData ? responseData.forumTopicCreationPermissionLevel : BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
	},

	/**
	 * @param {SDSC.component.CircleIconButton} button
	 */
	onForumDetail: function (button) {
		var record = button.lookupViewModel().get('record');

		this.redirectTo(record, true);
	},

	/**
	 * @param {SDSC.component.CircleIconButton} button
	 */
	onToggleActivity: function (button) {
		var me = this,
			m = SDSC.modelGen.community.forum.ForumItemOTOModel.metadata,
			record = button.lookupViewModel().get('record'),
			params = {
				forumId: record.getId(),
				changeTimestamp: record.get(m.changeTimestamp.name)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumActivity.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && Ext.isObject(result.data)) {
					record.set(result.data);
				}
			})
			.done();
	},

	/**
	 * @param {SDSC.component.CircleIconButton} button
	 */
	onToggleForumVisibility: function (button) {
		var me = this,
			record = button.lookupViewModel().get('record'),
			params = {
				forumId: record.getId(),
				changeTimestamp: record.get(SDSC.modelGen.community.forum.ForumItemOTOModel.metadata.changeTimestamp.name)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumVisibility.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && Ext.isObject(result.data)) {
					record.set(result.data);
				}
			})
			.done();
	},

	/**
	 * @param {SDSC.component.CircleIconButton} button
	 */
	onForumDelete: function (button) {
		var me = this,
			/** @type {SDSC.model.community.forum.ForumItemModel} */
			record = button.lookupViewModel().get('record');

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'forum/deleteForum.json',
						tContext: me.getViewModel().get('tContext'),
						params: {
							forumId: record.getId(),
							changeTimestamp: record.get(SDSC.modelGen.community.forum.ForumItemOTOModel.metadata.changeTimestamp.name)
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onRefresh();
						}
					})
					.always(v.unmask, v)
					.done();
			}
		});
	},

	onForumCreate: function (button) {
		var me = this,
			vm = me.getViewModel(),
			dlg = button.up('bcDialogWindow'),
			/** @type {SDSC.community.forum.NewForumITO} */
			ito = {};

		if (!dlg.down('bcFormPanel').isValid()) {
			return;
		}

		ito.forumName = dlg.down('bcTextField').getValue();
		if (Ext.isEmpty(ito.forumName)) {
			return;
		}

		dlg.mask();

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
			.always(dlg.unmask, dlg)
			.done();

	},

	onNewForum: function () {
		var v = this.getView(),
			dlg = v.getNewForumDialog();

		dlg.show();
	},

	onNewTopic: function () {
		var dlg = Ext.create({
			xtype: 'sdscArticleDialog'
		});

		dlg.lookupViewModel().set('enableAll', true);
		dlg.lookupViewModel().set('isForumDetail', false);
		dlg.show();
	},
	onCategoryClick: function (button, x) {
		var record = x.getAttribute('forumcategoryid');
		this.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_CATEGORY.routeName + '/' +
			Ext.util.Base64.encode(Ext.JSON.encode({ forumCategoryId: record })), true);
	}
});