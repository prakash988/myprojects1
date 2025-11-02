/**
 * Scoring Kpi Browse Tab Model
 *
 * @author petr.dařbujan
 * @since 07.09.2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringKpiValueBrowseTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringKpiValueItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'scoringKpi/readScoringKpiValueBrowseView.json',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringKpiValueItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		}
	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.ScoringKpiValueGridViewType.constants.DEFAULT.name,
		kpiValueCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		selectedRecord: null
	}
});