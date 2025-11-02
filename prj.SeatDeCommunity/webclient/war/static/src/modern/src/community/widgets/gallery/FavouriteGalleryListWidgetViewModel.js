/**
 * TODO - add description
 *
 * @author User
 * @since 29-04-2019
 */
Ext.define('SDSC.community.widgets.gallery.FavouriteGalleryListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscFavouriteGalleryListWidgetViewModel',

	requires: [
		'SDSC.modelGen.community.gallery.FavouriteGalleryItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	data: {},
	stores: {
		favouriteGalleryStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.community.gallery.FavouriteGalleryItemOTOModel',
			url: "gallery/readFavouriteGalleryBrowseView.json",
			pageSize: 12
		}
	}
});