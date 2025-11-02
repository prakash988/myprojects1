/**
 * CompetitionSalesRatingOverviewWidgetViewModel
 *
 * @author Sreeraj Rajappan
 * @since 11-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSalesRatingOverviewWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscCompetitionSalesRatingOverviewWidgetViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel'
	],

	stores: {
		salesmanGroupStore: {
			type: 'bcStore',
			url: 'competition/readAvailableSalesmanGroupDefinitionList.json',
			proxy: {
				extraParams: {
					competitionId: '{competitionId}'
				}
			}
		},
		districtListStore: {
			type: 'bcStore',
			url: 'system/readAvailableDistrictList.json'
		},
		regionListStore: {
			type: 'bcStore',
			url: 'system/readAvailableRegionList.json'
		},
		overviewItemListStore: {
			type: 'bcStore',
			model: 'SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {

		isSalesmanComboHidden: {
			bind: '{salesRatingFilterTypeSelection}',
			get: function (selection) {
				var selectionId = Ext.isObject(selection) ? selection.getId() : null;

				return !selectionId || selectionId === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.SALESMAN.name
			}
		},
		isDistrictComboHidden: {
			bind: '{salesRatingFilterTypeSelection}',
			get: function (selection) {
				var selectionId = Ext.isObject(selection) ? selection.getId() : null;

				return !selectionId || selectionId === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.SALESMAN.name || selectionId === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.REGION.name
			}
		},
		isRegionComboHidden: {
			bind: '{salesRatingFilterTypeSelection}',
			get: function (selection) {
				var selectionId = Ext.isObject(selection) ? selection.getId() : null;

				return !selectionId || selectionId === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.SALESMAN.name || selectionId === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.DISTRICT.name
			}
		},
		isSalesRatingFiltersHidden: {
			bind: '{salesRatingOverviewData.viewSalesRatingFilterTypeFilterPermissionLevel}',
			get: function (permission) {
				return permission !== BC.utils.BehaviorUtils.behaviors.ENABLED.name;
			}
		},
		isFilterButtonDisabled: {
			bind: {
				salesRatingFilterTypeSelection: '{salesRatingFilterTypeSelection}',
				selectedSalesmanGroupDefinition: '{salesRatingOverviewData.selectedSalesmanGroupDefinition}',
				selectedDistrict: '{salesRatingOverviewData.selectedDistrict}',
				selectedRegion: '{salesRatingOverviewData.selectedRegion}'
			},
			get: function (data) {

				var salesRatingFilterTypeSelection = Ext.isObject(data.salesRatingFilterTypeSelection) ? data.salesRatingFilterTypeSelection.id : null;

				return Ext.isEmpty(data.salesRatingFilterTypeSelection) ? true :
					salesRatingFilterTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.SALESMAN.name ? false :
						Ext.isEmpty(data.selectedSalesmanGroupDefinition) ? true :
							salesRatingFilterTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.DISTRICT.name && Ext.isEmpty(data.selectedDistrict) ? true :
								!!(salesRatingFilterTypeSelection === SDSC.EnumMetadata.sales.SalesRatingFilterType.constants.REGION.name && Ext.isEmpty(data.selectedRegion))

			}
		},

		evaluationPeriod: {
			bind: '{salesRatingOverviewData}',
			get: function (salesRatingOverviewData) {
				return (salesRatingOverviewData)
					? [salesRatingOverviewData.comparedEvaluationPeriod, salesRatingOverviewData.currentEvaluationPeriod]
					: [];
			}
		},
	},

	data: {
		salesRatingOverviewData: null,
		salesRatingFilterTypeSelection: null,
		salesmanGroupDefinitionId: null,
		districtId: null,
		regionId: null,
		salesCompetitionTitle: null,
		salesCompetitionSubTitle: null,
		salesRatingType: null,
		salesRatingFilterType: null,
		salesRatingTypeDevelopment: true,
		saleRatingCarBrandFilterSelection: null,
		saleRatingCarBrandFilter: null
	}
});