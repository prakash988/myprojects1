/**
 * Maintenance view
 *
 * @author simon.kohout
 * @since 17.05.2019
 */
Ext.define('SDSC.view.main.Maintenance', {
	extend: 'Ext.Container',
	alias: 'widget.sdscMaintenance',

	requires: [
		'Ext.layout.VBox',
		'SDSC.view.main.MaintenanceController',
		'SDSC.view.main.MaintenanceViewModel'
	],

	controller: 'sdscMaintenanceController',
	viewModel: { type: 'sdscMaintenanceViewModel' },

	listeners: {
		painted: 'painted'
	},

	items: [{
		xtype: 'container',
		cls: 'coming-soon-logo-wrap',
		layout: {
			type: 'vbox',
			align: 'center',
			pack: 'center'
		},
		items: [{
			xtype: 'container',
			margin: '0 20',
			cls: 'coming-soon-logo'
		}, {
			xtype: 'container',
			reference: 'countdown',
			margin: '10 20',
			html: '',
			cls: 'coming-soon-logo-countdown'
		}]
	}]
});