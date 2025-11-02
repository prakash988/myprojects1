/**
 * Haendler detail tab controller
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.haendler.detail.basisdaten.BasisdatenSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmBasisdatenSubTabController',

	requires: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		const params = {};

		params.idHaendler = vm.get('idHaendler');

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `haendler/readHaendlerDetailBasisdaten.json`,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;
				if (result.success && data) {
					vm.set('basisdatenData', data);
				}
				view.setLoading(false);
			})
			.done();
	}
});
