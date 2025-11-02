/**
 * Main
 *
 * @author vivek.gn
 * @since 7/25/2019
 */
Ext.define('SDBP.view.main.Main', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdbpMain',
	xtype: 'sdbpMain',

	requires: [
		'BC.component.SessionExpirationWindow',
		'BC.utils.LinkUtils',
		'Ext.layout.container.VBox',
		'Ext.plugin.Viewport',
		'SDBP.component.main.MainHeaderContainer',
		'SDBP.component.main.MainNavigationBar',
		'SDBP.component.main.MainTabPanel',
		'SDBP.component.main.header.MainHeaderBar',
		'SDBP.component.main.header.MainHeaderToolBar',
		'SDBP.modelGen.system.StartTabItemOTOModel',
		'SDBP.view.main.MainController',
		'SDBP.view.main.MainViewModel'
	],
	plugins: ['viewport'],

	viewModel: { type: 'sdbpMainViewModel' },
	controller: /*  */ 'sdbpMainController',

	cls: BC.theme,

	style: 'background-color: #fff;',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	listeners: {
		afterlayout: function () {
			Ext.get('loading').fadeOut({
				duration: 1000
			});
		}
	},
	items: [
		{
			xtype: 'sdbpMainHeaderBar',
		},

		//SDBP.component.main.MainHeaderContainer,
		{
			xtype: 'sdbpMainNavigationBar',
			bind: {
				toolbarPermissions: '{userSessionInfo.userActionPermissions}'
			}
		},
		SDBP.component.main.MainTabPanel,
		{
			xtype: 'bcSessionExpirationWindow',
			reference: 'expirationWindow',
			listeners: {
				afterSessionExpiration: 'afterSessionExpiration',
				refreshSession: 'onSessionRefresh'
			}
		}
	],

	config: {
		userSessionInfo: undefined,
		startTabs: undefined
	},

	updateStartTabs: function (startTabs) {
		var fStartTabItemOTO = SDBP.modelGen.system.StartTabItemOTOModel.metadata,
			tab, i, len;

		startTabs = Ext.Array.from(startTabs);

		for (i = 0, len = startTabs.length; i < len; i++) {
			tab = startTabs[i];
			BC.utils.LinkUtils.executeLink(
				tab[fStartTabItemOTO.moduleType.name],
				[tab[fStartTabItemOTO.ident.name], tab[fStartTabItemOTO.params.name]]);
		}
	}
});