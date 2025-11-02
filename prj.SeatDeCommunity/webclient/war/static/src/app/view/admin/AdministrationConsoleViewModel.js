/**
 * Administration console view model
 *
 * @author simon.kohout
 * @since 23.05.2017
 */
Ext.define('SDSC.view.admin.AdministrationConsoleViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscAdministrationConsoleViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.admin.AdministrationConsoleOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	formulas: {
		administrationConsoleActionsPerformBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.admin.AdministrationConsoleOTOModel.metadata.administrationConsoleActionsPerformPermissionLevel.name, 'administrationConsoleRecord')
	},

	data: {
		administrationConsoleRecord: undefined
	}
})
;