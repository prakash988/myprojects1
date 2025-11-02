/**
 * CustomerUserDataSubTabController
 *
 * @author petr.darbujan
 * @since 18.10.2018
 */
Ext.define('PSAFS.view.customer.user.CustomerUserDataSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsCustomerUserDataSubTabController',

	uses: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.ChangedCustomerUserDataITOModel'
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
				url: 'customer/readCustomerUserData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerUserDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						vm.set('customerUserData', data);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		var me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params;

		v.setLoading();

		params = this.createChangedCustomerUserDataITO();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerUserData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @return {PSAFS.customer.ChangedCustomerUserDataITO}
	 */
	createChangedCustomerUserDataITO: function () {
		var vm = this.getViewModel(),
			customerUserData = vm.get('customerUserData'),
			/** @type {PSAFS.customer.ChangedCustomerUserDataITO} */
			r = BC.utils.RecordUtils.getByTOMetadata(customerUserData, PSAFS.modelGen.customer.ChangedCustomerUserDataITOModel.metadata, true);

		r['mandantContext'] = vm.get('mandantContext');

		return r;
	}
});