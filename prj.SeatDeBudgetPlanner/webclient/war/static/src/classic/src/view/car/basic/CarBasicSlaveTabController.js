/**
 * "Car order" controller
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.basic.CarBasicSlaveTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdbpCarBasicSlaveTabController',

	uses: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {

		const me = this,
			view = me.getView(),
			viewModel = me.getViewModel(),
			carId = viewModel.get('carId');

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'car/readCarBasicData.json',
				tContext: viewModel.get('tContext'),
				params: {
					carId: carId
				}
			})
			.then(function (result) {

				/** @type {SDBP.car.CarBasicDataOTO} */
				const data = result.data;
				if (result.success && data) {
					viewModel.set('basicData', data);
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();
	}
});