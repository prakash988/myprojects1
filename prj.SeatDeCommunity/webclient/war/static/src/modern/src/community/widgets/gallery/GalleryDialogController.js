/**
 *
 * @author adam.dressler
 * @since 11.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscGalleryDialogController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.community.gallery.ChangedGalleryITOModel',
		'SDSC.modelGen.community.gallery.NewGalleryITOModel'
	],

	onCropDialogShow: function (dlg) {
		dlg.show();
	},

	onShow: function (id) {
		var vm = this.getViewModel(),
			view = this.getView(),
			params = {},
			url = 'gallery/readGalleryModificationDataForNewGallery.json';

		id = id || this.getView().galleryId;
		vm.set('galleryId', id ? id : null);
		vm.notify();

		if (id) {
			url = 'gallery/getGalleryModificationData.json';
			params = { galleryId: id }
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				view.setMasked(false);
				var data = result.data;
				if (result.success) {
					vm.set('galleryData', data);
					view.down('bcFormPanel').setValues(result.data);
					vm.set('deleteBtnBehavior', data.galleryDeletionPermissionLevel);
				}
			})
			.done();
	},

	onImageCrop: function (btn) {
		var me = this;
		this.itemViewModel = btn.lookupViewModel();
		this.getViewModel().bind('{imageCropData}', function (v) {
			me.itemViewModel.set('imageCropData', v);
		});

		this.getViewModel().set('imageFile', this.itemViewModel.get('record.image'));
		this.getView().getCropDialog().show();
	},

	onImageCropOk: function () {
		this.itemViewModel.set('imageCropData', this.getViewModel().get('imageCropData'));
		this.getView().getCropDialog().hide();
	},

	onDeleteGallery: function () {
		var vm = this.getViewModel(),
			view = this.getView();

		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/deleteGallery.json',
				params: {
					galleryId: vm.get('galleryId'),
					changeTimestamp: vm.get('galleryData.changeTimestamp')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					view.fireEvent('galleryChanged');
					view.destroy();
				}
			})
			.done();
	},

	createChangedGalleryITO: function () {
		var vm = this.getViewModel(),
			view = this.getView(),
			formData = view.down('bcFormPanel').getValues(),
			galleryData = Ext.apply(vm.get('galleryData'), formData),
			/** @type {SDSC.community.gallery.ChangedGalleryITO} */
			changedGalleryITO = BC.utils.RecordUtils.getByTOMetadata(galleryData, SDSC.modelGen.community.gallery.ChangedGalleryITOModel.metadata);

		changedGalleryITO.galleryId = vm.get('galleryId');
		changedGalleryITO.visible = changedGalleryITO.visible || false;
		changedGalleryITO.active = changedGalleryITO.active || false;

		return changedGalleryITO
	},

	createNewGalleryIto: function (imageList) {
		var vm = this.getViewModel(),
			view = this.getView(),
			formData = view.down('bcFormPanel').getValues(),
			galleryData = Ext.apply(vm.get('galleryData'), formData),
			/** @type {SDSC.community.gallery.NewGalleryITO} */
			newGalleryITO = BC.utils.RecordUtils.getByTOMetadata(galleryData, SDSC.modelGen.community.gallery.NewGalleryITOModel.metadata);

		newGalleryITO.imageIdList = imageList.map(function (image) {
			return image.id
		});
		newGalleryITO.visible = newGalleryITO.visible || false;
		newGalleryITO.active = newGalleryITO.active || false;

		return newGalleryITO
	},

	onSaveGallery: function () {
		var me = this,
			vm = this.getViewModel(),
			view = this.getView(),
			params = {},
			url = 'gallery/modifyGallery.json',
			id = this.getView().galleryId;

		if (!view.down('bcFormPanel').validate()) {
			return
		}

		if (id) {
			params = this.createChangedGalleryITO();
			url = 'gallery/modifyGallery.json';

			view.setMasked(true);
			BC.utils.RequestUtils
				.ajax({
					url: url,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					view.setMasked(false);
					if (result.success) {
						view.setMasked(false);
						view.fireEvent('galleryChanged');
						view.destroy();
					}
				})
				.done();
		} else {
			url = 'gallery/createGallery.json';
			var batchImageUploadField = view.down('sdscBatchImageUploadField');
			view.setMasked(true);
			if (!batchImageUploadField.hasListeners.imagesuploaded) {
				batchImageUploadField.on('imagesUploaded', function (imageList) {
					params = me.createNewGalleryIto(imageList);
					BC.utils.RequestUtils
						.ajax({
							url: url,
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext')
						})
						.then(function (result) {
							view.setMasked(false);
							if (result.success) {
								view.fireEvent('galleryChanged');
								view.destroy();
							}
						})
						.done();
				});
			}

			batchImageUploadField.uploadImages();
		}
	}
});