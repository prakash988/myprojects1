/**
 * PromoteAction BaseData SubTab ViewModel
 *
 * @author vivek.gn
 * @since 8/2/2019
 */
Ext.define('SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionBaseDataSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel'
	],


	uses: ['BC.store.KeyValueStore'],

	stores: {
		planningYearStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailablePlanningYearList.json'
		},
		volumeBasisVersionStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableVolumeBasisVersionList.json',
			proxy: {
				extraParams: {
					planningYearId: '{promoteActionBaseDataRecord.planningYear.' + 'id' + '}',
					dataSourceType: '{promoteActionBaseDataRecord.dataSourceType.' + 'id' + '}'
				}
			}
		},
		promoteActionCarBrandStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailablePromoteActionCarBrandList.json',
			proxy: {
				extraParams: {
					planningYearId: '{promoteActionBaseDataRecord.planningYear.' + 'id' + '}',
				}
			}
		},

		baselineBudgetStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableBaselineBudgetList.json',
			proxy: {
				extraParams: {
					planningYearId: '{promoteActionBaseDataRecord.planningYear.' + 'id' + '}',
					carBrand: '{promoteActionBaseDataRecord.promoteActionCarBrand}'
				}
			}
		}
	},

	formulas: {
		/*modificationBehaviour: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.promoteActionModificationPermissionLevel.name,
			'promoteActionBaseDataRecord'
		),*/

		fromMinDate: {
			bind: {
				year: '{promoteActionBaseDataRecord.planningYear.text}',
				validSince: '{promoteActionVersionBaseDataRecord.validSince}'
			},
			get: function (val) {
				return new Date(val.year, 0, 1);
			}
		},

		fromMaxDate: {
			bind: {
				year: '{promoteActionBaseDataRecord.planningYear.text}',
				validUntil: '{promoteActionVersionBaseDataRecord.validUntil}'
			},
			get: function (val) {
				if (val.validUntil) {
					return val.validUntil
				} else {
					return new Date(val.year, 11, 31);
				}
			}
		},

		toMinDate: {
			bind: {
				year: '{promoteActionBaseDataRecord.planningYear.text}',
				validSince: '{promoteActionVersionBaseDataRecord.validSince}'
			},
			get: function (val) {
				if (val.validSince) {
					return val.validSince
				} else {
					return new Date(val.year, 0, 1)
				}
			}
		},

		toMaxDate: {
			bind: {
				year: '{promoteActionBaseDataRecord.planningYear.text}',
				validUntil: '{promoteActionVersionBaseDataRecord.validUntil}'
			},
			get: function (val) {
				return new Date(val.year, 11, 31);
			}
		},

		promoteActionCopyPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionDataOTOModel.metadata.promoteActionCopyingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		promoteActionVersionCreationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionDataOTOModel.metadata.promoteActionVersionCreationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		promoteActionVersionModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionDataOTOModel.metadata.promoteActionVersionModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		promoteActionVersionCopyingPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionDataOTOModel.metadata.promoteActionVersionCopyingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		planningYearModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.planningYearModificationPermissionLevel.name
		),

		promoteActionCarBrandModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.promoteActionCarBrandModificationPermissionLevel.name
		),

		baselineBudgetModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.baselineBudgetModificationPermissionLevel.name
		),

		dataSourceTypeModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.dataSourceTypeModificationPermissionLevel.name
		),

		saleTypeModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.saleTypeModificationPermissionLevel.name
		),

		promoteActionTypeModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.promoteActionTypeModificationPermissionLevel.name
		),

		volumeBasisVersionModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel.metadata.volumeBasisVersionModificationPermissionLevel.name
		),

		validTimePeriodModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel.metadata.validTimePeriodModificationPermissionLevel.name
		),

		salesTypeModeBehavior: {
			bind: {
				saleTypeModificationPermission: '{saleTypeModificationPermission}'
			},
			get: function (val) {
				var permission = val.saleTypeModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		dataSourceTypeModeBehavior: {
			bind: {
				dataSourceTypeModificationPermission: '{dataSourceTypeModificationPermission}'
			},
			get: function (val) {
				var permission = val.dataSourceTypeModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		promoteActionTypeModeBehavior: {
			bind: {
				promoteActionTypeModificationPermission: '{promoteActionTypeModificationPermission}'
			},
			get: function (val) {
				var permission = val.promoteActionTypeModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);

			}
		},

		planningYearModeBehavior: {
			bind: {
				planningYearModificationPermission: '{planningYearModificationPermission}'
			},
			get: function (val) {
				var permission = val.planningYearModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		carBrandModeBehavior: {
			bind: {
				promoteActionCarBrandModificationPermission: '{promoteActionCarBrandModificationPermission}'
			},
			get: function (val) {
				var permission = val.promoteActionCarBrandModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		baselineBudgetModeBehavior: {
			bind: {
				baselineBudgetModificationPermission: '{baselineBudgetModificationPermission}'
			},
			get: function (val) {
				var permission = val.baselineBudgetModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},


		baselineBudgetBehavior: function (get) {
			const planningYear = get('promoteActionBaseDataRecord.planningYear'),
				promoteActionCarBrand = get('promoteActionBaseDataRecord.promoteActionCarBrand'),
				baselineBudgetModificationPermissionLevel = get('promoteActionBaseDataRecord.baselineBudgetModificationPermissionLevel'),
				slaveTabMode = get('slaveTabMode');

			return (BC.utils.BehaviorUtils.isEnabled(baselineBudgetModificationPermissionLevel))
				? (slaveTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(planningYear) || Ext.isEmpty(promoteActionCarBrand))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[baselineBudgetModificationPermissionLevel];
		},

		volumeBasisVersionModeBehavior: {
			bind: {
				volumeBasisVersionModificationPermission: '{volumeBasisVersionModificationPermission}'
			},
			get: function (val) {
				var permission = val.volumeBasisVersionModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		validTimePeriodModeBehavior: {
			bind: {
				validTimePeriodModificationPermission: '{validTimePeriodModificationPermission}'
			},
			get: function (val) {
				var permission = val.validTimePeriodModificationPermission;

				return this.getView().lookupController().behaviorPermissionFormulae(permission);
			}
		},

		carModelConditionComponentBehaviors: {
			bind: {
				planningYear: '{promoteActionBaseDataRecord.planningYear}',
				dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
				volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}',
				conditionMode: '{slaveTabMode}',
				carModelCondition: '{promoteActionVersionBaseDataRecord.carModelCondition}'
			},
			get: function (val) {
				return this.getView().lookupController().calculateConditionComponentsBehavior(val);
			}
		},

		customerCategoryConditionComponentBehaviors: {
			bind: {
				planningYear: '{promoteActionBaseDataRecord.planningYear}',
				dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
				volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}',
				conditionMode: '{slaveTabMode}',
				carModelCondition: '{promoteActionVersionBaseDataRecord.customerCategoryCondition}'
			},
			get: function (val) {
				return this.getView().lookupController().calculateConditionComponentsBehavior(val);
			}
		},

		externalActionConditionComponentBehaviors: {
			bind: {
				planningYear: '{promoteActionBaseDataRecord.planningYear}',
				dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
				volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}',
				conditionMode: '{slaveTabMode}',
				carModelCondition: '{promoteActionVersionBaseDataRecord.externalActionCondition}'
			},
			get: function (val) {
				return this.getView().lookupController().calculateConditionComponentsBehavior(val);
			}
		}
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('slaveTabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		selectedYear: null,
		slaveTabMode: BC.utils.BehaviorUtils.modes.view,
		promoteActionBaseDataRecord: null,
		promoteActionVersionBaseDataRecord: null,
		promoteActionVersionCopyingPermissionLevel: null,
		promoteActionVersionCreationPermissionLevel: null,
		promoteActionVersionModificationPermissionLevel: null,
		promoteActionCopyingPermissionLevel: null,
		planningYearModificationPermissionLevel: null,
		promoteActionCarBrandModificationPermissionLevel: null,
		baselineBudgetModificationPermissionLevel: null,
		saleTypeModificationPermissionLevel: null,
		dataSourceTypeModificationPermissionLevel: null,
		promoteActionTypeModificationPermissionLevel: null,
		volumeBasisVersionModificationPermissionLevel: null,
		validTimePeriodModificationPermissionLevel: null,
		promoteActionFieldDescriptorList: null
	}

});

