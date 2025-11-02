/**
 * CustomerSalesTargetDetailDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerSalesTargetDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSalesTargetDetailDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel'
	],

	stores: {
		salesTargetGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		editBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.customerSalesTargetModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		previousYear: {
			bind: '{selectedYear}',
			get: function (selectedYear) {
				if (Ext.isNumber(selectedYear)) {
					return selectedYear - 1
				}
			}
		}
	},

	data: {
		dialogRecord: null,
		selectedYear: null,
		customerId: null,
		customerSalesTargetDialogMode: BC.utils.BehaviorUtils.modes.view
	}
});