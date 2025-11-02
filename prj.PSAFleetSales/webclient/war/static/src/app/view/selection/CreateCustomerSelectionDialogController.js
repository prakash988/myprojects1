/**
 * CreateCustomerSelectionDialogController
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.selection.CreateCustomerSelectionDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCreateCustomerSelectionDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	onDialogShow: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('dialogMode'),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;

		dlg.setTitle(PSAFS.i18n.text.customer.selection.dlg.title.SELECTION + ' - ' + modeLabel);
	},

	onSaveDialog: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			dlgMode = vm.get('dialogMode'),
			customerSelectionName = vm.get('customerSelectionName'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ? 'customer/createCustomerSelection.json' : 'customer/updateCustomerSelection.json',
			mandantContext = vm.get('mandantContext'),
			/**
			 * @type {PSAFS.customer.selection.CustomerSelectionDetailOTO} customerSelectionDetail
			 */
			customerSelectionDetail = vm.get('customerSelectionDetail'),
			params = {};

		if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
			params.customerSelectionId = vm.get('customerSelectionId');
			params.changeTimestamp = customerSelectionDetail.changeTimestamp;
		}

		params.customerSelectionName = customerSelectionName;
		params.mandantContext = mandantContext;

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					var data = result.data;

					if (result.success) {

						if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {
							vm.getParent().getView().getController().doOpenSelectionDetailTab(data.id, customerSelectionName);
						}
						else {
							vm.getParent().getView().getController().onRefresh();
							if (vm.getParent().getStore('gridStore')) {
								vm.getParent().getStore('gridStore').reload();
							}
						}
					}

					dlg.hide();
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCloseDialog: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView(),
			/**
			 * @type {PSAFS.customer.selection.CustomerSelectionDetailOTO} data
			 */
			customerSelectionDetail = vm.get('customerSelectionDetail');

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					if (Ext.isObject(customerSelectionDetail)) {
						vm.set('customerSelectionName', customerSelectionDetail.customerSelectionName);
					}

					dlg.hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	}
});