/**
 * AdminDetailTab
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.admin.AdminDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsAdminDetailTab',

	requires: [
		'BC.view.tab.SlaveTabPanel',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.AdminManagementPermissionOTOModel',
		'PSAFS.view.admin.AdminDetailTabController',
		'PSAFS.view.admin.AdminDetailTabViewModel',
		'PSAFS.view.admin.user.UserBrowseTab',
		'PSAFS.view.customer.interest.CustomerInterestBrowseSubTab'
	],

	controller: /*  */ 'psafsAdminDetailTabController',
	viewModel: { type: 'psafsAdminDetailTabViewModel' },

	title: PSAFS.i18n.text.admin.title.ADMIN,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRefresh'
	},

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'customerSlaveTabPanel',
			//cls: 'header-padding-10',
			flex: 1,
			tabItems: [
				{
					xtype: 'psafsUserBrowseTab',
					tabPermissionName: PSAFS.modelGen.admin.AdminManagementPermissionOTOModel.metadata.viewUserBrowsePermissionLevel.name
				},
				{
					xtype: 'psafsCustomerInterestBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.admin.AdminManagementPermissionOTOModel.metadata.viewCustomerInterestBrowsePermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{adminDetailData}'
			}
		}
	]
});