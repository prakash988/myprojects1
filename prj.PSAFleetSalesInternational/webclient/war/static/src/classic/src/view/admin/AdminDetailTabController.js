/**
 * AdminDetailTabController
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.admin.AdminDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsAdminDetailTabController',

	requires: [
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readAdminDetail.json',
				params: {
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					const data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('adminDetailData', data);
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	}
});