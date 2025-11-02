/**
 * Anfrage detail - Historie subtab controller
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmAnfrageHistorieSubTabController',

	requires: [
		'BC.utils.RequestUtils'
	],

	//It manages Update button
	onRefresh: function () {
		const me = this,
			historyStore = me.getViewModel().getStore('historyStore');

		if (historyStore) {
			historyStore.reload();
		}
	},

	onHistoryBeforeLoad: function (store, operation) {
		const vm = this.getViewModel(),
			params = operation.getParams() || {},
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage');
		/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
		let request = {};

		request.idAnfrage = vm.get('idAnfrage');
		request.idHaendler = dataAnfrage.idHaendler;
		request.anlass = dataAnfrage.anlass;

		request = BC.utils.RequestUtils.encodeRequestParams(request);

		operation.setParams(Ext.apply(params, request));
	}
});