/**
 * "Car order" view model
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.order.CarOrderSlaveTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarOrderSlaveTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'SDBP.modelGen.car.CarEquipmentOTOModel'
	],

	stores: {
		carOrderStore: {
			type: 'bcGridStore',
			model: SDBP.modelGen.car.CarEquipmentOTOModel
		}
	},

	data: {
		/** @type {SDBP.car.CarOrderDataOTO} */
		orderData: null
	}
});