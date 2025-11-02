/**
 * FavouriteForumTopicListWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.widgets.forum.FavouriteForumTopicListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscFavouriteForumTopicListWidgetController',

	onForumTopicItemSelect: function (c, rec) {
		var me = this;

		me.redirectTo(rec, true);
	}
});