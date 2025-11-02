/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 24.04.2019
 */
Ext.define('SDSC.component.community.activity.GalleryMediaArticleActivityItem', {
	extend: 'SDSC.component.community.activity.ForumArticleActivityItem',
	alias: 'widget.sdscGalleryMediaArticleActivityItem',

	onButtonDetailClick: function () {
		/** @type {SDSC.community.activity.GalleryMediaArticleActivityItemOTO|GalleryMediaArticleActivityItemOTO} */
		var activityItem = this.getActivityItem();

		this.lookupController().redirectTo('gallery/' + Ext.util.Base64.encode(Ext.JSON.encode(
			{
				articleId: activityItem.articleInfo.articleId,
				galleryId: activityItem.articleInfo.galleryId,
				galleryMediaId: activityItem.articleInfo.galleryMediaId
			}
		)), true);
	}

});