Ext.define('HDSM.view.kundenauftragsbank.KundenauftragsbankViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmKundenauftragsbankViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
	],

	uses: [
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankOTOModel'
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
			model: 'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankOTOModel'
		}
	},

	data: {
		filterData: undefined,
		selectedDate: undefined,
		setWerkFilter: false,
		last3MonthsNames: undefined,
		monthColumnId: undefined,
		filterAnwendenDisabled: true

	}
});