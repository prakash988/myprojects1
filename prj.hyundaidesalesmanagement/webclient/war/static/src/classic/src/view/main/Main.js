/**
 * This class is the main view for the application. It is specified in app.js as the "mainView"
 * property. That setting automatically applies the "viewport" plugin causing this view to become
 * the body element (i.e., the viewport).
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('HDSM.view.main.Main', {
	extend: 'Ext.container.Container',
	alias: 'widget.hdsmMain',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.plugin.Viewport',
		'HDSM.view.common.NorthHeaderPanel',
		'HDSM.view.main.MainController',
		'HDSM.view.main.MainTabPanel',
		'HDSM.view.main.MainViewModel',
		'HDSM.view.main.dialogs.ChangeBenutzerRolleDialog'
	],

	config: {
		benutzerSessionInfo: undefined
	},

	cls: 'white-background-hyundai',

	lazyItems: [
		{ xtype: 'hdsmChangeBenutzerRolleDialog', lazyConfigName: 'benutzerRolleDialog' }

	],

	viewModel: { type: 'hdsmMainViewModel' },
	controller: 'hdsmMainController',

	plugins: ['viewport'],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'hdsmNorthHeaderPanel'
		},
		{
			xtype: 'panel',
			alias: 'widget.hdsmSouthPanel',
			hidden: true,
			region: 'south',
			height: 25,
			collapsible: false
		},
		{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [HDSM.view.main.MainTabPanel]
		}
	],

	updateBenutzerSessionInfo: function (benutzerSessionInfo) {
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