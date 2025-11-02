/**
 * PromoteActionStatisticsDataSubTab
 *
 * @author priyanka.khatawate
 * @since 13-08-2019
 */
Ext.define('SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionStatisticsDataSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel'
	],

	stores: {
		treeStore: {
			type: 'tree',
			root: {
				expanded: true
			},
			proxy: {
				type: 'memory'
			},
			model: 'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel'
		}
	},

	formulas: {
		carBrandBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.promoteActionCarBrandFilterModificationPermissionLevel.name
		),
		promoteActionStatisticsGenerationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.promoteActionStatisticsGenerationPermissionLevel.name
		),
		externalDataUpdateBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.externalActionDataUpdatingPermissionLevel.name
		),
		forecastColumnText: function (get) {
			return this.resolveDataSourceDependentColumnText(SDBP.i18n.text.VORLAUF_NACH_AKTIONS_KENNZEICHEN_NADIN_, get('dataSourceType'));
		},
	},

	resolveDataSourceDependentColumnText: function (text, dataSourceType) {
		return Ext.String.format(text, dataSourceType);
	},

	data: {
		checkSecondaryGroupingType: null,
		currentRowBackground: null,
		promoteActionStatisticsGenerationPermissionLevel: null,
		externalActionDataUpdatingPermissionLevel: null,
		promoteActionCarBrand: null,
		forecastIncluded: false,
		includeForecastWithPrognosis: false,
		dataSourceType: null,
		promoteActionCarBrandFilterModificationPermissionLevel: null
	}
});