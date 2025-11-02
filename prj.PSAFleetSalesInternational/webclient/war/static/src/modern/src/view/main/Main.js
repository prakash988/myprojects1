/**
 * This class is the main view for the application. It is specified in app.js as the "mainView"
 * property. That setting automatically applies the "viewport" plugin causing this view to become
 * the body element (i.e., the viewport).
 *
 * @author bretislav.kindl
 * @since 04.08.2022
 */
Ext.define('PSAFS.view.main.Main', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsMain',

	requires: [
		'BC.utils.LinkUtils',
		'Ext.layout.Fit',
		'Ext.layout.VBox',
		'PSAFS.component.ResponsiveContainer',
		'PSAFS.component.main.MainFooterBar',
		'PSAFS.component.main.MainHeaderBar',
		'PSAFS.modelGen.system.StartTabItemOTOModel',
		'PSAFS.view.main.MainController',
		'PSAFS.view.main.MainViewModel'
	],

	viewModel: { type: 'psafsMainViewModel' },

	controller: 'psafsMainController',

	cls: 'main-view',

	listeners: {
		initialize: 'onRefresh'
	},

	config: {
		userSessionInfo: null,
		startTabs: null
	},

	layout: {
		type: 'fit'
	},
	flex: 1,
	scrollable: false,

	items: [
		{
			xtype: 'psafsResponsiveContainer',
			cls: 'main-responsive-container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			style: 'margin: 0 auto;',
			scrollable: true,
			width: 1140,
			responsiveConfig: {
				extra_small: {
					width: '100%'
				},
				small: {
					width: '100%'
				},
				medium: {
					width: '100%'
				},
				large: {
					width: '100%'
				},
				extra_large: {
					width: 1140
				}
			},
			items: [
				PSAFS.component.main.MainHeaderBar,
				PSAFS.component.main.MainBodyBar,
				{
					xtype: 'psafsMainFooterBar'
				}
			]
		}
	],

	updateStartTabs: function (startTabs) {
		const fStartTabItemOTO = PSAFS.modelGen.system.StartTabItemOTOModel.metadata;
		let tab, i, len;

		startTabs = Ext.Array.from(startTabs);

		for (i = 0, len = startTabs.length; i < len; i++) {
			tab = startTabs[i];

			if (tab.xtype) {
				PSAFS.component.main.MainBodyBar.openView(tab);
			} else {
				BC.utils.LinkUtils.executeLink(
					tab[fStartTabItemOTO.viewType.name],
					[tab[fStartTabItemOTO.ident.name], tab[fStartTabItemOTO.params.name]]);
			}
		}
	}
});