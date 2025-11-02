/**
 * Created by martin.princ on 2.7.2015.
 */
Ext.define('PSAFS.overrides.Portlet', {
	override: 'BC.component.dashboard.Portlet',

	requires: [
		'Ext.layout.container.Fit'
	],

	uses: [
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.panel.Tool'
	],

	viewTemplate: {
		minWidth : 300,
		layout: 'fit',
		collapsed: false,
		closable: false,
		resizable: false,
		height: 200,
		portletButtonConfig: undefined
	},

	initComponent: function () {
		this.callParent(arguments);
	},

	createView: function (config) {
		var me = this,
			view = me.callSuper([config]),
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
				portletButtonConfig,
				{
					xtype: 'container',
					layout: layout,
					//margin: '10 0',
					items: items
				}
			];
			layout = {
					type: 'hbox',
					align: 'top'
				}
		}


		view.tools = tools;
		view.items = items;
		view.layout = layout;
		view.listeners = view.listeners || {};
		view.listeners.scope = 'self.controller';

		return view;
	}
});