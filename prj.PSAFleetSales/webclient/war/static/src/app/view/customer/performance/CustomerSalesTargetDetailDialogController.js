/**
 * CustomerSalesTargetDetailDialogController
 *
 * @author Sreeraj Rajappan
 * @since 14-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerSalesTargetDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerSalesTargetDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel',
		'PSAFS.view.common.component.grid.GridUtils'
	],

	onLoadDialog: function (customerId, mode) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			url = 'customer/readCustomerSalesTargetDetail.json',
			params = {};

		dlg.setTitle(Ext.String.format(PSAFS.i18n.text.customer.performance.title.SALES_TARGET, vm.get('selectedYear')));
		dlg.show();
		dlg.setLoading(true);

		vm.set('customerSalesTargetDialogMode', mode);
		vm.set('customerId', customerId);

		params.customerId = customerId;
		params.selectedYear = vm.get('selectedYear');
		params['mandantContext'] = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.customer.performance.CustomerSalesTargetDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					vm.set('dialogRecord', data);
					data.salesTargetList.splice(-1);
					vm.getStore('salesTargetGridStore').loadRawData(data.salesTargetList);
					vm.set(PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.customerSalesTargetModificationPermissionLevel.name, data.customerSalesTargetModificationPermissionLevel);
				}
				vm.notify();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onBeforeCellEdit: function () {
		if (this.getViewModel().get('customerSalesTargetDialogMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
	},

	onSaveDialog: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			url = 'customer/updateCustomerSalesTarget.json';

		dlg.setLoading();

		var params = me.createCustomerSalesTargetRequestParams();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.onLoadDialog(vm.get('customerId'), BC.utils.BehaviorUtils.modes.view);
					if (dlg.hasListener('dataChanged')) {
						dlg.fireEvent('dataChanged');
					}
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createCustomerSalesTargetRequestParams: function () {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('salesTargetGridStore'),
			records = store.data.items,
			salesTargetList = [],
			/**
			 * @type {PSAFS.customer.performance.CustomerSalesTargetITO} params
			 */
			params = {};

		for (var i = 0; i < records.length; i++) {
			/**
			 * @type {PSAFS.customer.performance.CustomerSalesTargetItemITO} item
			 */
			var rItem = records[i].getData(),
				/**
				 * @type {PSAFS.customer.performance.CustomerSalesTargetItemITO} dItem
				 */
				dItem = {};

			dItem.changeTimestamp = rItem.changeTimestamp;
			dItem.customerSalesTargetId = rItem.customerSalesTargetId;
			dItem.month = rItem.month;
			dItem.selectedYearTarget = Ext.isEmpty(rItem.selectedYearTarget) ? 0 : rItem.selectedYearTarget;

			salesTargetList.push(dItem);
		}

		params.customerId = vm.get('customerId');
		params.salesTargetList = salesTargetList;
		params.selectedYear = vm.get('selectedYear');

		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onEditDialog: function () {
		var vm = this.getViewModel();

		vm.set('customerSalesTargetDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancelDialog: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.performance.CustomerSalesTargetDetailOTO} data
			 */
			data = vm.get('dialogRecord');

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.onLoadDialog(data.customerId, BC.utils.BehaviorUtils.modes.view);
				}
			}, {
				mandantContext: vm.get('mandantContext')
			}
		);
	},

	onCloseDialog: function () {
		var dlg = this.getView();

		dlg.hide();
	},

	onCopyTarget: function () {
		var fCustomerSalesTargetItemOTO = PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel.metadata;

		this.copyTargets(fCustomerSalesTargetItemOTO.previousYearTarget.name);
	},

	onCopyActual: function () {
		var me = this,
			fCustomerSalesTargetItemOTO = PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel.metadata;

		me.copyTargets(fCustomerSalesTargetItemOTO.previousYearActual.name);
	},

	copyTargets: function (aSourceFieldName) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			fCustomerSalesTargetItemOTO = PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel.metadata,
			grid = dlg.lookupReference('salesTargetGrid'),
			store = vm.getStore('salesTargetGridStore');

		dlg.setLoading();
		store.each(function (record) {
			if (record.get(fCustomerSalesTargetItemOTO.isTotal.name) === false) {
				record.set(fCustomerSalesTargetItemOTO.selectedYearTarget.name, record.get(aSourceFieldName));
			}
			PSAFS.view.common.component.grid.GridUtils.updateSummaryRow(grid, fCustomerSalesTargetItemOTO.selectedYearTarget.name, fCustomerSalesTargetItemOTO.isTotal.name);
		});
		dlg.setLoading(false);
	}
});