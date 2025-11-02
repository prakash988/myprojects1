/**
 * Main Header Bar
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2018
 */
Ext.define('SDSC.component.view.main.MainHeaderBar', {
	extend: 'SDSC.component.ResponsiveContainer',
	alias: 'widget.sdscMainHeaderBar',

	requires: [
		'Ext.layout.HBox',
		'SDSC.utils.DepartmentUtils'
	],


	layout: {
		type: 'hbox',
		align: 'stretch'
	},
	height: 300,
	responsiveConfig: {
		extra_small: {
			height: 120
		},
		small: {
			height: 140
		},
		medium: {
			height: 190
		},
		large: {
			height: 250
		},
		extra_large: {
			height: 300
		}
	},

	items: [
		{
			xtype: 'container',
			//cls: 'app-logo-background'
			cls: SDSC.utils.DepartmentUtils.getDepartmentUI('app-logo-background')
		},
		// {
		// 	xtype: 'container',
		// 	html: '<div class="sdsc-text-logo"><span class="light-font">SEAT </span> <br> <span class="bold-font">VerkäuferClub</span></div>',
		// 	cls: 'text-logo-container'
		// }
	]
});