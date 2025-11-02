/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.CustomerCareSubTabController', {
	extend: 'BC.view.panel.TabController',

	alias: 'controller.psafsCustomerCareSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	onRefresh: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerCareData.json',
				params: {
					customerId: vm.get('customerId'),
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type{PSAFS.customer.CustomerCareDataOTO} data */
					var data = result.data;

					if (result.success && data) {

						vm.set(
							PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareDataModificationPermissionLevel.name,
							data.customerCareDataModificationPermissionLevel
						);
						vm.set(
							PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.viewUsedCarDealerTypeNamePermissionLevel.name,
							data.viewUsedCarDealerTypeNamePermissionLevel
						);

						vm.set('customerCareData', data);
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	onSave: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = view.down('psafsCustomerCareForm').getCustomerCareITO();

		if (!params) {
			return
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerCareData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
					view.fireEvent('dataChanged');
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();

		vm.set('customerCareMode', BC.utils.BehaviorUtils.modes.view);
	},

	onEditCancel: function () {
		var me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('customerCareMode', BC.utils.BehaviorUtils.modes.view);
					vm.notify();
					me.onRefresh();
				}
			}, {
				mandantContext: vm.get('mandantContext')
			});
	},

	onEdit: function () {
		this.getViewModel().set('customerCareMode', BC.utils.BehaviorUtils.modes.edit)
	}
});