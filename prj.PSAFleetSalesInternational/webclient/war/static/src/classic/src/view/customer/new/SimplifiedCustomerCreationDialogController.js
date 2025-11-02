/**
 * SimplifiedCustomerCreationDialogController
 *
 * @author bretislav.kindl
 * @since 17.05.2022
 */
Ext.define('PSAFS.view.customer.new.SimplifiedCustomerCreationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsSimplifiedCustomerCreationDialogController',

	requires: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.NewSimplifiedCustomerITOModel'
	],

	onCancelDialog: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	/**
	 * @return {PSAFS.customer.NewSimplifiedCustomerITO}
	 */
	createNewClientITO: function () {
		const me = this,
			vm = me.getViewModel(),
			/** @type {PSAFS.customer.NewSimplifiedCustomerITO} params */
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('newClientData'), PSAFS.modelGen.customer.NewSimplifiedCustomerITOModel.metadata);

		params.countryId = vm.get('selectedCustomerCountry').getId();
		return params;
	},

	onCreateClient: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.createNewClientITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/createSimplifiedCustomer.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

					if (result.success) {
						/** @type {PSAFS.customer.CustomerCreationResultOTO} */
						const data = result.data;
						if (v.hasListener('newclient')) {
							v.fireEvent('newclient', data);
						}
						me.onCancelDialog();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.Component} component
	 */
	onDialogRender: function (component) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readSimplifiedCustomerCreationDataForNew.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {

					if (result.success) {
						/** @type {PSAFS.customer.SimplifiedCustomerCreationDataOTO} */
						const data = result.data;
						vm.set('newClientData', data);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	}
});