/**
 * Anfrage detail - Historie subtab view model
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageHistorieSubTabViewModel',

	requires: [
		'BC.data.Store',
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageHistorieItemOTOModel'
	],

	stores: {
		historyStore: {
			type: 'bcStore',
			url: 'anfrage/readHistory.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.anfrage.AnfrageHistorieItemOTOModel',
			listeners: {
				beforeload: 'onHistoryBeforeLoad'
			},
			autoLoad: true
		}
	}
});