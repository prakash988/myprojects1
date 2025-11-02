/**
 * Car Model detail ViewModel
 *
 * @author ilja.meleskevic
 * @since 17/07/2023
 */
Ext.define('SDBP.view.carModel.detail.CarModelDetailViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarModelDetailViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.CarModelDetailOTOModel'
	],
	stores: {
		availableCarBrands: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'carmodel/getAvailableCarBrandList.json',
			model: 'BC.model.KeyValueModel',
			addEmptyValue: false
		}
	},
	formulas: {
		tabTitle: {
			bind: 'Car Model: {carModelDetail.' + SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carModelName.name + '}',
			get: function (val) {
				return val ? val : SDBP.i18n.text.view.carModel.detail.CarModelDetail.TITLE;
			}
		}
	},

	data: {
		sourceCarModelId: null,
		carModelId: null,
		/** @type {SDBP.admin.car.CarModelDetailOTO} carModelDetail */
		carModelDetail: null,
		tabMode: BC.utils.BehaviorUtils.modes.view
	}
});