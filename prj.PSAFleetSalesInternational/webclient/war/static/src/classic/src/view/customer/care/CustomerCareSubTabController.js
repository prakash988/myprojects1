/**
 * Customer Care - SubTab Controller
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
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.TaskUtils',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel',
		'PSAFS.utils.SkippableMessageListUtils'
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

						vm.set('customerCareData', data);
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},
	//refactored
	onSave: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = view.down('psafsCustomerCareForm').getCustomerCareITO();

		if (!params) {
			return;
		}

		/**
		 *
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		const saveFn = function(confirmedMessageCodeList = null) {
			params['confirmedMessageCodeList'] = confirmedMessageCodeList;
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

						/** @type {PSAFS.common.ProcessAwareModificationResultOTO} */
						const data = result.data;

						if (!data.success) {
							if (Ext.isEmpty(data.skippableMessageList) || !Ext.isEmpty(data.message)) {
								BC.utils.MessageUtils.showMsgBox({
									msg: data.message.text,
									type: data.message.messageType
								});
							}
							PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), saveFn);
						} else {
							const refreshCallback = () => {
								me.onRefresh();
								view.fireEvent('dataChanged');
								vm.set('customerCareMode', BC.utils.BehaviorUtils.modes.view);
							};

							if (data.processId) {
								PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), refreshCallback);
							} else {
								refreshCallback();
							}
						}
					}
				})
				.always(view.setLoading.bind(view, false))
				.done();
		};

		saveFn();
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