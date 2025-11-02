/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 17. 5. 2019
 */
Ext.define('SDSC.view.community.member.activityContainers.NewGalleryMediaActivityContainer', {
	extend: 'SDSC.view.community.member.activityContainers.MemberActivityContainer',
	alias: 'widget.sdscNewGalleryMediaActivityContainer',

	requires: [
		'BC.utils.LinkUtils',
		'SDSC.i18n',
		'Ext.util.Base64'
	],

	/**
	 *
	 * @param {SDSC.community.activity.GalleryMediaActivityItemOTO} activityItem
	 */
	updateActivityItem: function (activityItem) {

		if (!this.rendered) {
			this.on({ painted: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		this.callParent(arguments);

		var cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,
			activityType = activityItem.activityType;
		var link = '[' + BC.utils.LinkUtils.generateLink(
			SDSC.i18n.text.KEY50,
			this.lookupController().redirectTo.bind(
				null,
				SDSC.EnumMetadata.view.ViewType.constants.GALLERY.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode(
				{
					galleryId: activityItem.galleryMediaInfo.galleryId,
					galleryMediaId: activityItem.galleryMediaInfo.galleryMediaId
				}
				))
			))
			+ ']';

		if (activityType === cCommunityActivityType.NEW_GALLERY_MEDIA.name) {
			this.getTextBox().setHtml('<span>' + activityItem.text + '</span>' + '   ' + link);
		}
	}
});