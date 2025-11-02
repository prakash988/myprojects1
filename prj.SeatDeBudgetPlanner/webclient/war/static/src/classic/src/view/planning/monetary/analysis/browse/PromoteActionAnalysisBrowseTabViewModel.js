/**
 * Promote Action Analysis BrowseTab ViewModel
 *
 * @author petr.darbujan
 * @since 28.03.2023
 * @
 */
Ext.define('SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionAnalysisBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisItemOTOModel'
	],

	uses: [
		'BC.utils.RecordUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'promoteActionAnalysis/readPromoteActionAnalysisBrowse.json',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData',
				beforeload: 'onGridStoreBeforeLoad'
			},
			model: 'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisItemOTOModel',
			proxy: {
				reader: {
					rootProperty: 'data.' + SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisDataOTOModel.metadata.itemList.name,
					summaryRootProperty: 'data.' + SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisDataOTOModel.metadata.totalItem.name
				},
				extraParams: {
					promoteActionAnalysisType: '{promoteActionAnalysisType}',
				}
			}
		},

		availableCarModelsStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteActionAnalysis/readAvailableCarModelList.json',
			proxy: {
				extraParams: {
					year: '{year}'
				}
			}
		},
		availableCustomerCategoriesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteActionAnalysis/readAvailableCustomerCategoryList.json',
			proxy: {
				extraParams: {
					year: '{year}'
				}
			}
		},
		availableDataSourceTypesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteActionAnalysis/readAvailableDataSourceTypeList.json'
		},
		availablePromoteActionTypeGroupsStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteActionAnalysis/readAvailablePromoteActionTypeGroupList.json'
		},
		availablePromoteActionsStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'promoteActionAnalysis/readAvailablePromoteActionList.json',
			proxy: {
				extraParams: {
					validSince: '{validSince}',
					validUntil: '{validUntil}',
					customerCategoryIdList: '{customerCategoryIdListFormula}'
				}
			}
		},

		availablePlanningSheetsAStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'promoteActionAnalysis/readAvailablePlanningSheetList.json',
			proxy: {
				extraParams: {
					year: '{year}'
				}
			},
			listeners: {
				beforeload: 'onAvailablePlanningSheetsAStoreBeforeLoad'
			},
		},
		availablePlanningSheetsBStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'promoteActionAnalysis/readAvailablePlanningSheetList.json',
			proxy: {
				extraParams: {
					year: '{year}'
				}
			},
			listeners: {
				beforeload: 'onAvailablePlanningSheetsBStoreBeforeLoad'
			},
		}
	},

	formulas: {
		tabTitle: function (get) {
			const paTypes = SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants;

			switch (get('promoteActionAnalysisType')) {
				case paTypes.PROMOTE_ACTION.name:
					return SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.title.PROMOTE_ACTION;
				case paTypes.CAR_MODEL.name:
					return SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.title.CAR_MODEL;
				case paTypes.OVERALL_OVERVIEW.name:
					return SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.title.OVERALL_OVERVIEW;

			}
			return 'Unknown PromoteActionAnalysisType';
		},

		year: function (get) {
			const validSince = (get('validSince')),
				validUntil = (get('validUntil'));
			if (validSince && validUntil && (validSince.getFullYear() === validUntil.getFullYear())) {
				return validSince.getFullYear();
			} else {
				const m = SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata;
				this.set(m.customerCategoryIdList.name, null);
				const availableCustomerCategoriesStore = this.get('availableCustomerCategoriesStore');
				if (availableCustomerCategoriesStore) {
					availableCustomerCategoriesStore.reset();
				}
				this.set(m.carModelIdList.name, null);
				const availableCarModelsStore = this.get('availableCarModelsStore');
				if (availableCarModelsStore) {
					availableCarModelsStore.reset();
				}
			}
		},
		customerCategoryIdListFormula: function (get) {
			return BC.utils.RecordUtils.idsOf(get('customerCategoryIdList'));
		},
		comboboxListContainerBehaviour: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name)
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN
		},
		carModelBehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.PROMOTE_ACTION.name)
				? (get('year'))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN
		},
		promoteActionBehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.CAR_MODEL.name)
				? (get('year'))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN
		},
		fieldWhereYearIsRequiredBehavior: function (get) {
			return (get('year'))
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},
		overallFieldWhereYearIsRequiredBehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name)
				? (get('year'))
					? (get('planningSheetA'))
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		planningSheetABehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name)
				? (get('year'))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		planningSheetBBehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name)
				? (get('year'))
					? (BC.utils.RecordUtils.idOf(get('planningSheetA')))
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		typeFieldsBehavior: function (get) {
			return (get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.PROMOTE_ACTION.name || get('promoteActionAnalysisType') === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name)
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN
		},
	},

	data: {
		/**
		 * @type {String} an item of
		 * @link {SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType}
		 */
		promoteActionAnalysisType: null,
		//---------------------------------------------------------------------------

		promoteActionAnalysisReportGenerationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		selectedRecord: null,
		year: null,

		// filter fields ---------------------------------
		planningSheetA: null,
		planningSheetB: null,
		baselineBudgetList: null,
		carModelIdList: null,
		customerCategoryIdList: null,
		dataSourceTypeList: null,
		promoteActionIdList: null,
		promoteActionTypeGroupIdList: null,
		selectedItemIdList: null,
		showOnlySelectedItems: false,
		validSince: null, //new Date(),
		validUntil: null,  //new Date()

		//private
		dataSourceTypes: null

	}
});