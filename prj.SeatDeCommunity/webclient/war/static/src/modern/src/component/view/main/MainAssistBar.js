/**
 * MainHeaderContainer
 *
 * @author Sreeraj Rajappan
 * @since 13-11-2018
 */
Ext.define('SDSC.component.view.main.MainAssistBar', {
	extend: 'Ext.Toolbar',
	alias: 'widget.sdscMainAssistBar',

	requires: [
		'Ext.field.trigger.Menu',
		'SDSC.view.component.ImageBox'
	],

	shadow: false,
	cls: '',
	items: [
		{
			xtype: 'component',
			itemId: 'headerLogo',
			cls: 'header-logo',
			width: 241,
			height: 18
		},
		'->',
		{
			xtype: 'component',
			margin: '0 12 0 4',
			userCls: 'main-user-name',
			bind: {
				html: '<p style="font-size: 0.8em;">{userName}</p>'
			}
		},
		{
			xtype: 'sdscImageBox',
			imageSize: 35,
			userCls: 'circular',
			alt: 'Current user image',
			reference: 'userProfileAvatar'
		},
		{
			xtype: 'menutrigger',
			cls: 'sdsc-menu-trigger',
			menu: [
				{
					text: 'Logout',
					cls: 'pop-up-menu-button',
					handler: 'onLogout'
				}
			]
		}
	]
});