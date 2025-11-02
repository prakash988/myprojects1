/**
 * ForumCategoryDetailWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 19-12-2018
 */
Ext.define('SDSC.community.widgets.forum.category.ForumCategoryDetailWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumCategoryDetailWidgetController',

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.util.History',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel'
	],

	uses: [
		'SDSC.view.community.common.ArticleDialog'
	],

	onWidgetInit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			viewParams = v.getViewParams() || {},
			forumCategoryGridStore;

		vm.set('forumCategoryId', viewParams.forumCategoryId);
		vm.notify();
		forumCategoryGridStore = vm.getStore('forumCategoryGridStore');
		if (forumCategoryGridStore) {
			forumCategoryGridStore.reload();
		}

		if (!v.rendered) {
			v.on({ render: me.onWidgetInit, scope: me, single: true });
			return;
		}
		v.setMasked({ xtype: 'loadmask', message: '' });
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/readForumCategoryDetail.json',
				tContext: vm.get('tContext'),
				params: viewParams
			})
			.then(function (result) {
				/** @type {SDSC.community.forum.ForumCategoryDetailOTO} */
				var data = result.data;
				if (result.success && data) {
					var rec = vm.getStore('forumStore').getModel().create();
					rec.setId(data.forum.forumId);

					vm.set('categoryDetail', data);
					vm.set('forumName', data.forum.forumName);
					vm.set('forumCategoryName', data.forumCategoryName);
					vm.set('forumLink', '<p class="bread-scrums">' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.FOREN, function () {
						me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, true);
					}) + '<span style="padding: 0 5px"><i class="x-fal fa-angle-right"></i></span></p>');
					vm.set('forumItemLink', '<p class="bread-scrums">' + BC.utils.LinkUtils.generateLink(data.forum.forumName, function () {
						me.redirectTo(rec, true);
					}) + '<span style="padding: 0 5px"><i class="x-fal fa-angle-right"></i></span></p>');
					vm.notify();
				}
			})
			.always(v.unmask.bind(v, false))
			.done();
	},

	articleColumnRenderer: function (value) {
		if (!value) {
			return '<div style="float: left;width: 32px;height: 32px;"></div>';
		}

		var author = value.author,
			title = value.title,
			controller = this,
			vm = this.getViewModel();

		var onTitleClick = function () {
			var rec = vm.getStore('categoryDetailStore').getModel().create();
			rec.set(this);
			controller.redirectTo(rec, true);
		};

		var onAuthorClick = function () {
			var rec = vm.getStore('memberStore').getModel().create();
			rec.set(this);
			controller.redirectTo(rec, true);
		};

		return '<div style="'
			+ 'float: left;'
			+ 'width: 32px;height: 32px;'
			+ 'margin-right: 10px;'
			+ 'background: url(system/readImage.downmedia'
			+ '?imageId=' + author.memberImageId
			+ '&imageType=' + SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name + ');'
			+ 'background-size: contain;"></div>'
			+ '<div style="overflow: hidden;">'
			+ BC.utils.LinkUtils.generateLink(title, onTitleClick.bind(value), title)
			+ '</div><div>'
			+ SDSC.i18n.text.KEY17 + ' '
			+ BC.utils.LinkUtils.generateLink(author.displayName, onAuthorClick.bind(author)) + ' '
			+ SDSC.i18n.text.KEY30 + ' '
			+ BC.utils.DateUtils.formatDate(value.createdAt, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds)
			+ ' ' + SDSC.i18n.text.UHR
			+ '</div>';
	},

	onItemDetail: function (grid, selectedRecord) {
		if (!selectedRecord.column){
			return
		}

		if (selectedRecord.column.getText() === SDSC.i18n.text.KEY19
			|| selectedRecord.column.getDataIndex() === SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.notified.name
			|| selectedRecord.column.getDataIndex() === SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.favourite.name
		) {
			return
		}

		var vm = this.getViewModel(),
			record = vm.getStore('categoryDetailStore').getModel().create(),
			rec = vm.get('selectedRecord') || selectedRecord,
			data = {};

		if (rec.getData) {
			data = rec.getData();
		} else if (selectedRecord && selectedRecord.row && selectedRecord.row.getRecord) {
			data = selectedRecord.row.getRecord().getData();
		}

		record.set(data);
		this.redirectTo(record, true);
	},

	onFavouriteToggle: function (grid, record) {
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

	onNotificationToggle: function (grid, record) {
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
	},

	onArticleDialog: function () {
		var me = this,
			vm = me.getViewModel();

		var dlg = Ext.create({
			xtype: 'sdscArticleDialog'
		});

		dlg.lookupViewModel().set('forumCategoryId', vm.get('forumCategoryId'));
		dlg.lookupViewModel().set('enableAll', false);
		dlg.lookupViewModel().set('isForumDetail', true);

		dlg.addListener('datachanged', function () {
			me.onWidgetInit();
			vm.getStore('forumCategoryGridStore').reload();
		});

		dlg.show();
	},

	onToggleCategoryPin: function () {
		var me = this,
			/** @type {SDSC.community.forum.ForumCategoryDetailOTO} */
			forumDetail = this.getViewModel().get('categoryDetail'),
			params = {
				forumCategoryId: forumDetail.forumCategoryId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		this.getView().mask();

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleCategoryPin.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
				}
			})
			.done();
	},

	onToggleCategoryActivity: function () {
		var me = this,
			/** @type {SDSC.community.forum.ForumCategoryDetailOTO} */
			forumDetail = this.getViewModel().get('categoryDetail'),
			params = {
				forumCategoryId: forumDetail.forumCategoryId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleCategoryActivity.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
				}
			})
			.done();
	},

	onToggleCategoryVisibility: function () {
		var me = this,
			/** @type {SDSC.community.forum.ForumCategoryDetailOTO} */
			forumDetail = this.getViewModel().get('categoryDetail'),
			params = {
				forumCategoryId: forumDetail.forumCategoryId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleCategoryVisibility.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
				}
			})
			.done();
	},

	onCategoryDelete: function () {
		var me = this,
			/** @type {SDSC.community.forum.ForumCategoryDetailOTO} */
			forumDetail = this.getViewModel().get('categoryDetail'),
			params = {
				forumCategoryId: forumDetail.forumCategoryId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'forum/deleteCategory.json',
						tContext: me.getViewModel().get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							Ext.util.History.back();
						}
					})
					.always(v.unmask, v)
					.done();
			}
		});
	}
});
