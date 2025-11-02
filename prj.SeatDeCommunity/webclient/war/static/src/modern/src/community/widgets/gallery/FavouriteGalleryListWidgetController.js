/**
 * TODO - add description
 *
 * @author User
 * @since 29-04-2019
 */
Ext.define('SDSC.community.widgets.gallery.FavouriteGalleryListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscFavouriteGalleryListWidgetController',

	requires: [
		'Ext.util.Base64'
	],


	onRefresh: function () {

		var vm = this.getViewModel(),
			store = this.getStore('favouriteGalleryStore');

		if (!store) {
			vm.notify();
			store = this.getStore('favouriteGalleryStore');
		}
		if (store) {
			store.reload();
		}
	},
	itemClick: function (dataview, index, item, record) {
		this.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY.routeName + '/' +
			Ext.util.Base64.encode(Ext.JSON.encode({ galleryId: record.get('galleryId') })), true);
	}
});