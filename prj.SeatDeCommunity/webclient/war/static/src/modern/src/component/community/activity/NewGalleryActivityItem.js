/**
 * NewGallery ActivityItem
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.component.community.activity.NewGalleryActivityItem', {
	extend: 'SDSC.component.community.activity.AbstractActivityItem',
	alias: 'widget.sdscNewGalleryActivityItem',

	uses: [
		'Ext.util.Base64',
		'SDSC.view.component.ImageContainer'
	],

	onImageClick: function () {
		var activityItem = this.getActivityItem();
		this.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode(
			{
				galleryId: activityItem.galleryInfo.galleryId
			}
		)), true);
	},

	/**
	 * @param {SDSC.community.activity.GalleryActivityItemOTO} activityItem
	 */
	getActivityTypedContent: function (activityItem) {
		var r = [];
		if (!Ext.isEmpty(activityItem.galleryInfo.galleryDescription)) {
			r.push({
				xtype: 'component',
				padding: '20 20 10 20',
				html: activityItem.galleryInfo.galleryDescription
			});
		}
		r.push({
			xtype: 'sdscImageContainer',
			margin: '0 20 20 20',
			imageParent: 'sdscAbstractWidget',
			imageRatio: (3 / 4),
			imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name,
			imageInfo: activityItem.galleryInfo.thumbnailImage,
			listeners: {
				click: 'onImageClick'
			}
		});
		return r;
	},

	onButtonDetailClick: function () {
		/** @type {SDSC.community.activity.GalleryActivityItemOTO} */
		var activityItem = this.getActivityItem();

		//var model = SDSC.model.community.member.MemberInfoModel.create(activityItem.member);
		this.lookupController().redirectTo('gallery/' + Ext.util.Base64.encode(Ext.JSON.encode({ galleryId: activityItem.galleryInfo.galleryId })), true);
	}

});