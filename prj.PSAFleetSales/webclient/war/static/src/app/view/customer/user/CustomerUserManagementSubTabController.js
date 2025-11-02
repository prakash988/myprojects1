/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 18.10.2018
 */
Ext.define('PSAFS.view.customer.user.CustomerUserManagementSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsCustomerUserManagementSubTabController',

    onRefresh: function(){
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
				url: 'customer/readCustomerUserManagementData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerUserManagementDataOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						vm.set('customerUserManagementData', data);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
    }
});