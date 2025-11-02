/**
 * ForumListViewModel
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscForumListViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'SDSC.model.community.forum.ForumItemModel'
	],

	stores: {
		forumListStore: {
			type: 'bcGridStore',
			model: 'SDSC.model.community.forum.ForumItemModel',
			url: 'forum/readForumList.json',
			pageSize: 12,
			listeners: {
				responsedata: 'onForumListStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.totalCount',
					rootProperty: 'data.data'
				}
			}
		}
	},

	data: {
		forumCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forumListOrderingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});