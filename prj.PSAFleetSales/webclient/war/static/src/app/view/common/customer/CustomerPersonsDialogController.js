/**
 * CustomerPersonsDialogController
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.common.customer.CustomerPersonsDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerPersonsDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.RequestUtils'
	],

	onSaveDialog: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {},
			selectedCustomerPerson = vm.get('selectedCustomerPerson'),
			customerPersonId = Ext.isObject(selectedCustomerPerson) ? selectedCustomerPerson.id : selectedCustomerPerson;

		dlg.setLoading();

		params.customerSelectionId = vm.get('customerSelectionId');
		params.customerPersonId = customerPersonId;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/addCustomerSelectionMember.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					if (result.success) {
						vm.getParent().getView().getController().onRefresh();
						if (vm.getParent().getStore('gridStore')) {
							vm.getParent().getStore('gridStore').reload();
						}
					}
					dlg.hide();
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCloseDialog: function () {
		var me = this,
			dlg = me.getView();

		dlg.hide();
	}
});