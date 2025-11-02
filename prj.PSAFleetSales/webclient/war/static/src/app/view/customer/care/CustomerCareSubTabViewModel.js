/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.CustomerCareSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerCareSubTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	data: {
		customerCareMode: BC.utils.BehaviorUtils.modes.view,
		customerCareData: null
	},

	formulas: {
		editBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareDataModificationPermissionLevel.name
		),

		modifyModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	}
});