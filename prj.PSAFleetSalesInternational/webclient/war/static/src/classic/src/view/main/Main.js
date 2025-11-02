/**
 * This class is the main view for the application. It is specified in app.js as the "mainView"
 * property. That setting automatically applies the "viewport" plugin causing this view to become
 * the body element (i.e., the viewport).
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('PSAFS.view.main.Main', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsMain',

	requires: [
		'BC.ToMetadata',
		'BC.component.SessionExpirationWindow',
		'BC.utils.LinkUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.plugin.Viewport',
		'PSAFS.component.main.MainHeaderBar',
		'PSAFS.component.main.MainNavigationBar',
		'PSAFS.modelGen.system.StartTabItemOTOModel',
		'PSAFS.view.common.component.SessionMessageContainer',
		'PSAFS.view.main.MainController',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.main.MainViewModel',
		'PSAFS.view.main.dialogs.ChangeUserLanguageDialog',
		'PSAFS.view.main.dialogs.ChangeUserRoleDialog'
	],

	plugins: ['viewport'],

	viewModel: { type: 'psafsMainViewModel' },
	controller: /*  */ 'psafsMainController',

	config: {
		userSessionInfo: undefined,
		startTabs: undefined
	},

	cls: 'main-view',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender',
		afterrender: 'afterRender',
		afterlayout: function () {
			Ext.get('loading').fadeOut({
				duration: 1000
			});
		}
	},

	lazyItems: [
		{ xtype: 'psafsChangeUserRoleDialog', lazyConfigName: 'userRoleDialog' },
		{ xtype: 'psafsChangeUserLanguageDialog', lazyConfigName: 'userLanguageDialog' }
	],

	items: [
		{
			xtype: 'psafsSessionMessageContainer',
			reference: 'sessionMessageContainer'
		},
		PSAFS.component.main.MainHeaderBar,
		{
			xtype: 'psafsMainNavigationBar',
			bind: {
				toolbarPermissions: '{userActionPermissions}'
			}
		},
		// {
		// 	xtype: 'container',
		// 	height: 10,
		// 	cls: 'background-psa'
		// },
		PSAFS.view.main.MainTabPanel,
		{
			xtype: 'bcSessionExpirationWindow',
			reference: 'expirationWindow',
			listeners: {
				afterSessionExpiration: 'afterSessionExpiration',
				refreshSession: 'onSessionRefresh'
			}
		}
	],

	// updateUserSessionInfo: function (userSessionInfo) {
	// },

	updateStartTabs: function (startTabs) {
		const fStartTabItemOTO = PSAFS.modelGen.system.StartTabItemOTOModel.metadata;
		let	tab, i, len;

		startTabs = Ext.Array.from(startTabs);

		for (i = 0, len = startTabs.length; i < len; i++) {
			tab = startTabs[i];

			if (tab.xtype) {
				PSAFS.view.main.MainTabPanel.openTab(tab)
			} else {
				BC.utils.LinkUtils.executeLink(
					tab[fStartTabItemOTO.viewType.name],
					[tab[fStartTabItemOTO.ident.name], tab[fStartTabItemOTO.params.name]]);
			}
		}
	}
});