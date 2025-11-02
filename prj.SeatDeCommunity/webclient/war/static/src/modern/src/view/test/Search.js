/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 20.11.2018
 */
Ext.define('SDSC.view.test.Search', {
    extend: 'Ext.Panel',
	alias: 'widget.sdscSearch',

	requires: [
		'BC.field.Checkbox',
		'BC.field.TextField',
		'Ext.layout.HBox',
		'Ext.layout.VBox'
	],

	cls: 'widget-panel',
	isSdscWidget: true,
	title: 'verkäufer-Club durchsuchen',
	width: 300,
	height: 250,
	padding: 10,
	layout: {
		type: 'vbox'
	},
	items: [
		{
			xtype: 'bcTextField',
			margin: '20 0 0 0',
			placeholder: 'Suchbegriff'
		},
		{
			xtype: 'container',
			margin: '10 0 0 0',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'bcCheckBox',
					boxLabel: 'Im forum',
					flex: 1
				},
				{
					xtype: 'bcCheckBox',
					boxLabel: 'Mitglieder',
					flex: 1
				}
			]
		},
		{
			xtype: 'button',
			margin: '20 0 0 0',
			ui: 'action round large',
			text: 'Suche'
		}
	]
});