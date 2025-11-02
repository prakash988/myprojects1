/**
 * Created by martin.princ on 2.7.2015.
 */
Ext.define('HDSM.overrides.Portlet', {
	override: 'BC.component.dashboard.Portlet',

	requires: [
		'Ext.layout.container.Fit'
	],

	uses: [
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.panel.Tool'
	],

	cls: 'portlet-border',

	viewTemplate: {
		minWidth: 300,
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
		const me = this
		const view = me.callSuper([config]);
		let tools = view.tools;
		let items = view.items;
		let layout = view.layout;
		let portletButtonConfig = view.portletButtonConfig;

		const refresh = [{
			xtype: 'tool',
			type: 'refresh',
			callback: function () {
				if (this.up('dashboard-panel') && this.up('dashboard-panel').getController()) {
					this.up('dashboard-panel').getController().onRefresh()
				}
			}
		}];

		view.cls = view.cls || '';
		// view.cls = view.cls + ' hdsm-portlet ' + HDSM.utils.MandantUtils.getMandantUI('hdsm-portlet-', BC.benutzerContext);
		view.cls = view.cls + 'hdsm-portlet';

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

		// if (view.header){
		// 	view.header.cls = HDSM.utils.MandantUtils.getMandantUI('portlet-header-', BC.benutzerContext)
		// }else{
		// 	view.header = {cls: HDSM.utils.MandantUtils.getMandantUI('portlet-header-', BC.benutzerContext)}
		// }

		if (view.header) {
			view.header.cls = 'portlet-header'
		} else {
			view.header = { cls: 'portlet-header' }
		}

		view.tools = tools;
		view.items = items;
		view.layout = layout;
		view.listeners = view.listeners || {};
		view.listeners.scope = 'self.controller';

		return view;
	}
});