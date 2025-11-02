/**
 * Sales Analysis Detail Tab Model
 *
 * @author bretislav.kindl
 * @since 09.05.2022
 */
Ext.define('PSAFS.view.sales.detail.SalesAnalysisDetailTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSalesAnalysisDetailTabModel',

	requires: [
		'BC.data.GridStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.sales.SaleCarModelOptionItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.sales.SaleCarModelOptionItemOTOModel',
			proxy: {
				type: 'memory'
			},
		}
	},

	data: {
		saleId: null,
		currencySymbol: null
	}
});