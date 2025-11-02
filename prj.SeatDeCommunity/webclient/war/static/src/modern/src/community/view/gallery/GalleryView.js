/**
 *
 * @author vladislav.kostka
 * @since 12. 4. 2019
 */
Ext.define('SDSC.community.view.gallery.GalleryView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscGalleryView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.GALLERY,

	viewConfigurationUrl: 'gallery/readGalleryViewConfiguration.json',
	refreshConfigurationOnShow: true
});