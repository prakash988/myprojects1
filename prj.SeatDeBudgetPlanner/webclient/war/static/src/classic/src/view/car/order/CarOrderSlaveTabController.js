/**
 * "Car order" controller
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.order.CarOrderSlaveTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdbpCarOrderSlaveTabController',

	requires: [	],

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
				url: 'car/readCarOrderData.json',
				tContext: viewModel.get('tContext'),
				params: {
					carId: carId
				}
			})
			.then(function (result) {

				/** @type {SDBP.car.CarOrderDataOTO} */
				const data = result.data;
				if (result.success && data) {
					viewModel.set('orderData', data);
					viewModel.getStore('carOrderStore').loadRawData(data.carEquipmentList);
				}

			})
			.always(view.setLoading.bind(view, false))
			.done();
	}
});