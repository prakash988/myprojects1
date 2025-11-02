/**
 *
 * @author vladislav.kostka
 * @since 15. 4. 2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDetailWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscGalleryDetailWidgetController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel'
	],

	onWidgetInit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			viewParams = v.getViewParams() || {};

		//galleryMediaId
		if (viewParams.galleryMediaId && vm.get('galleryBrowseStorePageSize')) {
			vm.set('galleryMediaIdFromLink', viewParams.galleryMediaId);
			viewParams['galleryMediaRecordCount'] = vm.get('galleryBrowseStorePageSize');
		}

		//articleId
		if (viewParams.articleId && vm.get('articleStorageSize')) {
			vm.set('articleIdFromLink', viewParams.articleId);
			viewParams['galleryMediaArticleRecordCount'] = vm.get('articleStorageSize');
		}

		vm.set('galleryId', viewParams.galleryId);

		if (!v.rendered) {
			v.on({ render: me.onWidgetInit, scope: me, single: true });
			return;
		}

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/readGalleryDetail.json',
				tContext: vm.get('tContext'),
				params: viewParams //params //viewParams
			})
			.then(function (result) {
				/** @type {SDSC.community.gallery.GalleryDetailOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('galleryName', data.galleryName);
					vm.set('galleryDetail', data);
					vm.set('galleryLink', '<p class="bread-scrums">' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.GALERIEN, function () {
						me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST.routeName, true);
					}) + '<span style="padding: 0 5px"><i class="x-fal fa-angle-right"></i></span></p>');
					vm.notify();
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onGalleryRefresh: function () {
		var vm = this.getViewModel(),
			store = this.getStore('galleryBrowseStore');

		if (!store) {
			vm.notify();
			store = this.getStore('galleryBrowseStore');
		}
		if (store) {
			var currentPage = store.currentPage;
			var pageSize = store.getPageSize();
			store.reload();
			if (currentPage > 1) {
				// load all data until previous visible page
				store.loadPage(currentPage, { start: 0, limit: currentPage * pageSize });
			}
		}
	}
	,

	onGalleryBeforeLoad: function () {
		var view = this.getView();
		var img = view.lookupReference('detail-image');
		if (img) {
			img.mask();
		}
	}
	,

	onGalleryLoad: function () {
		var vm = this.getViewModel();
		var view = this.getView();
		var dataview = view.lookupReference('galleryDetailImageList');
		var img = view.lookupReference('detail-image');
		var articleIdFromLink = vm.get('articleIdFromLink');
		var galleryMediaIdFromLink = vm.get('galleryMediaIdFromLink');
		var galleryCurrentIndex = this.getGalleryCurrentIndex();
		var storeBrowse = vm.getStore('galleryBrowseStore');
		var storeArticle = vm.getStore('articleStore');
		/** @type {SDSC.community.gallery.GalleryDetailOTO} */
		var detail = vm.get('galleryDetail');

		if (!vm.get('selectedRecord')) {
			//media id && article id from route
			if (galleryMediaIdFromLink && storeBrowse && detail && detail.galleryMediaRecordPosition.isRecordFound) {
				var rec = storeBrowse.getById(galleryMediaIdFromLink);
				if (rec) {
					var rowIndex = storeBrowse.indexOf(rec);
					if (rowIndex || rowIndex === 0) dataview.select(rowIndex);
					vm.set('galleryMediaIdFromLink', null);
					if (articleIdFromLink && detail.galleryMediaArticleRecordPosition.isRecordFound) {
						if (!storeArticle) {
							vm.notify();
							storeArticle = vm.getStore('articleStore');
						}
						vm.set('articleIdFromLink', null);
						vm.set('articleRecordPosition', detail.galleryMediaArticleRecordPosition);
						if (storeArticle) {
							storeArticle.load();
						}
					}
				} else {
					storeBrowse.nextPage({ addRecords: true });
				}
			} else {
				dataview.select(0);
			}

		} else if (galleryCurrentIndex >= 0 && galleryCurrentIndex < dataview.getViewItems().length) {
			// select previously selected record
			dataview.select(galleryCurrentIndex);
		}
		// we need scroll back to the current image because store load scrolls dataview to the first item
		this.scrollToItemIndex(galleryCurrentIndex);
		vm.notify();
		if (img) {
			img.unmask();
		}
	}
	,

	getImageTooltip: function (record) {
		var tooltipMediaName = record.get('mediaName');
		var tooltipMediaDescription = record.get('mediaDescription');
		return tooltipMediaName ? (tooltipMediaName + (tooltipMediaDescription ? '<br><br>' + tooltipMediaDescription : '')) : (tooltipMediaDescription ? tooltipMediaDescription : null);
	}
	,

	setImageTooltip: function (item) {
		var record = item.lookupViewModel().get('record');
		var html = this.getImageTooltip(record);
		if (html) {
			item.setTooltip(html);
		}
	}
	,

	onDataViewSelect: function (dataview, record) {
		var me = this;
		var vm = me.getViewModel();
		var view = me.getView();
		var img = view.lookupReference('detail-image');
		var prevlink = view.lookupReference('prevlink');
		var nextlink = view.lookupReference('nextlink');
		if (img && record) {
			var imageIdMetadataName = SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel.metadata.imageId.name;
			if (vm.get('selectedRecord.' + imageIdMetadataName) !== record.getData()[imageIdMetadataName]) {
				vm.set('areCommentsLoaded', false);
			}
			vm.set('selectedRecord', record.getData());
			vm.notify();
			var id = record.get('imageId');
			var tooltip = this.getImageTooltip(record);
			if (id) {
				img.setTooltip(tooltip);
			}
		}
		var currentIndex = this.getGalleryCurrentIndex();
		this.scrollToItemIndex(currentIndex);
		var store = vm.getStore('galleryBrowseStore');
		if (store.getCount() < store.totalCount && currentIndex >= store.getCount() - 2) {
			// load next page
			store.nextPage({ addRecords: true });
		}
		prevlink.setHidden(currentIndex === 0);
		nextlink.setHidden(currentIndex === store.totalCount - 1);
	}
	,

	getGalleryCurrentIndex: function () {
		var index = 0;
		var vm = this.getViewModel();
		var store = vm.getStore('galleryBrowseStore');
		/** @type {SDSC.community.gallery.GalleryMediaItemOTO} */
		var record = vm.get('selectedRecord');
		if (store && record) {
			index = store.findBy(function (/** @param {SDSC.community.gallery.GalleryMediaItemOTO} item */ item) {
				var itemData = item.getData();
				return itemData && itemData.galleryMediaId === record.galleryMediaId;
			});
		}
		return index;
	}
	,

	scrollToItemIndex: function (index) {
		var dataview = this.getView().lookupReference('galleryDetailImageList');
		var dataViewItems = dataview.getViewItems();
		if (index >= 0 && index < dataViewItems.length) {
			var item = dataViewItems[index];
			var child = (item.getElementConfig().dom ? item.getElementConfig().dom : item.getElementConfig());
			dataview.getScrollable().ensureVisible(child, { align: { x: "center" }, animation: true });
		}
	}
	,

	onGalleryPrevImage: function () {
		var index = this.getGalleryCurrentIndex();
		var dataview = this.getView().lookupReference('galleryDetailImageList');
		var dataviewLen = dataview.getViewItems().length;
		if (dataview && index < dataviewLen && index > 0) {
			dataview.select(index - 1);
		}
	}
	,

	onGalleryNextImage: function () {
		var index = this.getGalleryCurrentIndex();
		var dataview = this.getView().lookupReference('galleryDetailImageList');
		var dataviewLen = dataview.getViewItems().length;
		if (dataview && index < dataviewLen - 1) {
			dataview.select(index + 1);
		}
	}
	,

	onGalleryImageUpload: function () {
		var dlg = this.getView().getGalleryImageUploadDialog();

		dlg.show();
	}
	,

	onAddImages: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getGalleryImageUploadDialog(),
			batchImageUploadField = dlg.down('sdscBatchImageUploadField'),
			store = vm.getStore('galleryBrowseStore'),
			dataview = this.getView().lookupReference('galleryDetailImageList');

		dlg.mask(true);

		if (!batchImageUploadField.hasListeners.imagesuploaded) {
			batchImageUploadField.on('imagesUploaded', function (images) {

				if (images.length) {
					var images = images.map(function (image) {
						return image.id;
					});
				} else {
					BC.utils.MessageUtils.showWarning(BC.i18n.Localizator.createKey('SDSC.i18n', '$$Please select at least one image#'));
					return
				}

				var params = {
					galleryId: vm.get('galleryId'),
					imageList: images
				};

				BC.utils.RequestUtils
					.ajax({
						url: 'gallery/createGalleryMedia.json',
						tContext: vm.get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							console.log("success");
							dlg.destroy();
							store.loadPage(1, {
								callback: function () {
									dataview.select(0);
								}
							});
						}
					})
					.always(dlg.unmask, dlg)
					.done();
			});
		}

		batchImageUploadField.uploadImages();
	}
	,

	onEditGallery: function () {
		var me = this,
			vm = this.getViewModel(),
			dialog = this.getView().getGalleryDetailDialog();

		dialog.galleryId = vm.get('galleryId');

		dialog.on('galleryChanged', function () {
			me.onGalleryRefresh();
		});

		dialog.show();
	}
	,

	onEditGalleryMedia: function () {
		var me = this,
			vm = this.getViewModel(),
			dialog = me.getView().getGalleryMediaDetailDialog();

		dialog.galleryMediaId = vm.get('selectedRecord.galleryMediaId');

		dialog.show();
	}
	,

	onToggleGalleryFavourite: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {SDSC.community.gallery.GalleryDetailOTO}
			 */
			galleryDetail = vm.get('galleryDetail'),
			params = {
				galleryId: galleryDetail.galleryId,
				changeTimestamp: galleryDetail.changeTimestamp
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryFavouriteFlag.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onWidgetInit();
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onToggleGalleryActivity: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {SDSC.community.gallery.GalleryDetailOTO}
			 */
			galleryDetail = vm.get('galleryDetail'),
			params = {
				galleryId: galleryDetail.galleryId,
				changeTimestamp: galleryDetail.changeTimestamp
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryActivity.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					//me.onWidgetInit();
					vm.set('galleryDetail', result.data);
					vm.notify();
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onToggleGalleryVisibility: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {SDSC.community.gallery.GalleryDetailOTO}
			 */
			galleryDetail = vm.get('galleryDetail'),
			params = {
				galleryId: galleryDetail.galleryId,
				changeTimestamp: galleryDetail.changeTimestamp
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryVisibility.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					//me.onWidgetInit();
					vm.set('galleryDetail', result.data);
					vm.notify();
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onToggleGalleryMediaVisibility: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
			 */
			selectedRecord = vm.get('selectedRecord'),
			params = {
				galleryMediaId: selectedRecord.galleryMediaId,
				changeTimestamp: selectedRecord.changeTimestamp
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleGalleryMediaVisibility.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
					 */
					var data = result.data;
					var store = vm.getStore('galleryBrowseStore');
					if (store) {
						var metadata = SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel.metadata;
						var rec = store.getById(data.galleryMediaId);
						if (rec) {
							rec.set(metadata.galleryMediaVisibilityTogglingPermissionLevel.name, data.galleryMediaVisibilityTogglingPermissionLevel);
							rec.set(metadata.visible.name, data.visible);
							rec.set(metadata.changeTimestamp.name, data.changeTimestamp);
						}
						/**
						 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
						 */
						var selectedRecord = vm.get('selectedRecord');
						if (selectedRecord && selectedRecord[metadata.galleryMediaId.name] === data.galleryMediaId) {
							selectedRecord.galleryMediaVisibilityTogglingPermissionLevel = data.galleryMediaVisibilityTogglingPermissionLevel;
							selectedRecord.visible = data.visible;
							selectedRecord.changeTimestamp = data.changeTimestamp;
							vm.set('selectedRecord', selectedRecord);
							vm.notify();
						}
					}
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onGalleryDelete: function () {
		var me = this,
			/**
			 * @type {SDSC.community.gallery.GalleryDetailOTO}
			 */
			galleryDetail = this.getViewModel().get('galleryDetail'),
			params = {
				galleryId: galleryDetail.galleryId,
				changeTimestamp: galleryDetail.changeTimestamp
			};

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'gallery/deleteGallery.json',
						tContext: me.getViewModel().get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST.routeName, true);
						}
					})
					.always(v.unmask, v)
					.done();
			}
		});
	}
	,

	onGalleryMediaDelete: function () {
		var me = this,
			vm = this.getViewModel(),
			/**
			 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
			 */
			selectedRecord = vm.get('selectedRecord'),
			params = {
				galleryMediaId: selectedRecord.galleryMediaId,
				changeTimestamp: selectedRecord.changeTimestamp
			};

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				var v = me.getView();
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'gallery/deleteGalleryMedia.json',
						tContext: me.getViewModel().get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							me.onGalleryMediaDeleted();
						}
					})
					.always(v.unmask, v)
					.done();
			}
		});
	}
	,

	onGalleryMediaDeleted: function () {
		var me = this;
		var vm = me.getViewModel();
		var store = vm.getStore('galleryBrowseStore');
		var index = me.getGalleryCurrentIndex();
		if (index > 0) {
			me.onGalleryPrevImage();
			me.removeItemFromStore(index);
		} else {
			if (index < store.getCount()) {
				me.onGalleryNextImage();
				me.removeItemFromStore(index);
			} else {
				me.onWidgetInit();
			}
		}
	},

	removeItemFromStore: function (index) {
		var vm = this.getViewModel();
		var store = vm.getStore('galleryBrowseStore');
		var currentPage = store.currentPage;
		var pageSize = store.getPageSize();
		store.removeAt(index, 1);
		if (currentPage > 0) {
			//store.nextPage({ start: currentPage * pageSize - 1, limit: 1, addRecords: true });
			store.loadPage(currentPage, { start: currentPage * pageSize-1, limit: 1,  addRecords: true});
		}
	},

	onGalleryMediaLike: function () {
		var me = this,
			vm = this.getViewModel(),
			v = me.getView(),
			btn = v.lookupReference('medialikingbtn'),
			btnCount = parseInt(vm.get('selectedRecord.likeCount')) + 1;
		/**
		 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
		 */
		var selectedRecord = vm.get('selectedRecord'),
			params = {
				galleryMediaId: selectedRecord.galleryMediaId,
				changeTimestamp: selectedRecord.changeTimestamp
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/toggleLikeGalleryMedia.json',
				tContext: me.getViewModel().get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (btn) {
						var metadata = SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel.metadata;
						var galleryMediaId = vm.get('selectedRecord.' + metadata.galleryMediaId.name);
						var store = vm.getStore('galleryBrowseStore');
						if (store) {
							var rec = store.getById(galleryMediaId);
							if (rec) {
								rec.set(metadata.likeCount.name, btnCount);
								rec.set(metadata.galleryMediaLikingPermissionLevel.name, BC.EnumMetadata.permissionLevel.constants.DISABLED.name);
							}
						}
						vm.set('selectedRecord.' + metadata.likeCount.name, btnCount);
						vm.set('selectedRecord.' + metadata.galleryMediaLikingPermissionLevel.name, BC.EnumMetadata.permissionLevel.constants.DISABLED.name);
						vm.notify();
					}
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onGalleryMediaSendComplaintEmail: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			/**
			 * @type {SDSC.community.gallery.GalleryMediaItemOTO}
			 */
			selectedRecord = vm.get('selectedRecord'),
			params = {
				galleryMediaId: selectedRecord.galleryMediaId
			};

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/readGalleryComplaintEmail.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type {SDSC.community.common.ContentComplaintEmailOTO} */
				var data = result.data;
				if (result.success && data) {
					location.href = 'mailto:' + data.to +
						'?subject=' + encodeURIComponent(data.subject) +
						'&body=' + encodeURIComponent(data.body);
				}
			})
			.always(v.unmask, v)
			.done();
	}
	,

	onArticleAdded: function () {
		var vm = this.getViewModel();
		var metadata = SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel.metadata;
		var articleCount = vm.get('selectedRecord.' + metadata.articleCount.name);
		var galleryMediaId = vm.get('selectedRecord.' + metadata.galleryMediaId.name);
		var store = vm.getStore('galleryBrowseStore');
		if (store) {
			var rec = store.getById(galleryMediaId);
			if (rec) {
				rec.set(metadata.articleCount.name, articleCount + 1);
			}
		}
		vm.set('selectedRecord.' + metadata.articleCount.name, articleCount + 1);
		vm.set('areCommentsLoaded', true);
		vm.notify();
		this.onGalleryCommentsRead();
	}
	,

	onArticleDelete: function () {
		var vm = this.getViewModel();
		var metadata = SDSC.modelGen.community.gallery.GalleryMediaItemOTOModel.metadata;
		var articleCount = vm.get('selectedRecord.' + metadata.articleCount.name);
		var galleryMediaId = vm.get('selectedRecord.' + metadata.galleryMediaId.name);
		var store = vm.getStore('galleryBrowseStore');
		if (store) {
			var rec = store.getById(galleryMediaId);
			if (rec) {
				rec.set(metadata.articleCount.name, articleCount - 1);
			}
		}
		vm.set('selectedRecord.' + metadata.articleCount.name, articleCount - 1);
		if (articleCount > 1) {
			vm.set('areCommentsLoaded', true);
		} else {
			vm.set('areCommentsLoaded', false);
		}
		vm.notify();
	}
	,

	onGalleryCommentsRead: function () {
		var vm = this.getViewModel();
		var store = this.getStore('articleStore');
		if (!store) {
			vm.notify();
			store = this.getStore('articleStore');
		}
		if (store) {
			store.reload();
		}
	}
	,

	onArticleBeforeLoad: function () {
		var view = this.getView();
		var articles = view.lookupReference('galleryarticles');
		if (articles)
			articles.mask(); //setMasked({ xtype: 'loadmask', message: '' });
	}
	,

	onArticleLoad: function () {
		var view = this.getView();
		var vm = this.getViewModel();
		var articles = view.lookupReference('galleryarticles');
		vm.set('areCommentsLoaded', true);
		if (articles)
			articles.unmask();
		if (vm.get('articleWasAdded')) {
			this.onGalleryRefresh();
			vm.set('articleWasAdded', false);
		}
	}
	,

	onGalleryMediaArticleCreate: function () {
		this.showGalleryMediaArticleDialog(null);
	}
	,

	/**
	 * @param {String} articleText
	 */
	onArticleReply: function (articleText) {
		this.showGalleryMediaArticleDialog(articleText);
	}
	,

	showGalleryMediaArticleDialog: function (articleText) {
		var me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			/** @type {SDSC.community.gallery.GalleryMediaItemOTO} */
			selectedRecord = vm.get('selectedRecord'),
			dlg = v.getArticleDialog(),
			dVm = dlg.getViewModel();

		dVm.set('galleryMediaId', selectedRecord.galleryMediaId);
		dVm.set('articleText', articleText);
		dlg.show();
	}
});