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
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.TaskUtils',
		'PSAFS.i18n',
		'PSAFS.utils.SkippableMessageListUtils'
	],

	onRefresh: function () {
		const me = this,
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
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerAddressDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							var bodyVm = v.down('psafsCustomerAddressBody').lookupViewModel();

							vm.set('customerAddressData', data);
							vm.set('customerAddressFieldDescriptorList', data.fieldDescriptorList);
							var customerTypeStore = bodyVm.getStore('customerTypeStore'),
								customerCareTypeStore = bodyVm.getStore('customerCareTypeStore'),
								customerDvlaStore = bodyVm.getStore('customerDvlaStore');

							customerTypeStore.loadRawData(data.availableCustomerTypes, false);
							customerCareTypeStore.loadRawData(data.availableCustomerCareTypeList, false);
							customerDvlaStore.loadRawData(data.customerDvlaList, false);
							bodyVm.notify();
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = v.down('psafsCustomerAddressBody').getAddressDataITO();

		if (!params) {
			return;
		}

		/**
		 *
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		const saveFn = function (confirmedMessageCodeList = null) {
			params.confirmedMessageCodeList = confirmedMessageCodeList;
			v.setLoading();
			BC.utils.RequestUtils
				.ajax({
					url: 'customer/updateCustomerAddressData.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						/** @type {PSAFS.common.ProcessAwareModificationResultOTO} */
						const data = result.data;

						if (!data.success) {
							if (Ext.isEmpty(data.skippableMessageList) && !Ext.isEmpty(data.message)) {
								BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, result.data.message.text,
									function (choice) {
										if (choice === 'yes') {
											saveFn();
										}
									});
							}
							PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), saveFn);
						} else {
							const refreshCallback = () => {
								vm.set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
								v.fireEvent('dataChanged');
								me.onRefresh();
							};

							if (data.processId) {
								PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), refreshCallback);
							} else {
								refreshCallback();
							}
						}
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		};
		saveFn();
	},

	onDataChanged: function () {
		if (this.getViewModel().get('addressSlaveTabMode') === BC.utils.BehaviorUtils.modes.view) {
			this.getView().fireEvent('dataChanged');
		}
	},

	onEdit: function () {
		this.getViewModel().set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this;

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
		this.getViewModel().set('addressSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	}


});