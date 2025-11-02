/**
 * BudgetAnalysis Detail Tab ViewModel
 *
 * @author rulda
 * @since 9/4/2021
 */

Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpBudgetAnalysisDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel',
		'SDBP.view.planning.monetary.budget.analysis.detail.checkParamsKeyValueStore'
	],

	uses: [
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisGroupingTypeOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel',
		'SDBP.modelGen.car.CarModelSelectableTreeItemOTOModel'
	],

	stores: {
		chartStore: {
			type: 'bcStore',
			proxy: 'memory',
			data: [],
		},
		chartStore2: {
			type: 'bcStore',
			proxy: 'memory',
			data: []
		},

		carModelStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},


		sourceDataSourceTypeStore: {
			type: 'checkParamsKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableDataSourceTypeList.json',
			proxy: { extraParams: { volumeBasisVersionId: '{detailData.sourceVolumeBasisVersion.id}' } }
		},

		targetDataSourceTypeStore: {
			type: 'checkParamsKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableDataSourceTypeList.json',
			proxy: { extraParams: { volumeBasisVersionId: '{detailData.targetVolumeBasisVersion.id}' } }
		},

		carModelSearchStore: {
			type: 'tree',
			proxy: {
				type: 'memory',
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.car.CarModelSelectableTreeItemOTOModel.metadata.carModelId.name
				},
				{ name: 'checked', defaultValue: false }]

		},

		customerCategorySearchStore: {
			type: 'tree',
			proxy: {
				type: 'memory',
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryId.name
				},
				{ name: 'checked', defaultValue: false }]

		},

		customerCategoryStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' }
		},

		volumeBasisVersionStore: {
			type: 'checkParamsKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableVolumeBasisVersionList.json',
			proxy: { extraParams: { planningYearId: '{detailData.planningYear.id}' } }
		},

		baselineBudgetStore: {
			type: 'checkParamsKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableBaselineBudgetList.json',
			proxy: {
				extraParams: {
					planningYearId: '{detailData.planningYear.id}',
					carBrand: '{detailData.carBrand.id}'
				}
			}
		},

		monetaryBasisTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailableBudgetAnalysisMonetaryBasisTypeList.json',
			proxy: {
				extraParams: {
					budgetAnalysisType: '{detailData.budgetAnalysisType.id}',
					promoteActionTypeBudgetGroupIdList: '{promoteActionTypeBudgetGroupIdList}'
				}
			}
		},

		promoteActionDialogGridStore: {
			type: 'bcGridStore',
			url: 'budget/readBudgetAnalysisAvailablePromoteActionBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel',
			proxy: {
				extraParams: {
					budgetAnalysisId: '{detailData.budgetAnalysisId}',
					budgetAnalysisTransactionId: '{budgetAnalysisTransactionId}',
					transactionId: '{budgetAnalysisDialogTransactionId}',
					carBrand: '{detailData.carBrand.id}',
					validSince: '{detailData.validSince}',
					validUntil: '{detailData.validUntil}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		dialogPlanningYearListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPlanningYearList.json'
		},

		dialogPromoteActionTypeGroupNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeGroupNameList.json'
		},

		dialogPromoteActionTypeNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeNameList.json'
		}
	},

	/** @return {Behavior} */
	createMissingDataBehaviorFormula: function (data) {
		if (data == null) {
			return BC.utils.BehaviorUtils.behaviors.HIDDEN;
		}

		const permissionLevel = BC.utils.BehaviorUtils.behaviors[data.permissionLevel] || BC.utils.BehaviorUtils.behaviors.ENABLED;
		if (permissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED) {
			return permissionLevel;
		}

		if (data.canEditFilters === false) {
			return BC.utils.BehaviorUtils.behaviors.DISABLED;
		}

		for (const dataKey in data) {
			for (let key in data) {
				if (key !== 'permissionLevel' && data.hasOwnProperty(key)) {
					if (data[key] == null) {
						return BC.utils.BehaviorUtils.behaviors.DISABLED;
					}
				}
			}
		}

		return BC.utils.BehaviorUtils.behaviors.ENABLED;
	},

	createEmptyBoxTextFormula: function (monetaryBasisType) {
		const constants = SDBP.EnumMetadata.budget.BudgetAnalysisMonetaryBasisType.constants,
			basisType = monetaryBasisType ? monetaryBasisType.id : monetaryBasisType;

		if (!monetaryBasisType) {
			return '';
		}

		if (basisType === constants.PROMOTE_ACTION_PLAN.name) {
			return SDBP.i18n.text.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabViewModel.PROTOMOTEACTIONPLANTEXT;
		} else if (basisType === constants.PROMOTE_ACTION_ACTUAL.name) {
			return SDBP.i18n.text.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabViewModel.PROTOMOTEACTIONACTUALTEXT;
		} else if (basisType === constants.PROMOTE_ACTION_ACTUAL_AND_FORECAST.name) {
			return SDBP.i18n.text.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabViewModel.PROTOMOTEACTIONACTUALFORECASTTEXT;
		}
		return '';
	},

	formulas: {
		tabTitle: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisName.name + '}',
			get: function (val) {
				return val ? val : SDBP.i18n.text.BUDGETANALYSISDETAILTAB_EMPTY_TABNAME_NEUE_BUDGET_ANALYSIS;
			}
		},

		sourceMonetaryBasisTypeLabel: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisType.name + '}',
			get: function (val) {
				if (Ext.isEmpty(val) || !val.hasOwnProperty('id')) {
					return "";
				}
				if (val.id === SDBP.EnumMetadata.budget.BudgetAnalysisType.constants.PENETRATION.name) {
					return SDBP.i18n.text.planning.monetary.budget.analysis.dialog.label.sourceMonetaryBasisTypeLabel.PENETRATION;
				} else if (val.id === SDBP.EnumMetadata.budget.BudgetAnalysisType.constants.UPE.name) {
					return SDBP.i18n.text.planning.monetary.budget.analysis.dialog.label.sourceMonetaryBasisTypeLabel.UPE;
				} else {
					return SDBP.i18n.text.MONETARE_BASIS_EURO_;
				}
			}
		},
		targetMonetaryBasisTypeLabel: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisType.name + '}',
			get: function (val) {
				if (Ext.isEmpty(val) || !val.hasOwnProperty('id')) {
					return "";
				}
				if (val.id === SDBP.EnumMetadata.budget.BudgetAnalysisType.constants.UPE.name) {
					return SDBP.i18n.text.planning.monetary.budget.analysis.dialog.label.targetMonetaryBasisTypeLabel.UPE;
				} else {
					return SDBP.i18n.text.VOLUMENBASIS_BR__STUCK_EINHEITEN_;
				}
			}
		},
		chartHeight: {
			bind: '{chartData}',
			get: function (chartData) {
				if (Array.isArray(chartData)) {
					const axeHeight = 95,  //23 + 20
						itemHeight = 26,
						chartLength = chartData.length;

					return Math.max(axeHeight, chartLength * itemHeight + axeHeight);
				}
			}
		},

		dateRange: {
			bind: {
				validSince: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.validSince.name + '}',
				validUntil: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.validUntil.name + '}',
			},
			get: function (dates) {
				const validSince = BC.utils.DateUtils.formatDate(dates.validSince, BC.utils.DateUtils.formats.MONTH_AND_YEAR),
					validUntil = BC.utils.DateUtils.formatDate(dates.validUntil, BC.utils.DateUtils.formats.MONTH_AND_YEAR);

				return validSince + ' - ' + validUntil;
			}
		},

		carModelStoreExtraParams: {
			bind: {
				budgetAnalysisId: '{budgetAnalysisId}',
				transactionId: '{budgetAnalysisTransactionId}',
				selectionType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionVersionSelectionType.name + '}',
				sourceVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceVolumeBasisVersion.name + '}',
				sourceDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceDataSourceType.name + '}',
				targetVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetVolumeBasisVersion.name + '}',
				targetDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetDataSourceType.name + '}',
				planningYearId: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.planningYear.name + '}',
				carBrand: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.carBrand.name + '}',
			},
			get: function (data) {
				return data == null ? null : {
					budgetAnalysisId: data.budgetAnalysisId,
					transactionId: data.transactionId,
					selectionType: BC.utils.RecordUtils.idOf(data.selectionType),
					sourceVolumeBasisVersionId: BC.utils.RecordUtils.idOf(data.sourceVolumeBasisVersion),
					sourceDataSourceType: BC.utils.RecordUtils.idOf(data.sourceDataSourceType),
					targetVolumeBasisVersionId: BC.utils.RecordUtils.idOf(data.targetVolumeBasisVersion),
					targetDataSourceType: BC.utils.RecordUtils.idOf(data.targetDataSourceType),
					planningYearId: BC.utils.RecordUtils.idOf(data.planningYearId),
					carBrand: BC.utils.RecordUtils.idOf(data.carBrand)
				}
			}
		},

		customerCategoryStoreExtraParams: {
			bind: {
				budgetAnalysisId: '{budgetAnalysisId}',
				transactionId: '{budgetAnalysisTransactionId}',
				selectionType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionVersionSelectionType.name + '}',
				sourceVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceVolumeBasisVersion.name + '}',
				sourceDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceDataSourceType.name + '}',
				targetVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetVolumeBasisVersion.name + '}',
				targetDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetDataSourceType.name + '}'
			},
			get: function (data) {
				return data == null ? null : {
					budgetAnalysisId: data.budgetAnalysisId,
					transactionId: data.transactionId,
					selectionType: BC.utils.RecordUtils.idOf(data.selectionType),
					sourceVolumeBasisVersionId: BC.utils.RecordUtils.idOf(data.sourceVolumeBasisVersion),
					sourceDataSourceType: BC.utils.RecordUtils.idOf(data.sourceDataSourceType),
					targetVolumeBasisVersionId: BC.utils.RecordUtils.idOf(data.targetVolumeBasisVersion),
					targetDataSourceType: BC.utils.RecordUtils.idOf(data.targetDataSourceType),
				}
			}
		},

		mbBtnEdit: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		behaviorBtnCopy: {
			bind: {
				tabMode: '{tabMode}',
				permissionLevel: '{detailData.budgetAnalysisCopyingPermissionLevel}'
			},
			get: function (data) {
				return (data.tabMode === BC.utils.BehaviorUtils.modes.view && data.permissionLevel)
					? BC.utils.BehaviorUtils.behaviors[data.permissionLevel]
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisDeletionPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		calculationBehavior: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisCalculationPermissionLevel.name + '}',
			get: function (permissionLevel) {
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		mbFieldsView: {
			bind: '{tabMode}',
			get: function () {
				return BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly;
			}
		},

		mbFieldsEdit: {
			bind: '{tabMode}',
			get: function () {
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
			}
		},

		canEditFilters: {
			bind: {
				tabMode: '{tabMode}',
				calculationPermission: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisCalculationPermissionLevel.name + '}',
				modificationPermission: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return data.tabMode === BC.utils.BehaviorUtils.modes.view
					? data.calculationPermission === BC.utils.BehaviorUtils.behaviors.ENABLED.name
					: true;
			}
		},

		generalFilterBehavior: {
			bind: '{canEditFilters}',
			get: function (canEditFilters) {
				return canEditFilters
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		sourceBaselineBudgetBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.baselineBudgetFieldPermissionLevel.name + '}',
				planningYearId: '{detailData.planningYear.id}',
				carBrand: '{detailData.carBrand.id}'
			},
			get: function (data) {
				if (!data.permissionLevel) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		sourcePenetrationPercentageFieldBehaviour: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.penetrationPercentageFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		sourceBaselineBudgetTextHidden: {
			bind: {
				baselineBudgetBehavior: '{sourceBaselineBudgetBehavior}',
				penetrationPercentageFieldBehaviour: '{sourcePenetrationPercentageFieldBehaviour}'
			},
			get: function (data) {
				return !(data.baselineBudgetBehavior === BC.utils.BehaviorUtils.behaviors.HIDDEN && data.penetrationPercentageFieldBehaviour === BC.utils.BehaviorUtils.behaviors.HIDDEN);
			}
		},

		targetBaselineBudgetBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.baselineBudgetFieldPermissionLevel.name + '}',
				planningYearId: '{detailData.planningYear.id}',
				carBrand: '{detailData.carBrand.id}'
			},
			get: function (data) {
				if (!data.permissionLevel) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		promoteActionTypeBudgetGroupListModeBehaviour: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionTypeBudgetGroupFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		),

		promoteActionTypeBudgetCheckboxDisabled: {
			bind: {
				detailData: '{detailData}',
				tabMode: '{tabMode}'
			},
			get: function (data) {
				if (!Ext.isEmpty(data.tabMode) && data.tabMode !== BC.utils.BehaviorUtils.modes.view && !Ext.isEmpty(data.detailData) && data.detailData.hasOwnProperty(SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionTypeBudgetGroupFieldPermissionLevel.name)) {
					if (data.detailData[SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionTypeBudgetGroupFieldPermissionLevel.name] === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
						return false;
					}
				}
				return true;
			}
		},

		targetPenetrationPercentageFieldBehaviour: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.penetrationPercentageFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		targetBaselineBudgetTextHidden: {
			bind: {
				baselineBudgetBehavior: '{targetBaselineBudgetBehavior}',
				penetrationPercentageFieldBehaviour: '{targetPenetrationPercentageFieldBehaviour}'
			},
			get: function (data) {
				return !(data.baselineBudgetBehavior === BC.utils.BehaviorUtils.behaviors.HIDDEN && data.penetrationPercentageFieldBehaviour === BC.utils.BehaviorUtils.behaviors.HIDDEN);
			}
		},

		volumenBasisSourceRequiredBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				planningYearId: '{detailData.planningYear.id}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel || data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					this.set('sourceColumnEmptyBoxHidden', false);
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				this.set('sourceColumnEmptyBoxHidden', true);
				if (data.permissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		volumenBasisTargetRequiredBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				planningYearId: '{detailData.planningYear.id}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel || data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					this.set('targetColumnEmptyBoxHidden', false);
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				this.set('targetColumnEmptyBoxHidden', true);
				if (data.permissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		sourceDataSourceBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				sourceVolumeBasisVersion: '{detailData.sourceVolumeBasisVersion}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel || data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (data.permissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		targetDataSourceBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				targetVolumeBasisVersion: '{detailData.targetVolumeBasisVersion}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name + '}',
			},
			get: function (data) {
				if (!data.permissionLevel || data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (data.permissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		sourceColumnEmptyBoxHtml: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '}',
			get: function (sourceMonetaryBasisType) {
				return this.createEmptyBoxTextFormula(sourceMonetaryBasisType);
			}
		},

		targetColumnEmptyBoxHtml: {
			bind: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '}',
			get: function (targetMonetaryBasisType) {
				return this.createEmptyBoxTextFormula(targetMonetaryBasisType);
			}
		},

		carModelBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.groupingType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisGroupingTypeOTOModel.metadata.carModelFieldPermissionLevel.name + '}',
				selectionType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionVersionSelectionType.name + '}',
				sourceVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceVolumeBasisVersion.name + '}',
				sourceDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceDataSourceType.name + '}',
				targetVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetVolumeBasisVersion.name + '}',
				targetDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetDataSourceType.name + '}',
				planningYearId: '{detailData.planningYear.id}',
				carBrand: '{detailData.carBrand.id}',
				sourceMonetaryBasisType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '}',
				targetMonetaryBasisType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '}'
			},
			get: function (data) {

				if (data.targetMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (data.targetMonetaryBasisType.isModel)
						? data.targetMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: data.targetMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						delete data.targetDataSourceType;
						delete data.targetVolumeBasisVersion;
					}
				}
				if (data.sourceMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (data.sourceMonetaryBasisType.isModel)
						? data.sourceMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: data.sourceMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						delete data.sourceDataSourceType;
						delete data.sourceVolumeBasisVersion;
					}
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},
		customerCategoryBehavior: {
			bind: {
				canEditFilters: '{canEditFilters}',
				permissionLevel: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.groupingType.name + '.' + SDBP.modelGen.budget.analysis.BudgetAnalysisGroupingTypeOTOModel.metadata.customerCategoryPermissionLevel.name + '}',
				selectionType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionVersionSelectionType.name + '}',
				sourceVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceVolumeBasisVersion.name + '}',
				sourceDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceDataSourceType.name + '}',
				targetVolumeBasisVersion: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetVolumeBasisVersion.name + '}',
				targetDataSourceType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetDataSourceType.name + '}',
				sourceMonetaryBasisType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType.name + '}',
				targetMonetaryBasisType: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType.name + '}'
			},

			get: function (data) {
				if (data.permissionLevel == null) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.targetMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (data.targetMonetaryBasisType.isModel)
						? data.targetMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: data.targetMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						delete data.targetDataSourceType;
						delete data.targetVolumeBasisVersion;
					}
				}
				if (data.sourceMonetaryBasisType) {
					const volumeBasisVersionFieldPermissionLevel = (data.sourceMonetaryBasisType.isModel)
						? data.sourceMonetaryBasisType.get(SDBP.modelGen.budget.analysis.BudgetAnalysisMonetaryBasisTypeOTOModel.metadata.volumeBasisVersionFieldPermissionLevel.name)
						: data.sourceMonetaryBasisType.volumeBasisVersionFieldPermissionLevel;
					if (volumeBasisVersionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
						delete data.sourceDataSourceType;
						delete data.sourceVolumeBasisVersion;
					}
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},
		browseGridDialogBehavior: {
			bind: {
				tabMode: '{tabMode}',
				budgetAnalysisTransactionId: '{budgetAnalysisTransactionId}',
				carBrand: '{detailData.carBrand.id}',
				validSince: '{detailData.validSince}',
				validUntil: '{detailData.validUntil}'
			},
			get: function (data) {
				if (data.tabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}

				return this.createMissingDataBehaviorFormula(data);
			}
		},

		validSinceMinDate: {
			bind: '{detailData.planningYear.text}',
			get: function (planningYear) {
				if (!planningYear) {
					return null;
				}

				return new Date(planningYear, 0);
			}
		},

		validSinceMaxDate: {
			bind: {
				planningYear: '{detailData.planningYear.text}',
				validUntil: '{detailData.validUntil}',

			},
			get: function (data) {
				const validUntilDate = typeof data.validUntil === 'string'
					? Ext.Date.parse(data.validUntil, 'd.m.Y H:i:s', true)
					: null,
					planningYearDate = data.planningYear
						? new Date(data.planningYear, 11, 31, 23, 59, 59)
						: null;

				return (validUntilDate && planningYearDate)
					? validUntilDate.valueOf() < planningYearDate.valueOf()
						? validUntilDate
						: planningYearDate
					: validUntilDate || planningYearDate;
			}
		},

		validUntilMinDate: {
			bind: {
				planningYear: '{detailData.planningYear.text}',
				validSince: '{detailData.validSince}',

			},
			get: function (data) {
				const validSinceDate = typeof data.validSince === 'string'
					? Ext.Date.parse(data.validSince, 'd.m.Y H:i:s', true)
					: null,
					planningYearDate = data.planningYear
						? new Date(data.planningYear, 0)
						: null;

				return (validSinceDate && planningYearDate)
					? validSinceDate.valueOf() < planningYearDate.valueOf()
						? validSinceDate
						: planningYearDate
					: validSinceDate || planningYearDate;
			}
		},

		validUntilMaxDate: {
			bind: '{detailData.planningYear.text}',
			get: function (planningYear) {
				if (planningYear) {
					return new Date(planningYear, 11, 31);
				}

				return null;
			}
		},

		promoteActionVersionSelectionTypeHidden: {
			bind: '{detailData.promoteActionVersionSelectionType.id}',
			get: function (data) {
				return data === SDBP.EnumMetadata.budget.BudgetAnalysisPromoteActionVersionSelectionType.constants.MANUAL.name
			}
		},

		promoteActionVersionSelectionTypeDisabled: {
			bind: '{tabMode}',
			get: function (val) {
				if (val === BC.utils.BehaviorUtils.modes.view) {
					return true;
				} else {
					return false;
				}
			}
		},
		createdText: {
			bind: {
				createdAt: '{detailData.createdAt}',
				createdByUserName: '{detailData.createdByUserName}',

			},
			get: function (data) {
				if (data.createdAt != null && data.createdByUserName != null) {
					return data.createdByUserName + ' am: ' + BC.utils.DateUtils.formatDate(data.createdAt);
				}
				return '';
			}
		},

		changeText: {
			bind: {
				changedAt: '{detailData.changedAt}',
				changedByUserName: '{detailData.changedByUserName}',
			},
			get: function (data) {
				if (data.changedAt != null && data.changedByUserName != null) {
					return data.changedByUserName + ' am: ' + BC.utils.DateUtils.formatDate(data.changedAt);
				}
				return '';
			}
		}
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('tabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @returns {boolean}
	 */
	isCopy: function () {
		return (this.get('sourceCopyBudgetAnalysisId') != null);
	},

	data: {
		/** @type {BCcDataId} */
		budgetAnalysisId: undefined,
		budgetAnalysisType: null,
		sourceCopyBudgetAnalysisId: undefined,

		/** @type {SDBP.budget.analysis.BudgetAnalysisDetailOTO} */
		detailData: {
			planningYear: { id: null },
			carBrand: { id: null },
			validSince: null,
			validUntil: null,
			sourceMonetaryBasisType: null,
		},

		/** @type { SDBP.budget.analysis.BudgetAnalysisDataOTO} */
		computedData: undefined,
		chartData: null,
		tabMode: undefined,
		budgetAnalysisTransactionId: null,
		budgetAnalysisDialogTransactionId: null,
		gridConfigCode: null,
		canEditFilters: false,

		sourceBaselineBudgetBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
		targetBaselineBudgetBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
		sourceBaselineBudgetTextHidden: true,
		targetBaselineBudgetTextHidden: true,

		carModelBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		customerCategoryBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,

		sourceDataSourceBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
		targetDataSourceBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
		promoteActionTypeBudgetGroupIdList: [],
		sourcePenetrationPercentageFieldBehaviour: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		targetPenetrationPercentageFieldBehaviour: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		sourceColumnEmptyBoxHidden: true,
		targetColumnEmptyBoxHidden: true
	}
});
