/**
 * Slot machine main
 *
 * @author simon.kohout
 * @since 01.08.2017
 */
Ext.define('SDSC.view.slotmachine.main.SlotMachineMain', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSlotMachineMain',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.plugin.Viewport',
		'SDSC.component.main.MainTabPanel',
		'SDSC.view.slotmachine.main.SlotMachineMainController'
	],

	plugins: ['viewport'],

	style: 'background-color: #fff;',

	controller: 'sdscSlotMachineMainController',

	layout: 'fit',

	items: [
		SDSC.component.main.MainTabPanel
	],
	listeners: {
		render: 'onRender'
	}

})