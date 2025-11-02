/**
 * Planning Parameter TabViewModel
 *
 * @author petr.darbujan
 * @since 17.05.2021
 */
Ext.define('SDBP.view.admin.parameter.PlanningParameterTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPlanningParameterTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.LinkUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel'
	],

	stores: {},


	formulas: {
		transportPlanningParameterStatisticsText: {
			bind: {
				transportPlanningParameterId: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultTransportPlanningParameterId.name + '}',
				transportPlanningParameterCode: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultTransportPlanningParameterCode.name + '}',
				transportPlanningParameterCarCount: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultTransportPlanningParameterCarCount.name + '}',

			},
			get: function (data) {
				return this.resolveStatisticsText(SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT.name, data.transportPlanningParameterId, data.transportPlanningParameterCode, data.transportPlanningParameterCarCount);
			}
		},
		stockPlanningParameterStatisticsText: {
			bind: {
				stockPlanningParameterId: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultStockPlanningParameterId.name + '}',
				stockPlanningParameterCode: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultStockPlanningParameterCode.name + '}',
				stockPlanningParameterCarCount: '{statisticsData.' + SDBP.modelGen.admin.planning.PlanningParametersStatisticsOTOModel.metadata.defaultStockPlanningParameterCarCount.name + '}',

			},
			get: function (data) {
				return this.resolveStatisticsText(SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK.name, data.stockPlanningParameterId, data.stockPlanningParameterCode, data.stockPlanningParameterCarCount);
			}
		}

	},

	resolveStatisticsText: function (planningParameterDefinitionType, planningParameterId, planningParameterCode, planningParameterCarCount) {
		const url = BC.utils.LinkUtils.generateLink(planningParameterCarCount, function () {
			SDBP.MainTabPanel.openCarBrowseTab(SDBP.EnumMetadata.car.CarFilterType.constants.PLANNING_PARAMETER_AFFECTED_CARS.name, null, null, null, null, planningParameterDefinitionType, planningParameterId);
		});

		return Ext.String.format(SDBP.i18n.text.view.admin.parameter.PlanningParameterTabViewModel.PLANNINGPARAMETERSTATISTICTEXT, planningParameterCode, url)
	},

	data: {
		tabData: null,
		/** @type {SDBP.admin.planning.PlanningParametersStatisticsOTO | null} data */
		statisticsData: null,
		viewPlanningParametersStatistics: null

	}
});
