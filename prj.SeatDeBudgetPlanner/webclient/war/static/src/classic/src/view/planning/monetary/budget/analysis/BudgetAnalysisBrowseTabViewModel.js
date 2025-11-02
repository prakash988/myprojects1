/**
 * Budget Analysis Browse Tab ViewModel
 *
 * @author Vivek.gn
 * @since 07-04-2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpBudgetAnalysisBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisItemOTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'budget/readBudgetAnalysisBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.budget.analysis.BudgetAnalysisItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
		},

		planningYearFilterStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailablePlanningYearList.json',
			addEmptyValue: true
		}
	},

	formulas: {
		behaviorBtnCopy: {
			bind: {
				selectedRecord: '{selectedRecord}',
				permissionLevel: '{budgetAnalysisCopyingPermissionLevel}'
			},
			get: function (data) {
				return (data.selectedRecord)
					? BC.utils.BehaviorUtils.behaviors[data.permissionLevel]
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
	},

	data: {
		selectedRecord: null,
		budgetAnalysisCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		budgetAnalysisCopyingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		gridConfigCode: SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.DEFAULT.name
	}
});