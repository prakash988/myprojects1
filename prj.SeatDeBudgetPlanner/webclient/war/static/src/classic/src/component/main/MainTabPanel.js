/**
 * MainTab Panel
 *
 * @author vivek.gn
 * @since 7/26/2019
 */
Ext.define('SDBP.component.main.MainTabPanel', {
	extend: 'VWG.component.tab.TabPanel',
	alias: 'widget.sdbpMainTabPanel',

	requires: [
		'BC.plugin.RefreshManagerPlugin',
		'SDBP.view.car.CarDetailTab',
		'SDBP.view.carModel.detail.CarModelDetail',
		'SDBP.view.carModelSet.detail.CarModelSetDetail',
		'SDBP.view.dashboard.DashboardTab',

	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.car.CarFilterITOModel',
		'SDBP.view.car.CarBrowseTab',
		'SDBP.view.planning.monetary.PromoteActionBrowseTab',
		'SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab',
		'SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTab',
		'SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTab',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTab',
		'SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab',
		'SDBP.view.textBlock.detail.TextBlockDetailTab'
	],

	singleton: true,
	plugins: [{
		ptype: 'bcRefreshManagerPlugin',
		xtypeDependencyMap: {
			sdbpBaselineBudgetDetailTab: ['sdbpBaselineBudgetBrowseTab'],
			sdbpBudgetAnalysisDetailTab: ['sdbpBudgetAnalysisBrowseTab'],
			sdbpCarModelDetail: ['sdbpCarModelBrowseGrid'],
			sdbpCustomerCategoryStructureDetailTab: ['sdbpCustomerCategoryStructureBrowseTab'],
			sdbpPromoteActionDetailTab: ['sdbpPromoteActionBrowseTab', 'sdbpPromoteActionVersionBrowseTab'],
			sdbpTextBlockDetailTab: ['sdbpTextBlockBrowseTab']
		},
		eventDependencyMap: {
			datachanged: 'refresh'
		}
	}],
	flex: 1,

	tabBarHeaderPosition: 0, //undefined,   //seems to be working better than settings from BC.view.tab.TabPanel

	header: {
		height: 36,
		title: {
			hidden: true,
			flex: 0
		},
		cls: 'main-sub-menu-toolbar'
	},

	listeners: {
		render: function (tabPanel) {
			tabPanel.openTab({ xtype: 'sdbpDashboardTab' }, true);
		}
	},

	/**
	 * Opens BaselineBudget detail
	 * @param {String} baselineBudgetId
	 * @param {boolean} isCopy - is copied baseline budget (as opposed to creating a new version from a source)
	 * @param {boolean} tabMode - default is create)
	 */
	openBaselineBudgetDetail: function (baselineBudgetId, isCopy = undefined, tabMode = BC.utils.BehaviorUtils.modes.create) {
		this.openTab({
				xtype: 'sdbpBaselineBudgetDetailTab',
				viewModel: {
					data: {
						baselineBudgetId: baselineBudgetId,
						isCopy: isCopy,
						tabMode: tabMode
					}
				}
			}
		)
	},

	/**
	 * Opens BudgetAnalysis detail
	 * @param {String} budgetAnalysisId
	 * @param {string} mode - item of @link {BC.utils.BehaviorUtils.modes}
	 */
	openBudgetAnalysisDetail: function (budgetAnalysisId = null, mode = BC.utils.BehaviorUtils.modes.create) {
		this.openTab({
				xtype: 'sdbpBudgetAnalysisDetailTab',
				viewModel: {
					data: {
						budgetAnalysisId: budgetAnalysisId,
						tabMode: mode
					}
				}
			}
		)
	},

	/**
	 * Opens BudgetAnalysis detail for new
	 * @param {String} budgetAnalysisType
	 */
	openBudgetAnalysisDetailForNew: function (budgetAnalysisType) {
		this.openTab({
				xtype: 'sdbpBudgetAnalysisDetailTab',
				viewModel: {
					data: {
						budgetAnalysisType: budgetAnalysisType,
						tabMode: BC.utils.BehaviorUtils.modes.create
					}
				}
			}
		)
	},

	copyBudgetAnalysisDetail: function (sourceCopyBudgetAnalysisId) {
		this.openTab({
				xtype: 'sdbpBudgetAnalysisDetailTab',
				viewModel: {
					data: {
						sourceCopyBudgetAnalysisId: sourceCopyBudgetAnalysisId,
						tabMode: BC.utils.BehaviorUtils.modes.create
					}
				}
			}
		)
	},

	openVolumePlanDetail: function (potentialVolumePlanId) {
		this.openTab({
			xtype: 'sdbpPotentialVolumePlanDetailTab',
			viewModel: {
				data: {
					potentialVolumePlanId: potentialVolumePlanId
				}
			}
		})
	},

	/**
	 *
	 * @param {String|null} carFilterType
	 * @param {String|null} potentialVolumePlanId
	 * @param {String|Array|null} potentialVolumePlanningSectionIds
	 * @param {String|null}  carBrand
	 * @param {String|null} carModelId
	 * @param {String|null} planningParameterDefinitionType
	 * @param {String|null} planningParameterId
	 */
	openCarBrowseTab: function (carFilterType = null, potentialVolumePlanId = null, potentialVolumePlanningSectionIds = null, carBrand = null, carModelId = null, planningParameterDefinitionType = null, planningParameterId = null) {
		/** @type{SDBP.car.CarFilterITO | null} */
		let carFilter = null,
			lPlanningParameterDefinitionType,
			lPlanningParameterId;
		if (carFilterType) {
			let potentialVolumePlanningSectionIdList;
			if (!potentialVolumePlanningSectionIds || Array.isArray(potentialVolumePlanningSectionIds)) {
				potentialVolumePlanningSectionIdList = potentialVolumePlanningSectionIds;
			} else {
				potentialVolumePlanningSectionIdList = [potentialVolumePlanningSectionIds];
			}

			lPlanningParameterDefinitionType = null;
			lPlanningParameterId = null;

			carFilter = BC.utils.RecordUtils.createNullTOByMetadata(SDBP.modelGen.car.CarFilterITOModel.metadata);
			carFilter.potentialVolumePlanId = potentialVolumePlanId;
			carFilter.potentialVolumePlanningSectionIdList = potentialVolumePlanningSectionIdList;
			carFilter.carBrand = carBrand;
			carFilter.carModelId = carModelId;
			carFilter.filterType = carFilterType;
			carFilter.planningParameterDefinitionType = planningParameterDefinitionType;
			carFilter.planningParameterId = planningParameterId;
		} else {
			lPlanningParameterDefinitionType = planningParameterDefinitionType;
			lPlanningParameterId = planningParameterId;
		}

		this.openTab({
				xtype: 'sdbpCarBrowseTab',
				viewModel: {
					data: {
						carFilter: carFilter,
						planningParameterDefinitionType: lPlanningParameterDefinitionType,
						planningParameterId: lPlanningParameterId
					}
				}
			}
		)

	},

	/**
	 * Opens car detail
	 * @param {string} carId - detail car id
	 * @param {string} comNumber - comNumber (for tab title)
	 */
	openCarDetail: function (carId, comNumber) {
		this.openTab({
				xtype: 'sdbpCarDetailTab',
				viewModel: {
					data: {
						carId: carId,
						comNumber: comNumber
					}
				}
			}
		)
	},

	/**
	 * Opens Text Block detail
	 * @param {string} tocTextBlockId - detail id
	 * @param {modes} mode - mode
	 * @param {string} sourceTocTextBlockId - id for copy functionality
	 */
	openTextBlockDetail: function (tocTextBlockId, mode = BC.utils.BehaviorUtils.modes.view, sourceTocTextBlockId = null) {
		this.openTab({
				xtype: 'sdbpTextBlockDetailTab',
				viewModel: {
					data: {
						tocTextBlockId: tocTextBlockId,
						tabMode: mode,
						sourceTocTextBlockId: sourceTocTextBlockId
					}
				}
			}
		)
	},

	/**
	 * Opens a Promote Action BrowseTab
	 *
	 * @param {String} gridViewType an item of
	 * @link {SDBP.EnumMetadata.grid.PromoteActionGridViewType}
	 */
	openPromoteActionBrowseTab: function (gridViewType = SDBP.EnumMetadata.grid.PromoteActionGridViewType.constants.DEFAULT.name) {
		this.openTab({
				xtype: 'sdbpPromoteActionBrowseTab',
				viewModel: {
					data: {
						gridConfig: gridViewType
					}
				}
			}
		)
	},

	/**
	 * Opens a Promote Action Analysis BrowseTab
	 *
	 * @param {String} an item of
	 * @link {SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType}
	 */
	openPromoteActionAnalysisBrowseTab: function (promoteActionAnalysisType) {
		if (!promoteActionAnalysisType) {
			throw this.getClassName() + '.openPromoteActionAnalysisBrowseTab: The promoteActionAnalysisType param is mandatory!';
		}
		this.openTab({
				xtype: 'sdbpPromoteActionAnalysisBrowseTab',
				viewModel: {
					data: {
						promoteActionAnalysisType: promoteActionAnalysisType
					}
				}
			}
		)
	},

	/**
	 * Opens Car Model detail
	 * @param {String | null} carModelId - carModel id
	 * @param {String | null} [mode] - mode
	 * @param {String | null} [sourceCarModelId] - id for copy functionality
	 */
	openCarModelDetail: function (carModelId, mode = BC.utils.BehaviorUtils.modes.view, sourceCarModelId = null) {
		this.openTab({
				xtype: 'sdbpCarModelDetail',
				viewModel: {
					data: {
						carModelId: carModelId,
						tabMode: mode,
						sourceCarModelId: sourceCarModelId
					}
				}
			}
		)
	},

	/**
	 * Opens Customer Category Structure detail
	 * @param {String | null} customerCategoryStructureId - id
	 * @param {String | null} [mode] - mode
	 * @param {String | null} [sourceCustomerCategoryStructureId] - id for copy functionality
	 */
	openCustomerCategoryStructureDetail: function (customerCategoryStructureId, mode = BC.utils.BehaviorUtils.modes.view, sourceCustomerCategoryStructureId = null) {
		this.openTab({
				xtype: 'sdbpCustomerCategoryStructureDetailTab',
				viewModel: {
					data: {
						customerCategoryStructureId: customerCategoryStructureId,
						tabMode: mode,
						sourceCustomerCategoryStructureId: sourceCustomerCategoryStructureId
					}
				}
			}
		);
	},

	/**
	 * Opens Car Model Set detail
	 * @param {String | null} carModelSetId - carModelSet id
	 * @param {String | null} [mode] - mode
	 * @param {String | null} [sourceCarModelSetId] - id for copy functionality
	 */
	openCarModelSetDetail: function (carModelSetId, mode = BC.utils.BehaviorUtils.modes.view, sourceCarModelSetId = null) {
		this.openTab({
				xtype: 'sdbpCarModelSetDetail',
				viewModel: {
					data: {
						carModelSetId: carModelSetId,
						tabMode: mode,
						sourceCarModelSetId: sourceCarModelSetId
					}
				}
			}
		);
	},

}, function () {
	// Shortcut
	SDBP.MainTabPanel = this;
});