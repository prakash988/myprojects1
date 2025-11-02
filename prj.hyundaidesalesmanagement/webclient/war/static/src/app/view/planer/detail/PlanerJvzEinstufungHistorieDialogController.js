/**
 * planer einstufung historie dialog controller
 *
 * @author Ladislav Solana
 * @since 14-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerJvzEinstufungHistorieDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPlanerJvzEinstufungHistorieDialogController',
	requires: [
		'BC.utils.RequestUtils',
	],

	onRender: function () {
		const vm = this.getViewModel();
		/**
		 * @type HDSM.planer.PlanerRequestITO
		 */
		const params = {};
			params.idHaendler = vm.get('idHaendler');
			params.jahr= vm.get('jahr');
		const planerName = this.getViewModel().get('planerName');
		BC.utils.RequestUtils.encodeRequestParams(params);
		const view = this.getView();
		Ext.suspendLayouts();
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readJVZHistorie.json`,
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				if (result.success && result.data) {
					vm.getStore('historieGridStore').setData(result.data);
				}
				view.setLoading(false);
			})
			.done();
		Ext.resumeLayouts();
	}
});

