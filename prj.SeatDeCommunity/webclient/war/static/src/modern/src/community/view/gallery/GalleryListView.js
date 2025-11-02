/**
 * Gallery List View
 *
 * @author Vladislav Kostka
 * @since 10-04-2019
 */
Ext.define('SDSC.community.view.gallery.GalleryListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscGalleryListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST,

	viewConfigurationUrl: 'gallery/readGalleryListViewConfiguration.json',
	refreshConfigurationOnShow: true
});