/**
 * Car detail tab ViewModel
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.CarDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'SDBP.i18n'
	],

	formulas: {

		title: {
			bind: '{comNumber}',
			get: function (comNumber) {
				return Ext.String.format(SDBP.i18n.text.car.title.CAR_DETAIL_TITLE_TPL, comNumber || '')
			}
		}
	},

	data: {
		carId: null,
		comNumber: null,
		/** @type {SDBP.car.CarDetailOTO|null} */
		detailData: null
	}
});