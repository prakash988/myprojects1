/**
 * CustomerUserBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 20-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerUserBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel',
		'PSAFS.view.common.user.UserGridColumnUtils',
		'PSAFS.view.customer.user.CustomerUserBrowseTabController',
		'PSAFS.view.customer.user.CustomerUserBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.common.user.CustomerUserDialog'
	],

	controller: 'psafsCustomerUserBrowseTabController',
	viewModel: {
		type: 'psafsCustomerUserBrowseTabViewModel'
	},

	lazyItems: [{ xtype: 'psafsCustomerUserDialog', lazyConfigName: 'userDialog' }],

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	title: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] ?
		PSAFS.i18n.text.customer.user.title.CUSTOMER_USER :
		PSAFS.i18n.text.customer.user.title.GLOBAL_CUSTOMER_USER,

	bbar: [
		'->',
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
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			pagingConfig: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] ?
				{
					buttons: [
						PSAFS.component.Button.createButtonNew({
							handler: 'onCreateCustomerUser',
							text: PSAFS.i18n.text.customer.user.button.label.CREATECUSTOMERUSER,
							behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
							bind: {
								behavior: '{customerUserCreateBehavior}'
							}
						}),
						'-'
					],
					prependButtons: true
				} : {},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: PSAFS.view.common.user.UserGridColumnUtils.getAllUserGridColumns()
		}
	]
});