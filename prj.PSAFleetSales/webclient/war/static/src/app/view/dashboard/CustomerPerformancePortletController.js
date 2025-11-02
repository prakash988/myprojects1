/**
 * CustomerPerformancePortletController
 *
 * @author Sreeraj Rajappan
 * @since 22-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerPerformancePortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerPerformancePortletController',

	requires: [
		'BC.utils.LinkUtils'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type {PSAFS.customer.performance.CustomerPerformanceOverviewOTO} customerPerformanceOverviewData */
			customerPerformanceOverviewData = vm.get('customerPerformanceOverviewData'),
			params;

		if (Ext.isObject(customerPerformanceOverviewData)) {

			if (!vm.get('usersOverviewComboHidden') && Ext.isEmpty(vm.get('customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser')) ||
				!vm.get('customersOverviewComboHidden') && Ext.isEmpty(vm.get('customerPerformanceOverviewData.selectedCustomer')) ||
				!vm.get('customerContractComboHidden') && Ext.isEmpty(vm.get('customerPerformanceOverviewData.selectedCustomerContractType'))) {
				return;
			}
		}

		v.setLoading(true);

		params = me.createParams();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerPerformanceOverview.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type {PSAFS.customer.performance.CustomerPerformanceOverviewOTO} data */
					var data = result.data;
					if (result.success && data) {

						vm.set('customerPerformanceOverviewData', data);
						vm.getStore('chartValueStore').loadRawData(data.chartValueList);
						vm.getStore('quarterChartValueStore').loadRawData(data.quarterChartValueList);
						vm.getStore('yearChartValueStore').loadRawData(data.yearChartValueList);
					}
					vm.notify();
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	createParams: function () {
		var vm = this.getViewModel(),
			/** @type {PSAFS.customer.performance.CustomerPerformanceOverviewOTO} customerPerformanceOverviewData */
			customerPerformanceOverviewData = vm.get('customerPerformanceOverviewData'),
			relevantDataType, overviewType, customerId, userId, customerContractTypeId, customerType, params;

		if (Ext.isObject(customerPerformanceOverviewData)) {
			relevantDataType = Ext.isObject(customerPerformanceOverviewData.customerPerformanceRelevantDataType) ? customerPerformanceOverviewData.customerPerformanceRelevantDataType.id : null;
			overviewType = Ext.isObject(customerPerformanceOverviewData.customerPerformanceOverviewType) ? customerPerformanceOverviewData.customerPerformanceOverviewType.id : null;
			customerId = Ext.isObject(customerPerformanceOverviewData.selectedCustomer) ? customerPerformanceOverviewData.selectedCustomer.id : null;
			userId = Ext.isObject(customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser) ? customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser.id : null;
			customerContractTypeId = Ext.isObject(customerPerformanceOverviewData.selectedCustomerContractType) ? customerPerformanceOverviewData.selectedCustomerContractType.id : null;
			customerType = Ext.isObject(customerPerformanceOverviewData.customerPerformanceCustomerType) ? customerPerformanceOverviewData.customerPerformanceCustomerType.id : null;
		}

		params = {
			relevantDataType: relevantDataType,
			customerType: customerType,
			overviewType: overviewType,
			userId: userId,
			customerId: customerId,
			customerContractTypeId: customerContractTypeId,
			mandantContext: vm.get('mandantContext')
		};

		return params;
	},

	/**
	 "item" : A data object with values relating to the currently targeted chart sprite
	 - category : The type of sprite passed to the renderer function (will be "items", "markers", or "labels" depending on the target sprite of the tooltip)
	 - field :  The yField for the series
	 - index :  The target sprite's index within the series' items
	 - record :  The record instance for the chart item (sprite) currently targeted by the tooltip.
	 - series :  The series instance containing the tooltip's target sprite
	 - sprite :  The sprite (item) target of the tooltip
	 */
	onBarTipRender: function (tooltip, record, item) {
		var fieldIndex = Ext.Array.indexOf(item.series.getYField(), item.field),
			title = item.series.getTitle()[fieldIndex];

		tooltip.setHtml(title + ': ' + record.get(item.field));
	},

	onOverviewTypeChange: function (c, newVal, oldVal) {
		var me = this,
			vm = me.getViewModel(),
			customerPerformanceOverviewType = PSAFS.EnumMetadata.customer.performance.CustomerPerformanceOverviewType.constants;

		if (newVal !== oldVal) {
			switch (newVal) {
				case customerPerformanceOverviewType.MANDANT.name :
					vm.set('customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser', null);
					vm.set('customerPerformanceOverviewData.selectedCustomer', null);
					vm.set('customerPerformanceOverviewData.selectedCustomerContractType', null);
					vm.set('usersOverviewComboHidden', true);
					vm.set('customersOverviewComboHidden', true);
					vm.set('customerContractComboHidden', true);
					if (c.hasFocus) {
						me.onRefresh();
					}
					break;

				case customerPerformanceOverviewType.KAM.name :
					vm.set('customerPerformanceOverviewData.selectedCustomer', null);
					vm.set('customerPerformanceOverviewData.selectedCustomerContractType', null);
					break;

				case customerPerformanceOverviewType.CUSTOMER.name :
					vm.set('customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser', null);
					vm.set('customerPerformanceOverviewData.selectedCustomerContractType', null);
					break;

				case customerPerformanceOverviewType.CUSTOMER_CONTRACT_TYPE.name :
					vm.set('customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser', null);
					vm.set('customerPerformanceOverviewData.selectedCustomer', null);
					break;

				default :
					break;
			}
		}

	},

	onComboSelect: function (c, rec) {
		this.onComboChange(c, rec ? rec.getId() : null);
	},


	onComboChange: function (c, val) {
		var vm = this.getViewModel();
		var selectedComboId = vm.get('selectedComboId');

		if (selectedComboId !== val) {
			vm.set('selectedComboId', val);
			if (c.hasFocus) {
				this.onRefresh();
			}
		}
	},

	linkRenderer: function (value) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		return BC.utils.LinkUtils.generateLink(value, function () {

			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							params: me.createParams(),
							gridConfig: PSAFS.EnumMetadata.grid.CustomerPerformanceGridViewType.constants.OVERVIEW.name,
							mandantContext: vm.get('mandantContext')
						}
					}
				},
				v.getCustomerPerformanceTabConfig()
				)
			)
		});
	}
});