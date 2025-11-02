/**
 * "Car order" view model
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.basic.CarBasicSlaveTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarBasicSlaveTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	data: {
		/** @type {SDBP.car.CarBasicDataOTO} */
		basicData: null
	}
});