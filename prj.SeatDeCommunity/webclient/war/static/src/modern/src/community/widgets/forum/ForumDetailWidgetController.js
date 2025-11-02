/**
 * sdscForumDetailWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 17-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumDetailWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumDetailWidgetController',

	requires: [
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.view.community.common.ArticleDialog'
	],

	onRefresh: function () {
		this.getStore('categoryListGridStore').reload();
	},

	onWidgetInit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			viewParams = v.getViewParams() || {},
			categoryListGridStore;

		vm.set('forumId', viewParams.forumId);
		vm.notify();
		categoryListGridStore = vm.getStore('categoryListGridStore');
		if (categoryListGridStore) {
			categoryListGridStore.reload();
		}

		if (!v.rendered) {
			v.on({ render: me.onWidgetInit, scope: me, single: true });
			return;
		}
		v.setMasked({ xtype: 'loadmask', message: '' });
		BC.utils.RequestUtils
			.ajax({
				url: 'forum/readForumDetail.json',
				tContext: vm.get('tContext'),
				params: viewParams
			})
			.then(function (result) {
				/** @type {SDSC.community.forum.ForumDetailOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('forumName', data.forumName);
					vm.set('forumDetail', data);
					vm.set('forumLink', '<p class="bread-scrums">' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.FOREN, function () {
						me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, true);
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
		if (selectedRecord.column.getText() === SDSC.i18n.text.KEY19) {
			return
		}

		var vm = this.getViewModel(),
			record = vm.getStore('categoryStore').getModel().create(),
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

	onNewCategory: function () {
		var v = this.getView();
		v.getNewCategoryDialog().show();
	},

	onCategoryCreate: function (button) {
		var me = this,
			vm = me.getViewModel(),
			dlg = button.up('bcDialogWindow'),
			/** @type {SDSC.community.forum.NewForumCategoryITO} */
			ito = {};

		if (!dlg.down('bcFormPanel').isValid()) {
			return;
		}

		ito.forumId = vm.get('forumId');
		ito.forumCategoryName = dlg.down('bcTextField').getValue();
		if (Ext.isEmpty(ito.forumCategoryName)) {
			return;
		}

		dlg.mask();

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
			.always(dlg.unmask, dlg)
			.done();

	},

	onToggleActivity: function () {
		var me = this,
			/**
			 * @type {SDSC.community.forum.ForumDetailOTO}
			 */
			forumDetail = this.getViewModel().get('forumDetail'),
			params = {
				forumId: forumDetail.forumId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumActivity.json',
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

	onToggleForumVisibility: function () {
		var me = this,
			/**
			 * @type {SDSC.community.forum.ForumDetailOTO}
			 */
			forumDetail = this.getViewModel().get('forumDetail'),
			params = {
				forumId: forumDetail.forumId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'forum/toggleForumVisibility.json',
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

	onForumDelete: function () {
		var me = this,
			/**
			 * @type {SDSC.community.forum.ForumDetailOTO}
			 */
			forumDetail = this.getViewModel().get('forumDetail'),
			params = {
				forumId: forumDetail.forumId,
				changeTimestamp: forumDetail.changeTimestamp
			};

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'forum/deleteForum.json',
						tContext: me.getViewModel().get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, true);
						}
					})
					.always(v.unmask, v)
					.done();
			}
		});
	},

	onNewTopic: function () {
		var me = this,
			dlg = Ext.create({
				xtype: 'sdscArticleDialog'
			});

		dlg.addListener('datachanged', function () {
			me.onRefresh();
		});

		dlg.lookupViewModel().set('selectedForumId', this.getViewModel().get('forumId'));
		dlg.lookupViewModel().set('enableAll', false);
		dlg.lookupViewModel().set('isForumDetail', true);
		dlg.show();
	}
});
