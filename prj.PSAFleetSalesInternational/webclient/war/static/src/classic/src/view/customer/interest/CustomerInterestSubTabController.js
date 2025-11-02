/**
 * CustomerInterest SubTabController
 *
 * @author Sreeraj Rajappan
 * @since 17-11-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerInterestSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils',
		'PSAFS.modelGen.customer.CustomerInterestDataOTOModel',
		'PSAFS.modelGen.customer.CustomerInterestOTOModel'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext')
			},
			interestGroupHolder = this.getView().down('bcFormPanel');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerInterestData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerInterestDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							vm.set('customerInterestData', data);
							vm.set(PSAFS.modelGen.customer.CustomerInterestDataOTOModel.metadata.customerInterestDataModificationPermissionLevel.name, data.customerInterestDataModificationPermissionLevel);

							if (interestGroupHolder.items.length === 0) {

								for (var index = 0; index < data.customerInterestGroupList.length; index++) {

									interestGroupHolder.add({
										fieldLabel: data.customerInterestGroupList[index].groupName,
										defaults: {
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
										},
										items: (function () {
											var items = [],
												customerInterestList = data.customerInterestGroupList[index].customerInterestList;

											for (var i = 0; i < customerInterestList.length; i++) {
												var isChecked = customerInterestList[i].selected;
												items.push(Ext.apply(
													{
														xtype: v.getInterestCheckBox().xtype,
														checked: isChecked,
														disabled: true,
														name: data.customerInterestGroupList[index].groupName,
														boxLabel: customerInterestList[i].interestName,
														bind: {
															value: '{customerInterestGroupList.' + index + '.customerInterestList.' + i + '.' + PSAFS.modelGen.customer.CustomerInterestOTOModel.metadata.selected.name + '}'
														}
													}
												))
											}
											return items;
										})()
									});
								}
							}

							vm.set('customerInterestGroupList', data.customerInterestGroupList);
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('interestSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params;

		v.setLoading();

		params = me.createChangedCustomerInterestDataITO();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerInterestData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('interestSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	createChangedCustomerInterestDataITO: function () {
		var vm = this.getViewModel(),
			customerInterestData = vm.get('customerInterestData'),
			customerInterestGroupList = customerInterestData.customerInterestGroupList,
			updatedInterestGroupList = this.getViewModel().get('customerInterestGroupList'),
			rCustomerInterestList = [],
			/**
			 *
			 * @type {PSAFS.customer.ChangedCustomerInterestDataITO}
			 */
			r = {};

		for (var i = 0; i < customerInterestGroupList.length; i++) {

			var customerInterestList = customerInterestGroupList[i].customerInterestList;

			for (var j = 0; j < customerInterestList.length; j++) {

				if (Ext.isObject(updatedInterestGroupList[i].customerInterestList[j])) {

					if (updatedInterestGroupList[i].customerInterestList[j].selected) {

						rCustomerInterestList.push(customerInterestGroupList[i].customerInterestList[j].customerInterestId);

					} else {
						customerInterestGroupList[i].customerInterestList[j].selected = false;
					}
				}

				if (customerInterestGroupList[i].customerInterestList[j].selected) {

					rCustomerInterestList.push(customerInterestGroupList[i].customerInterestList[j].customerInterestId);
				}
			}
		}

		r.customerInterestList = rCustomerInterestList;
		r.changeTimestamp = customerInterestData.changeTimestamp;
		r.customerId = vm.get('customerId');

		r['mandantContext'] = vm.get('mandantContext');

		return r;
	},

	onEditCancel: function () {
		var me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('interestSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	}
});
