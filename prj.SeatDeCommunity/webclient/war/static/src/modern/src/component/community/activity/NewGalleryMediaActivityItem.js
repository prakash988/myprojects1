/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 17. 5. 2019
 */
Ext.define('SDSC.component.community.activity.NewGalleryMediaActivityItem', {
	extend: 'SDSC.component.community.activity.AbstractActivityItem',
	alias: 'widget.sdscNewGalleryMediaActivityItem',

	uses: [
		'Ext.util.Base64',
		'SDSC.view.component.ImageContainer'
	],

	onImageClick: function () {
		var activityItem = this.getActivityItem();
		this.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode(
			{
				galleryId: activityItem.galleryMediaInfo.galleryId,
				galleryMediaId: activityItem.galleryMediaInfo.galleryMediaId
			}
		)), true);
	},

	/**
	 * @param {SDSC.community.activity.GalleryMediaActivityItemOTO} activityItem
	 */
	getActivityTypedContent: function (activityItem) {
		var r = [];
		if (!Ext.isEmpty(activityItem.galleryMediaInfo.mediaDescription)) {
			r.push({
				xtype: 'component',
				padding: '20 20 10 20',
				html: activityItem.galleryMediaInfo.mediaDescription
			});
		} else {
			r.push({
				xtype: 'component',
				padding: '20 20 0 20'
			});
		}
		r.push({
			xtype: 'sdscImageContainer',
			margin: '0 20 20 20',
			imageParent: 'sdscAbstractWidget',
			imageRatio: (3 / 4),
			imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,
			imageInfo: activityItem.galleryMediaInfo.thumbnailImage,
			listeners: {
				click: 'onImageClick'
			}
		});
		return r;
	},

	onButtonDetailClick: function () {
		/** @type {SDSC.community.activity.GalleryMediaActivityItemOTO} */
		var activityItem = this.getActivityItem();
		this.lookupController().redirectTo('gallery/' + Ext.util.Base64.encode(Ext.JSON.encode(
			{
				galleryId: activityItem.galleryMediaInfo.galleryId,
				galleryMediaId: activityItem.galleryMediaInfo.galleryMediaId
			}
		)), true);
	}
});