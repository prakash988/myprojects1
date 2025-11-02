/**
 * Main Header Bar
 *
 * @author bretislav.kindl
 * @since 05.08.2022
 */
Ext.define('PSAFS.component.main.MainHeaderBar', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsMainHeaderBar',

	requires: [
		'Ext.layout.HBox',
	],

	height: 90,
	padding: '0 0 0 15',

	singleton: true,

	cls: 'main-header-bar',

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	items:[
		{
			xtype: 'component',
			cls: 'app-header-logo',
		},
		{
			xtype: 'component',
			flex: 1,
		},
		{
			xtype: 'button',
			iconCls: 'menu-burger-icon',
			handler: function (){
				Ext.Viewport.showMenu('right');
			}
		}
	]
});