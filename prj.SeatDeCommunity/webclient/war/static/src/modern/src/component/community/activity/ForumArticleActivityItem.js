/**
 * ForumArticle ActivityItem
 *
 * @author petr.darbujan
 * @since 24.04.2019
 */
Ext.define('SDSC.component.community.activity.ForumArticleActivityItem', {
	extend: 'SDSC.component.community.activity.AbstractActivityItem',
	alias: 'widget.sdscForumArticleActivityItem',

	uses: [
		'Ext.util.Base64'
	],


	/**
	 * @param {SDSC.community.activity.ForumArticleActivityItemOTO} activityItem
	 */
	getActivityTypedContent: function (activityItem) {
		var r = [];
		if (!Ext.isEmpty(activityItem.articleAbstract)) {
			r.push({
				xtype: 'component',
				padding: '8 20 8 20',
				html: activityItem.articleAbstract
			});
		}
		r.push(this.getSectionSeparatorConfig());
		r.push(this.getToolbarConfig(activityItem));
		return r;
	},

	onButtonDetailClick: function () {
		/** @type {SDSC.community.activity.ForumArticleActivityItemOTO} */
		var activityItem = this.getActivityItem();

		this.lookupController().redirectTo('topic/' + Ext.util.Base64.encode(Ext.JSON.encode(
			{
				articleId: activityItem.articleInfo.articleId,
				forumTopicId: activityItem.articleInfo.forumTopicId
			}
		)), true);
	}

});