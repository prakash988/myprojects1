/**
 * Haendler detail tab controller
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.haendler.detail.HaendlerDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmHaendlerDetailTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		const params = {};

		params.idHaendler = vm.get('idHaendler');

		vm.set('tabPermissions', {
			basisdaten: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
			emailBenachrichtigung: BC.EnumMetadata.permissionLevel.constants.ENABLED.name
		});

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `haendler/readHaendlerDetailHeader.json`,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;
				if (result.success && data) {
					vm.set('headerDetailData', data);
				}
				view.setLoading(false);
			})
			.done();
	}
});
