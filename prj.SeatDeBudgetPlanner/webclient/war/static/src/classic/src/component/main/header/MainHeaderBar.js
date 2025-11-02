/**
 * Main Header Bar
 *
 * @author petr.darbujan
 * @since 06.10.2021
 */
Ext.define('SDBP.component.main.header.MainHeaderBar', {
	extend: 'VWG.component.main.header.MainHeaderBar',
	alias: 'widget.sdbpMainHeaderBar',

	requires: [
		'Ext.container.Container',
		'SDBP.component.main.header.MainHeaderSystemInfoDialog',
		'SDBP.component.main.header.MainHeaderToolBar',
		'VWG.component.main.header.MainHeaderAppName',
		'VWG.component.main.header.MainHeaderLogo',
		'VWG.component.main.header.MainHeaderSystemInfo'
	],

	items: [
		{
			xtype: 'vwgMainHeaderLogo',
		},
		{
			xtype: 'vwgMainHeaderAppName',
			html: 'Budgetplaner 2.0',
			padding: '25 15 5 15',
		},
		{
			xtype: 'container',
			layout: {
				type: 'hbox'
			},
			flex: 1,
			items: [
				{
					xtype: 'container',
					flex: 1,
					padding: '10 0 0 0',
					items: [
						{
							xtype: 'container',
							style: 'font-size: 11px;',
							cls: 'x-vwg-main-system-info',
							html: SDBP.i18n.text.component.main.header.MainHeaderBar.CONFIDENTIAL
						},
						{
							xtype: 'vwgMainHeaderSystemInfo',
							padding: 0,
							height: 30,
							dialog: {
								xtype: 'sdbpMainHeaderSystemInfoDialog'
								//systemInfo: BC.VersionInfo
							},
							html: Ext.String.format(
								'{0} ({1})',
								BC.VersionInfo.applicationVersion,
								BC.VersionInfo.environment)
						}]
				},
				{
					xtype: 'sdbpMainHeaderToolBar',
					bind: {
						toolbarPermissions: '{userSessionInfo.userActionPermissions}'
					}
				},
			]
		}
	]

});