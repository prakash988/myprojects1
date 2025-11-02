/**
 * CustomerProfile SubTabController
 *
 * @author Sreeraj Rajappan
 * @since 07-11-2017
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerProfileSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'PSAFS.modelGen.customer.CustomerProfileDataOTOModel'
	],

	uses: [
		'BC.utils.MessageUtils'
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
				url: 'customer/readCustomerProfileData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerProfileDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set(PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileDataModificationPermissionLevel.name, data.customerProfileDataModificationPermissionLevel);
							v.down('psafsCustomerProfileBody').lookupController().setCustomerProfileData(data);
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('profileSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params;

		if (!v.down('psafsCustomerProfileBody').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: vm.get('mandantContext') });
			return;
		}

		params = me.createChangedCustomerProfileDataITO();


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerProfileData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
					v.fireEvent('dataChanged');
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

		vm.set('profileSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerProfileDataITO}
	 */
	createChangedCustomerProfileDataITO: function () {
		return this.getView().down('psafsCustomerProfileBody').lookupController().createChangedCustomerProfileDataITO();
	},

	onEditCancel: function () {
		var me = this,
			vm = this.getViewModel();

		BC.MessageBox.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('profileSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			});
	}
});