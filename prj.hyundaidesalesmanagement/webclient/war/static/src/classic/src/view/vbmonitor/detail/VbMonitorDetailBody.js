/**
 * Vb Monitor detail body view
 *
 * @author solan
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailBody', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmVbMonitorDetailBody',

	requires: [
		'BC.modelGen.MessageOTOModel',
		'BC.view.tab.SlaveTabPanel',
		'Ext.form.Label',
		'Ext.layout.container.Container',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailBodyViewModel',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailBodyController'
	],

	controller: 'hdsmVbMonitorDetailBodyController',
	viewModel: { type: 'hdsmVbMonitorDetailBodyViewModel' },

	listeners: {
		refresh: 'onRefresh'
	},

	layout: 'container',

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'vbMonitorSlaveTabs',
			flex: 1,
			height: 600,
			bind: {
				behavior: '{vbMonitorDataBehavior}',
				hidden: '{!hasVbMonitorData}'
			},
			items: []
		},
		{
			xtype: 'label',
			margin: '5 10 10 10',
			width: '100%',
			bind: {
				behavior: '{vbMonitorDataMessageBehavior}',
				text: '{vbMonitorDataMessage.' + BC.modelGen.MessageOTOModel.metadata.text.name + '}',
			}
		}
	]
});