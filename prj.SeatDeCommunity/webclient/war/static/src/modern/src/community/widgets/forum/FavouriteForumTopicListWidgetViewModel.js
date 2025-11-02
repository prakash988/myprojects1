/**
 * FavouriteForumTopicListWidgetViewModel
 *
 * @author Sreeraj Rajappan
 * @since 13-12-2018
 */
Ext.define('SDSC.community.widgets.forum.FavouriteForumTopicListWidgetViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscFavouriteForumTopicListWidgetViewModel',

	requires: [
		'BC.data.Store',
		'SDSC.model.community.forum.ForumTopicInfoModel'
	],

	stores: {
		favouriteForumTopicStore: {
			type: 'bcStore',
			model: 'SDSC.model.community.forum.ForumTopicInfoModel',
			url: 'forum/readFavouriteForumTopicBrowseView.json',
			pageSize: 12
		}
	},

    data: {}
});