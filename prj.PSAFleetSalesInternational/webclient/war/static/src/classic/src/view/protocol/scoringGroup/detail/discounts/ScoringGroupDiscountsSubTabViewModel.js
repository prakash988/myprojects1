/**
 * Scoring Group Discounts SubTab ViewModel
 *
 * @author ilja.meleskevic
 * @since 17/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringGroupDiscountsSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'scoringGroup/readScoringGroupCarModelBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					scoringGroupId: '{scoringGroupId}',
					referenceDate: '{referenceDate}',
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
		}
	},

  data: {
	  gridConfig: PSAFS.EnumMetadata.grid.ScoringGroupCarModelGridViewType.constants.DEFAULT.name,
	  subTabMode: BC.utils.BehaviorUtils.modes.view,
	  referenceDate: null,
	  maximalReferenceDate: null,
	  minimalReferenceDate: null

  }
});