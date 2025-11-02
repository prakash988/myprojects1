/**
 * NewGallery ActivityContainer
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.view.community.member.activityContainers.NewGalleryActivityContainer', {
	extend: 'SDSC.view.community.member.activityContainers.MemberActivityContainer',
	alias: 'widget.sdscNewGalleryActivityContainer',

	// updateActivityItem: function (activityItem) {
	// 	this.callParent(arguments);
	//
	// 	var controller = this.lookupController(),
	// 		forumLinkFn = function () {
	// 			var model = SDSC.model.community.forum.ForumArticleInfoModel
	// 				.create(articleInfo);
	//
	// 			controller.redirectTo(model, true)
	// 		};
	// 	this.add({
	// 		xtype: 'component',
	// 		html: "<span>" + title + '</span>' + '   ' + '[' + BC.utils.LinkUtils.generateLink(SDSC.i18n.text.KEY20, forumLinkFn) + ']'
	// 	});
	// }

	/**
	 *
	 * @param {component.community.activity.GalleryActivityItemOTO} activityItem
	 */
	updateActivityItem: function (activityItem) {
		if (!this.rendered) {
			this.on({ painted: this.updateActivityItem.bind(this, activityItem), single: true });
			return;
		}

		this.updateMember(activityItem.member);

		this.getTextBox().setHtml(
			"<span class = 'activity-text-dark-grey'>" + activityItem.text + '</span><br/>' +
			"<span>" + BC.utils.DateUtils.formatDate(activityItem.activityAt, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds) + '</span>'
		);
	}
});