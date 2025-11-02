/**
 * TODO - add description
 *
 * @author User
 * @since 29-04-2019
 */
Ext.define('SDSC.community.widgets.gallery.FavouriteGalleryListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscFavouriteGalleryListWidget',


	requires: [
		'Ext.dataview.DataView',
		'Ext.layout.Float',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	controller: 'sdscFavouriteGalleryListWidgetController',
	viewModel: 'sdscFavouriteGalleryListWidgetViewModel',

	title: SDSC.i18n.text.GALERIEN_DIE_DU_MAGST,
	layout: {
		type: 'vbox'
	},
	listeners: {
		refresh: 'onRefresh'
	},
	items: [
		{
			xtype: 'dataview',
			margin: '18 0 0 18',
			layout: {
				type: 'float'
			},
			plugins: {
				sdscListPaging: true
			},
			bind: {
				store: '{favouriteGalleryStore}'
			},
			listeners: {
				itemtap: 'itemClick'
			},
			itemTpl: '<div class="favourite-gallery-list-widget">' +
				'<div class=" favourite-gallery-list-widget-image" style="background-image:url(\'system/readImage.downmedia?imageType=SMALL&imageId={thumbnailImageId}\')"></div>' +
				'<div class=" favourite-gallery-list-widget-txt">' +
				'<span class="favourite-gallery-list-widget-galleryName">{galleryName}</span>' +
				'<br/><span><p>{mediaCount} Dateien</p></span></div></div>'
		}]
});