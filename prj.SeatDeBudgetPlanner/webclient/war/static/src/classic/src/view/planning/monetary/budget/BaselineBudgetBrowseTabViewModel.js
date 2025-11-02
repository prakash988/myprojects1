/**
 * BaselineBudgetBrowseViewModel
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpBaselineBudgetBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.budget.baseline.BaselineBudgetBrowseViewOTOModel',
		'SDBP.modelGen.budget.baseline.BaselineBudgetItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'budget/readBaselineBudgetBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.budget.baseline.BaselineBudgetItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		planningYearFilterStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableFilterPlanningYearList.json',
			addEmptyValue: true
		},
	},

	formulas: {
		createBaselineBudgetBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.budget.baseline.BaselineBudgetBrowseViewOTOModel.metadata.baselineBudgetCreationPermissionLevel.name
		),
	},

	data: {
		selectedRecord: null,
		gridConfigCode: SDBP.EnumMetadata.grid.BaselineBudgetGridViewType.constants.DEFAULT.name
	}
});