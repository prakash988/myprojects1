/**
 * Main Header Tool Bar
 *
 * @author petr.darbujan
 * @since 04.10.2021
 */
Ext.define('SDBP.component.main.header.MainHeaderToolBar', {
	extend: 'VWG.component.main.toolbar.MainHeaderToolBar',
	alias: 'widget.sdbpMainHeaderToolBar',

	requires: [
		'BC.component.form.DisplayField',
		'Ext.button.Button',
		'SDBP.i18n',
		'SDBP.modelGen.session.UserActionPermissionsOTOModel',
		'VWG.component.main.button.ThemeSwitchButton',
		'VWG.component.main.header.MainHeaderLogout',
		'VWG.component.main.header.MainHeaderUserName'
	],

	toolbarItems: [
		{
			xtype: 'component',
			flex: 1
		},
		{
			xtype: 'bcDisplayField',
			value: SDBP.i18n.text.main.header.MainHeaderToolBar.PRAVACYPOLICYDOCUMENT,
			cls: 'vwg-main-header-user-name',
			labelWidth: 160,
			margin: '0 10 0 0',
			renderer: 'onClickLinkAndDownloadPrivacyPolicyDocument'
		},
		{
			xtype: 'bcDisplayField',
			fieldLabel: '|',
			labelSeparator: null,
			labelWidth: 10
		},
		{
			xtype: 'vwgMainHeaderUserName',
			bind: {
				user: '{userSessionInfo.displayName}'
			},
		},
		{
			xtype: 'box',
			autoEl: 'div',
			cls: 'seat-tb-white-separator',
			width: 1,
			height: 30
		},
		{
			xtype: 'vwgThemeSwitchButton',
			permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.themeSwitchingPermissionLevel.name
		},
		// {
		// 	xtype: 'button',
		// 	text: 'Hilfe',
		// 	height: 28,
		// 	handler: function () {
		// 		//TODO Document download handler
		// 	}
		// },

		// {
		// 	xtype: 'box',
		// 	autoEl: 'div',
		// 	cls: 'seat-tb-white-separator',
		// 	width: 1,
		// 	height: 30
		// },

		{
			xtype: 'vwgMainHeaderLogout',
			text:SDBP.i18n.text.main.header.MainHeaderToolBar.LOGOUT,
			tooltip:SDBP.i18n.text.main.header.MainHeaderToolBar.LOGOUT,
			handler: 'onLogout'
		}
	]
});