/**
 *
 * @author adam.dressler
 * @since 14.01.2019
 */
Ext.define('SDSC.community.widgets.system.SalesmanContextSelectionController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSalesmanContextSelectionController',

	requires: [
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.RequestUtils'
	],

	resetSalesman: function () {
		this.changeEmulatedSalesmanContext(null)
	},

	changeEmulatedSalesmanContext: function (salesmanId) {
		var me = this,
			vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'system/changeEmulatedSalesmanContext.json',
				tContext: vm.get('tContext'),
				params: { salesmanId: salesmanId }
			})
			.then(function (result) {
				if (result.success) {
					me.getView().viewRefreshFn()
				}
			})
			.done();
	},

	onRefresh: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			competitionId = this.getView().getWidgetContextData().competitionId,
			salesmanCombo = view.down('bcKeyValueCombo'),
			tooltip = salesmanCombo.getTooltip();

		if (tooltip || tooltip && tooltip.html) {
			salesmanCombo.setTooltip(' ');
		}

		if (this.getView().up('sdscHomeView')) {
			vm.set('widgetLayout', 'vbox');
		} else {
			vm.set('widgetLayout', 'hbox');
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'system/readSalesmanContextSelectionData.json',
				tContext: vm.get('tContext'),
				params: {
					competitionId: competitionId
				}
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {
					if (data.salesmanGroupDefinitionName) {
						vm.set('salesmanGroupDefinitionName', data.salesmanGroupDefinitionName);
					} else {
						vm.set('salesmanGroupDefinitionName', null);
					}

					if (data.salesman) {
						vm.set('salesmanSelection', Ext.create(BC.modelGen.KeyValueOTOModel, data.salesman));
					} else {
						vm.set('salesmanSelection', null);
					}
				}
			})
			.done();
	},

	onSalesmanSelection: function (combo, selection) {
		if (combo.hasFocus) {
			combo.setTooltip(combo.getSelection() && combo.getSelection().get('text'));
			this.changeEmulatedSalesmanContext(selection)
		} else {
			var tooltip = combo.lookupViewModel().get('salesmanGroupDefinitionName');
			tooltip = tooltip ? ' - ' + tooltip : '';
			if (combo.getSelection()) {
				combo.setTooltip(combo.getSelection().get('text') + tooltip)
			}
		}
	}
});