/**
 * Sreeraj Rajappan
 *
 * @author KDS01
 * @since 22-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserManagementSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerUserManagementSubTab',

	requires: [
		'BC.view.tab.SlaveTabPanel',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerUserManagementDataOTOModel',
		'PSAFS.view.customer.user.CustomerUserDataSubTab',
		'PSAFS.view.customer.user.CustomerUserListSubTab',
		'PSAFS.view.customer.user.CustomerUserManagementSubTabController',
		'PSAFS.view.customer.user.CustomerUserManagementSubTabViewModel'
	],

	title: PSAFS.i18n.text.customer.user.title.GLOBAL_CUSTOMER_USER,

	viewModel: { type: 'psafsCustomerUserManagementSubTabViewModel' },
	controller: /*  */ 'psafsCustomerUserManagementSubTabController',

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			flex: 1,
			tabBarHeaderPosition: undefined,
			header: {
				height: 0,
				title: {
					hidden: true,
					flex: 0
				}
			},

			tabItems: [
				{
					xtype: 'psafsCustomerUserListSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerUserManagementDataOTOModel.metadata.viewCustomerUserListPermissionLevel.name
				},
				{
					xtype: 'psafsCustomerUserDataSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerUserManagementDataOTOModel.metadata.viewCustomerUserDataPermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{customerUserManagementData}'
			}
		}
	]
});