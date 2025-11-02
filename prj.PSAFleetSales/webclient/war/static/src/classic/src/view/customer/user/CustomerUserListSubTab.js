/**
 * CustomerUserListSubTab
 *
 * @author KDS01
 * @since 22-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserListSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerUserListSubTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.common.user.CustomerUserDialog',
		'PSAFS.view.common.user.UserGridColumnUtils',
		'PSAFS.view.customer.user.CustomerUserListSubTabController',
		'PSAFS.view.customer.user.CustomerUserListSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerUserListSubTabViewModel' },
	controller: /*  */ 'psafsCustomerUserListSubTabController',

	lazyItems: [{
		xtype: 'psafsCustomerUserDialog',
		lazyConfigName: 'userDialog'
	}],

	layout: 'fit',
	title: PSAFS.i18n.text.admin.title.USERS,

	listeners: {
		activate: 'onActivateRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onCreateCustomerUser',
						text: PSAFS.i18n.text.customer.user.button.label.CREATECUSTOMERUSER,
						behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
						bind: {
							behavior: '{customerUserCreateBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: PSAFS.view.common.user.UserGridColumnUtils.getAllUserGridColumns()
		}
	]
});