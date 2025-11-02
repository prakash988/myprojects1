/**
 * Main Menu Bar
 *
 * @author bretislav.kindl
 * @since 10.08.2022
 */
Ext.define('PSAFS.component.main.MainMenuBar', {
	extend: 'Ext.ActionSheet',
	alias: 'widget.psafsMainMenuBar',

	requires: [
		'BC.i18n',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'PSAFS.component.main.MainMenuBarController',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	controller: 'psafsMainMenuBarController',

	side: 'right',
	layout: {
		type: 'vbox'
	},
	bbar:[
		{
			xtype: 'button',
			ui: 'decline',
			text: 'Log Out',
			handler: 'onLogout'
		}
	],
	items: [
		{
			xtype: 'titlebar',
			docked: 'top',
			margin: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
				? '0 1 0 0'
				: '0',
			title: Ext.String.format(
				'{0}: {1}', BC.i18n.text.common.grid.col.user.TITLE,
				BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.displayName.name]
			),
			items: [
				{
					xtype: 'image',
					cls: 'fa fa-user',
					align: 'left',
					margin: '0 10 0 0'
				}
			]
		},
		{
			xtype: 'button',
			text: 'Language',
			iconCls: 'psafs-flag-icon-' + BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.language.name].code,
			menu: {
				xtype: 'menu',
				listeners: {
					show: 'onLanguageMenuShow'
				},
				items: []
			}
		}
	]
});