/**
 * Market System Configuration Detail - Controller
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsMarketSystemConfigurationDetailTabController',

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = me.getViewModel(),
			url = 'systemConfiguration/getMarketSystemConfigurationDetail.json',
			params = {
				marketId: vm.get('marketId')
			};

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.system.MarketMandantSystemConfigurationDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					Ext.suspendLayouts();
					vm.set('marketDetail', data);
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSlaveTabDataChanged: function () {
		this.onRefresh();
	},


});