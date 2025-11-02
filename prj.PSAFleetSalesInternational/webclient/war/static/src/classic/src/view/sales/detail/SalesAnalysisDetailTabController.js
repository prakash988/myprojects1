/**
 * Sales Analysis Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 09.05.2022
 */
Ext.define('PSAFS.view.sales.detail.SalesAnalysisDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsSalesAnalysisDetailTabController',

	requires: [
		'BC.utils.CommonUtils',
	],

	uses: [
		'BC.utils.NumberUtils',
		'Ext.util.Format'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params = { saleId: vm.get('saleId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'sales/readSalesDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.sales.SalesDetailOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('currencySymbol', data.currencySymbol);
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.getStore('gridStore').loadRawData(data.salesCarModelOptionList);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClose: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	priceRenderer: function (value) {
		if (!Ext.isEmpty(value)) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + this.getViewModel().get('currencySymbol'));
		}
		return '';
	},
});