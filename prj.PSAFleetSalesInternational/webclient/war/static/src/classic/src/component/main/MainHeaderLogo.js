/**
 * Main Header Logo
 *
 * @author bretislav.kindl
 * @since 04.08.2020
 */
Ext.define('PSAFS.component.main.MainHeaderLogo', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsMainHeaderLogo',

	requires: [
		'Ext.layout.container.VBox'
	],

	config: {
		mainHeaderText: '',
		secondaryHeaderText: ''
	},

	layout: {
		type: 'vbox',
		align: 'begin'
	},

	cls: 'main-header-logo',

	items: [
		{
			xtype: "component",
			cls: "header-text-main"
		},
		{
			xtype: "component",
			cls: "header-text-second"
		}
	],

	updateMainHeaderText: function (newText, oldText) {
		var me = this;
		me.items[0].html = newText;
	},

	updateSecondaryHeaderText: function (newText, oldText) {
		var me = this;
		me.items[1].html = newText;
	}

});