/**
 *
 * @author adam.dressler
 * @since 11.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscGalleryDialogViewModel',

	requires: [
		'SDSC.i18n'
	],

	formulas: {

		title: {
			bind: '{galleryId}',
			get: function (galleryId) {
				if (galleryId) {
					return SDSC.i18n.text.GALLERY_BEARBEITEN;
				}
				return SDSC.i18n.text.GALERIE_ANLAGEN;
			}
		},
		width: {
			bind: '{galleryId}',
			get: function (galleryId) {
				return galleryId ? 500 : 800

			}
		}
	},

	data: {
		imageFile: null,
		galleryId: undefined
	}

});