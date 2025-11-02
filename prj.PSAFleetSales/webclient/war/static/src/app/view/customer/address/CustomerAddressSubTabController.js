/**
 * Customer AddressSubTab Controller
 *
 * @author Sreeraj Rajappan
 * @since 04-10-2017
 */
Ext.define('PSAFS.view.customer.address.CustomerAddressSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerAddressSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerAddressData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerAddressDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							var customerTypeStore = v.down('psafsCustomerAddressBody').lookupViewModel().getStore('customerTypeStore'),
								emailSupportTypeStore = v.down('psafsCustomerAddressBody').lookupViewModel().getStore('emailSupportTypeStore');

							customerTypeStore.loadRawData(data.availableCustomerTypes, false);
							emailSupportTypeStore.loadRawData(data.availableEmailSupportTypeList, false);

							vm.set('customerAddressData', data);
							v.down('psafsCustomerAddressBody').lookupViewModel().notify();
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params;

		params = v.down('psafsCustomerAddressBody').getAddressDataITO();

		if(params){
			v.setLoading();
			BC.utils.RequestUtils
				.ajax({
					url: 'customer/updateCustomerAddressData.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {

					if (result.success) {
						vm.set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
						v.fireEvent('dataChanged');
						me.onRefresh();
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onEdit: function () {
		this.getViewModel().set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			}, {
			mandantContext: me.getViewModel().get('mandantContext')
		});
	},

	doEditCancel: function () {
		var vm = this.getViewModel();

		vm.set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	}
});