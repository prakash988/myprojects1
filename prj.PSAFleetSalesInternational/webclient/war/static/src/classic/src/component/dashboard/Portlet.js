/**
 * Portlet
 *
 * @author adam.dressler
 * @since 29.03.2019
 */
Ext.define('PSAFS.component.dashboard.Portlet', {
	extend: 'Ext.dashboard.Part',
	alias: 'part.psafsPortlet',

	requires: [
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'PSAFS.i18n'
	],

	uses: [
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.panel.Tool'
	],

	viewTemplate: {
		minWidth: 300,
		layout: 'fit',
		collapsed: false,
		closable: false,
		resizable: false,
		height: 200,
		portletButtonConfig: undefined
	},

	createView: function (config) {

		var me = this,
			view = me.callParent([config]),
			tools = view.tools,
			items = view.items,
			layout = view.layout,
			portletButtonConfig = view.portletButtonConfig;

		var refresh = [{
			xtype: 'tool',
			type: 'refresh',
			callback: function () {
				if (this.up('dashboard-panel') && this.up('dashboard-panel').getController()){
					this.up('dashboard-panel').getController().onRefresh()
				}
			}
		}];

		view.cls = view.cls || '';
		view.cls = view.cls + ' psafs-portlet ' + 'psafs-portlet-psa';

		tools = Ext.isArray(tools)
			? tools.concat(refresh)
			: refresh;

		if (portletButtonConfig) {
			portletButtonConfig = Ext.apply({
				xtype: 'button',
				scale: 'portlet',
				margin: '0 10 0 10'
			}, portletButtonConfig);

			items = [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						portletButtonConfig,
						{
							xtype: 'container',
							layout: layout,
							items: items
						}
					]
				},
				// {
				// 	flex: 1
				// },
				// {
				// 	xtype: 'container',
				// 	width: 420,
				// 	cls: 'margin-top-5',
				// 	padding: '0 5 0 20',
				// 	html: PSAFS.i18n.text.carBonus.field.label.WARNING,
				// 	style: {}
				// }
			];
			layout = {
				type: 'vbox',
				align: 'top'
			}
		}

		if (view.header){
			view.header.cls = 'portlet-header-psa'
		}else{
			view.header = {cls: 'portlet-header-psa'}
		}

		view.tools = tools;
		view.items = items;
		view.layout = layout;
		view.listeners = view.listeners || {};
		view.listeners.scope = 'self.controller';

		return view;
	}

});
