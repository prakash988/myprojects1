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
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils'
	],

	uses: [
		'BC.utils.MessageUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				year: vm.get('year')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerProfileData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerProfileDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('customerProfileData', data);
							if (data.customerProfileDataModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name || data.customerCarPoolProfile.customerCarPoolProfileDataModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
								vm.set("modificationPermissionLevel", BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
							} else {
								vm.set("modificationPermissionLevel", data.customerProfileDataModificationPermissionLevel);
							}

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
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		params = me.createChangedCustomerProfileDataITO();


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerProfileData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('profileSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
					v.fireEvent('dataChanged');
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();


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
	},

	onYearChanged: function (year) {
		this.getViewModel().set('year', year);
		this.onRefresh();
	}
});