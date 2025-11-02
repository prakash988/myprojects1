/**
 * correction PlanningParameter SubTab ViewModel
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCorrectionPlanningParameterSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'SDBP.EnumMetadata'
	],

	uses: [
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readCorrectionPlanningParameterBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.planning.CorrectionPlanningParameterItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
	},

	formulas: {},

	data: {
		selectedRecord: null,
		gridConfigCode: SDBP.EnumMetadata.grid.CorrectionPlanningParameterGridViewType.constants.DEFAULT.name
	}
});