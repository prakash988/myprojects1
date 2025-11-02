/**
 *
 * @author adam.dressler
 * @since 19.12.2018
 */
Ext.define('SDSC.community.widgets.competition.CompetitionRankingListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscCompetitionRankingListWidgetViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel',
		'SDSC.modelGen.competition.ranking.RankingListDataOTOModel',
		'SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel',
		'SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	formulas: {
		districtRankingComboBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDSC.modelGen.competition.ranking.RankingListDataOTOModel.metadata.viewRankingTypeFilterPermissionLevel.name
		),
		salesmanGroupComboBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDSC.modelGen.competition.ranking.RankingListDataOTOModel.metadata.viewSalesmanGroupDefinitionFilterPermissionLevel.name
		),

		requestConfig: {
			bind: {
				competitionId: '{competitionId}',
				salesmanGroupDefinitionId: '{salesmanGroupSelection}'
			},
			get: function (data) {
				return {
					competitionId: data.competitionId,
					salesmanGroupSelection: data.salesmanGroupSelection
				}
			}
		},

		rankingListFilterHidden: {
			bind: {
				districtRankingComboBehavior: '{districtRankingComboBehavior}',
				salesmanGroupComboBehavior: '{salesmanGroupComboBehavior}'
			},
			get: function (behavior) {
				return !behavior.districtRankingComboBehavior.visible && !behavior.salesmanGroupComboBehavior.visible
			}
		},

		salesmanGridConfig: {
			bind: '{rankingTypeSelection}',
			get: function (rankingTypeSelection) {
				return (rankingTypeSelection === SDSC.EnumMetadata.competition.ranking.RankingType.constants.SALESMAN.name)
					? 'DEFAULT'
					: 'later';
			}
		},

		districtGridConfig: {
			bind: '{rankingTypeSelection}',
			get: function (rankingTypeSelection) {
				return (rankingTypeSelection === SDSC.EnumMetadata.competition.ranking.RankingType.constants.DISTRICT.name)
					? 'DEFAULT'
					: 'later';
			}
		},

		regionGridConfig: {
			bind: '{rankingTypeSelection}',
			get: function (rankingTypeSelection) {
				return (rankingTypeSelection === SDSC.EnumMetadata.competition.ranking.RankingType.constants.REGION.name)
					? 'DEFAULT'
					: 'later';
			}
		},

		salesmanRankingListExportBehavior: {
			bind: {
				permissionLevel: '{salesmanRankingListExportPermissionLevel}',
				rankingTypeSelection: '{rankingTypeSelection}',
				salesmanGroupSelection: '{salesmanGroupSelection}'
			},
			get: function (data) {
				if (data.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					&& data.rankingTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.SALESMAN.name
					&& data.salesmanGroupSelection) {
					return BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}

				return BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
			}
		},

		districtRankingListExportBehavior: {
			bind: {
				permissionLevel: '{districtRankingListExportPermissionLevel}',
				rankingTypeSelection: '{rankingTypeSelection}',
				salesmanGroupSelection: '{salesmanGroupSelection}'
			},
			get: function (data) {
				if (data.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					&& data.rankingTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.DISTRICT.name
					&& data.salesmanGroupSelection) {
					return BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}

				return BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
			}
		},

		regionRankingListExportBehavior: {
			bind: {
				permissionLevel: '{regionRankingListExportPermissionLevel}',
				rankingTypeSelection: '{rankingTypeSelection}',
				salesmanGroupSelection: '{salesmanGroupSelection}'
			},
			get: function (data) {
				if (data.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					&& data.rankingTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.REGION.name
					&& data.salesmanGroupSelection) {
					return BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}

				return BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
			}
		}
	},

	stores: {
		salesmanRankingStore: {
			type: 'InfiniteStore',
			url: 'competition/readSalesmanRankingBrowseView.json',
			model: 'SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel',
			proxy: {
				extraParams: {
					competitionId: '{competitionId}',
					salesmanGroupDefinitionId: '{salesmanGroupSelection}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				beforeLoad: function (store, operation) {
					if (!store.proxy.extraParams.salesmanGroupDefinitionId && !(operation.config.params && operation.config.params.salesmanGroupDefinitionId)) {
						return false
					}

					return true
				},
				responsedata: 'onSalesmanRankingStoreResponseData'
			}
		},

		districtRankingStore: {
			type: 'InfiniteStore',
			url: 'competition/readDistrictRankingBrowseView.json',
			model: 'SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel',
			remoteSort: false,
			autoLoad: false,
			listeners: {
				beforeLoad: function (store, operation) {
					if (!store.proxy.extraParams.salesmanGroupDefinitionId && !(operation.config.params && operation.config.params.salesmanGroupDefinitionId)) {
						return false
					}
				},
				responsedata: 'onDistrictRankingData'
			},
			proxy: {
				extraParams: {
					competitionId: '{competitionId}',
					salesmanGroupDefinitionId: '{salesmanGroupSelection}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		regionRankingStore: {
			type: 'InfiniteStore',
			url: 'competition/readRegionRankingBrowseView.json',
			model: 'SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel',
			remoteSort: false,
			autoLoad: false,
			listeners: {
				beforeLoad: function (store, operation) {
					if (!store.proxy.extraParams.salesmanGroupDefinitionId && !(operation.config.params && operation.config.params.salesmanGroupDefinitionId)) {
						return false
					}
				},
				responsedata: 'onRegionRankingData'
			},
			proxy: {
				extraParams: {
					competitionId: '{competitionId}',
					salesmanGroupDefinitionId: '{salesmanGroupSelection}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		salesmanGroupStore: {
			type: 'bcKeyValueStore',
			url: 'competition/readAvailableSalesmanGroupDefinitionList.json',
			autoLoad: true,
			proxy: {
				extraParams: {
					competitionId: '{competitionId}'
				}
			}
		},
		rankingTypeStore: {
			type: 'bcKeyValueStore',
			primitiveDataTransformation: true
		}
	},

	data: {
		competitionId: null,
		salesmanGroupSelection: null,
		rankingTypeSelection: null,
		// districtGridConfig: 'later',
		salesmanSelection: null,
		salesmanRankingListExportPermissionLevel: null,
		districtRankingListExportPermissionLevel: null,
		regionRankingListExportPermissionLevel: null
	}
});