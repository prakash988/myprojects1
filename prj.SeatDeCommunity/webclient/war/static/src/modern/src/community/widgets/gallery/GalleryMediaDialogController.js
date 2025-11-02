/**
 * Gallery media dialog controller
 *
 * @author juraj.mosko
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryMediaDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscGalleryMediaDialogController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.MessageUtils',
		'SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel',
		'SDSC.modelGen.community.gallery.GalleryMediaITOModel'
	],

	onShow: function (id) {
		var vm = this.getViewModel(),
			view = this.getView();

		id = id || view.galleryMediaId;
		vm.set('galleryMediaId', id);

		view.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/readGalleryMediaModificationData.json',
				params: { galleryMediaId: id },
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				view.setMasked(false);
				var data = result.data;
				if (result.success) {
					vm.set('galleryMediaData', data);
					view.down('bcFormPanel').setValues(result.data);
					vm.set('deleteBtnBehavior', data.galleryMediaDeletionPermissionLevel);
				}
			})
			.done();
	},

	onDelete: function () {
		var vm = this.getViewModel(),
			view = this.getView();

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				BC.utils.RequestUtils
					.ajax({
						url: 'gallery/deleteGalleryMedia.json',
						params: {
							galleryMediaId: vm.get('galleryMediaId'),
							changeTimestamp: vm.get('galleryMediaData.' + SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.changeTimestamp.name)
						},
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						if (result.success) {
							view.fireEvent('galleryMediaDeleted');
							view.destroy();
						}
					})
					.done();
			}
		});
	},

	createChangedGalleryMediaITO: function () {
		var vm = this.getViewModel(),
			view = this.getView(),
			formData = view.down('bcFormPanel').getValues(),
			galleryData = Ext.apply(vm.get('galleryMediaData'), formData),
			/** @type {SDSC.community.gallery.GalleryMediaITO} */
			changedGalleryITO = BC.utils.RecordUtils.getByTOMetadata(galleryData, SDSC.modelGen.community.gallery.GalleryMediaITOModel.metadata);

		changedGalleryITO.galleryMediaId = vm.get('galleryMediaId');
		// bcCheckBox value is not correctly set
		changedGalleryITO.mainMedia = changedGalleryITO.mainMedia || false;

		return changedGalleryITO
	},

	onSave: function () {
		var vm = this.getViewModel(),
			view = this.getView();

		if (!view.down('bcFormPanel').validate()) {
			return
		}

		view.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'gallery/modifyGalleryMedia.json',
				params: BC.utils.RequestUtils.encodeRequestParams(this.createChangedGalleryMediaITO()),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				view.setMasked(false);
				if (result.success) {
					view.fireEvent('galleryMediaChanged');
					view.destroy();
				}
			})
			.done();
	}
});
