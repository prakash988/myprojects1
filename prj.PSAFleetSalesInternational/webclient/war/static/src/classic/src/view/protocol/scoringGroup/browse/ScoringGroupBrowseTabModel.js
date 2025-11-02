/**
 * Scoring Group Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 03.08.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringGroupBrowseTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'scoringGroup/readScoringGroupBrowseView.json',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringGroupItemOTOModel',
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
		gridConfig: PSAFS.EnumMetadata.grid.ScoringGroupGridViewType.constants.DEFAULT.name,
		selectedRecord: null
	}
});