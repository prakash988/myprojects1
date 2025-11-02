/**
 * Car detail tab controller
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.CarDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarDetailTabController',

	requires: [
		'BC.utils.CommonUtils'
	],

	uses: [
		'BC.utils.RequestUtils',
	],

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {

		const me = this,
			view = me.getView(),
			viewModel = me.getViewModel(),
			carId = viewModel.get('carId');

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'car/readCarDetail.json',
				tContext: viewModel.get('tContext'),
				params: {
					carId: carId
				}
			})
			.then(function (result) {

					/** @type {SDBP.car.CarDetailOTO} */
					const data = result.data;
					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							viewModel.set('detailData', data);
						});
					}
				}
			)
			.always(view.setLoading.bind(view, false))
			.done();
	}
});