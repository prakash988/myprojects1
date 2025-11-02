/**
 * Bluelink Aktivierungsrate Tab ViewModel
 *
 * @author mariia.myhulia
 * @since 11.07.2023
 */
Ext.define('HDSM.view.bluelinkaktivierungsrate.BluelinkAktivierungsrateViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBluelinkAktivierungsrateViewModel',


	requires: [
		'BC.data.Store',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory'
	],


	stores: {
		uebersichtStore: {
			type: 'tree',
			root: {
				visible: false
			},
			proxy: {
				type: 'memory'
			},
		},
		selectedDateStore: {
			type: 'bcStore',
			proxy: 'memory',
		},
	},

	data: {
		filterData: undefined,
		selectedDate: undefined,
		filterAnwendenDisabled: true,
		showDelivered: undefined,

		portletSelectedDate: undefined,
		portletShowDelivered: undefined
	}
});