/**
 * Main Footer Bar
 *
 * @author bretislav.kindl
 * @since 08.08.2022
 */
Ext.define('PSAFS.component.main.MainFooterBar', {
	extend: 'Ext.Toolbar',
	alias: 'widget.psafsMainFooterBar',

	requires: [
		'Ext.layout.Fit'
	],

	docked: 'bottom',
	layout:{
		pack: 'center',
		type: 'fit'
	},
	hidden: true,
	height: 50,
	margin: '1 0 0 0',
	style: 'border-top: 1px solid black;',
	items: [
		{
			xtype: 'component',
			html: '<a href="" target="_blank">Fleet Sales</a>'
		},
		{
			xtype: 'component',
			html: '|',
			margin: '0 10',
		},
		{
			xtype: 'component',
			html: '<a href="" target="_blank">Protocol Management</a>'
		},
		{
			xtype: 'component',
			html: '|',
			margin: '0 10',
		},
		{
			xtype: 'component',
			html: '<a href="" target="_blank">Financial Approval</a>'
		},
		{
			xtype: 'component',
			html: '|',
			margin: '0 10',
		},
		{
			xtype: 'component',
			html: '<a href="" target="_blank">Legal Notice</a>'
		}
	]
});