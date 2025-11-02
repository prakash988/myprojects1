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
		'BC.utils.LinkUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.plugin.Viewport',
		'PSAFS.modelGen.system.StartTabItemOTOModel',
		'PSAFS.utils.MandantUtils',
		'PSAFS.view.common.NorthHeaderPanel',
		'PSAFS.view.common.component.SessionMessageContainer',
		'PSAFS.view.main.MainController',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.main.MainViewModel',
		'PSAFS.view.main.dialogs.ChangeUserRoleDialog',
		'PSAFS.view.password.SystemUserPasswordDialog'
	],

	config: {
		userSessionInfo: undefined,
		startTabs: undefined
	},

	// citroen only
	cls: PSAFS.utils.MandantUtils.getMandantUI('white-background-', BC.userContext),

	lazyItems: [
		{ xtype: 'psafsSystemUserPasswordDialog', lazyConfigName: 'systemUserPasswordDialog' },
		{ xtype: 'psafsChangeUserRoleDialog', lazyConfigName: 'userRoleDialog' }
	],

	viewModel: { type: 'psafsMainViewModel' },
	controller: /*  */ 'psafsMainController',

	plugins: ['viewport'],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'psafsSessionMessageContainer',
			reference: 'sessionMessageContainer'
		},
		{
			xtype: 'container',
			height: 10,
			cls: PSAFS.utils.MandantUtils.getMandantUI('background-', BC.userContext)
		},
		{
			xtype: 'psafsNorthHeaderPanel'
		},
		{
			xtype: 'panel',
			alias: 'widget.psafsSouthPanel',
			hidden: true,
			region: 'south',
			height: 25,
			collapsible: false
		},
		{
			xtype: 'container',
			flex: 1,
			cls: PSAFS.utils.MandantUtils.getMandantUI('white-background-', BC.userContext),
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [PSAFS.view.main.MainTabPanel]
		}
	],

	updateUserSessionInfo: function (userSessionInfo) {
	},

	updateStartTabs: function (startTabs) {
		var fStartTabItemOTO = PSAFS.modelGen.system.StartTabItemOTOModel.metadata,
			tab, i, len;

		startTabs = Ext.Array.from(startTabs);

		for (i = 0, len = startTabs.length; i < len; i++) {
			tab = startTabs[i];

			if (tab.xtype) {
				PSAFS.view.main.MainTabPanel.openTab(tab)
			} else {
				BC.utils.LinkUtils.executeLink(
					tab[fStartTabItemOTO.moduleType.name][BC.ToMetadata.LocalizedItemOTO.fields.id.name],
					[tab[fStartTabItemOTO.ident.name], tab[fStartTabItemOTO.params.name]]);
			}
		}
	},

	listeners: {
		render: 'onRender',
		afterlayout: function () {
			Ext.get('loading').fadeOut({
				duration: 1000
			});
		}
	}
});