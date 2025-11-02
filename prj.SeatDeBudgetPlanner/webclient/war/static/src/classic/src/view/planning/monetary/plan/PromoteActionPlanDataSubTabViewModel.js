/**
 * promote action plan data sub tab viewmodel
 *
 * @author priyanka.khatawate
 * @since 30-03-2020
 */
Ext.define('SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionPlanDataSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel'
	],

	stores: {
		promoteActionVersionStateStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailablePromoteActionVersionStateList.json',
			proxy: {
				extraParams: {
					promoteActionVersionId: '{promoteActionVersionId}',
					budgetSectionState: '{promoteActionPlanDataRecord.budgetSectionState}',
					tocSectionState: '{promoteActionPlanDataRecord.tocSectionState}'
				}
			}
		},

		budgetSectionStateComboStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' },
			tContext: '{tContext}'
		},

		tocSectionStateComboStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' },
			tContext: '{tContext}'
		}
	},

	formulas: {
		modificationModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'promoteActionPlanDataRecord.' + SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.promoteActionPlanDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		versionStateFieldLabel: {
			bind: '{promoteActionPlanDataRecord.versionNumber}',
			get: function (versionNUmber) {
				return Ext.String.format(SDBP.i18n.text.PLANUNGSVERSION__0__STATUS, versionNUmber);
			}
		},

		budgetSectionHidden: {
			bind: '{promoteActionPlanDataRecord.budgetSectionDataViewingPermissionLevel}',
			get: function (permission) {
				return permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		noBudgetSectionMsgHidden: {
			bind: '{promoteActionPlanDataRecord.budgetSectionDataViewingPermissionLevel}',
			get: function (permission) {
				return permission !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		tocSectionHidden: {
			bind: '{promoteActionPlanDataRecord.tocSectionDataViewingPermissionLevel}',
			get: function (permission) {
				return permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		noTocSectionMsgHidden: {
			bind: '{promoteActionPlanDataRecord.tocSectionDataViewingPermissionLevel}',
			get: function (permission) {
				return permission !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		budgetSectionStateModeBehavior: {
			bind: {
				simplePlanBudget: '{promoteActionPlanDataRecord.simplePlanBudget}',
				simplePlanVolumeValue: '{promoteActionPlanDataRecord.simplePlanVolumeValue}',
				isBudgetFileUploadFieldChanged: '{isBudgetFileUploadFieldChanged}'
			},
			get: function (val) {
				var simplePlanBudget = this.get('originalSimplePlanBudget'),
					simplePlanVolumeValue = this.get('originalSimplePlanVolumeValue');
				if ((simplePlanBudget === val.simplePlanBudget) && (simplePlanVolumeValue === val.simplePlanVolumeValue) && (val.isBudgetFileUploadFieldChanged === false)) {
					return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly;
				} else {
					return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
				}
			}
		},

		simplePlanBudgetModeBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.simplePlanBudgetModificationPermissionLevel}',
				budgetSectionState: '{promoteActionPlanDataRecord.budgetSectionState}'
			},
			get: function (val) {
				return this.resolveSimplePlanFieldModeBehavior(val.permission, val.budgetSectionState);
			}
		},

		simplePlanVolumeValueModeBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.simplePlanVolumeValueModificationPermissionLevel}',
				budgetSectionState: '{promoteActionPlanDataRecord.budgetSectionState}'
			},
			get: function (val) {
				return this.resolveSimplePlanFieldModeBehavior(val.permission, val.budgetSectionState);
			}
		},

		budgetPlanTemplateGenerationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'promoteActionPlanDataRecord.' + SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.budgetPlanTemplateGenerationPermissionLevel.name,
			null,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		budgetPlanDocumentBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.budgetPlanDocumentModificationPermissionLevel}',
				mode: '{slaveTabMode}',
				budgetSectionState: '{promoteActionPlanDataRecord.budgetSectionState}'
			},
			get: function (val) {
				var budgetSectionState = this.get('originalBudgetSectionState'),
					budgetSectionChangedValue = (Ext.isObject(val.budgetSectionState))
						? BC.utils.RecordUtils.idOf(val.budgetSectionState) : val.budgetSectionState;

				return this.resolveDocumentFieldBehavior(val.mode, val.permission, budgetSectionState !== budgetSectionChangedValue);
			}
		},

		tocSectionStateModeBehavior: {
			bind: {
				isTocFileUploadFieldChanged: '{isTocFileUploadFieldChanged}'
			},
			get: function (val) {
				if (val.isTocFileUploadFieldChanged === true) {
					return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
				} else {
					return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly;
				}
			}
		},

		tocInternalDocumentBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.tocInternalDocumentModificationPermissionLevel}',
				mode: '{slaveTabMode}',
				tocSectionState: '{promoteActionPlanDataRecord.tocSectionState}'
			},
			get: function (val) {
				var tocSectionState = this.get('originalTocSectionState'),
					tocSectionChangedValue = (Ext.isObject(val.tocSectionState))
						? BC.utils.RecordUtils.idOf(val.tocSectionState) : val.tocSectionState;
				return this.resolveDocumentFieldBehavior(val.mode, val.permission, tocSectionState !== tocSectionChangedValue);
			}
		},

		tocDealerDocumentBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.tocDealerDocumentModificationPermissionLevel}',
				mode: '{slaveTabMode}',
				tocSectionState: '{promoteActionPlanDataRecord.tocSectionState}'
			},
			get: function (val) {
				var tocSectionState = this.get('originalTocSectionState'),
					tocSectionChangedValue = (Ext.isObject(val.tocSectionState))
						? BC.utils.RecordUtils.idOf(val.tocSectionState) : val.tocSectionState;

				return this.resolveDocumentFieldBehavior(val.mode, val.permission, tocSectionState !== tocSectionChangedValue);
			}
		},

		tocCustomerDocumentBehavior: {
			bind: {
				permission: '{promoteActionPlanDataRecord.tocCustomerDocumentModificationPermissionLevel}',
				mode: '{slaveTabMode}',
				tocSectionState: '{promoteActionPlanDataRecord.tocSectionState}'
			},
			get: function (val) {
				var tocSectionState = this.get('originalTocSectionState'),
					tocSectionChangedValue = (Ext.isObject(val.tocSectionState))
						? BC.utils.RecordUtils.idOf(val.tocSectionState) : val.tocSectionState;

				return this.resolveDocumentFieldBehavior(val.mode, val.permission, tocSectionState !== tocSectionChangedValue);
			}
		}
	},


	resolveDocumentFieldBehavior: function (mode, permission, isSectionStateChanged) {

		if (permission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
			return BC.utils.BehaviorUtils.behaviors.READ_ONLY;
		} else if (permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
			return BC.utils.BehaviorUtils.behaviors.HIDDEN;
		} else if (permission === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {

			if (mode === BC.utils.BehaviorUtils.modes.view) {
				return BC.utils.BehaviorUtils.behaviors.READ_ONLY;
			} else if (mode === BC.utils.BehaviorUtils.modes.edit) {
				if (isSectionStateChanged) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		}
	},

	resolveSimplePlanFieldModeBehavior(permission, newBudgetSectionState) {
		var budgetSectionState = this.get('originalBudgetSectionState'),
			budgetSectionChangedValue = (Ext.isObject(newBudgetSectionState))
				? BC.utils.RecordUtils.idOf(newBudgetSectionState) : newBudgetSectionState;

		if (permission === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			if (budgetSectionState === budgetSectionChangedValue) {
				return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly;
			} else {
				return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
			}
		} else if (permission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
			return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;
		} else if (permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		}
	},

	data: {
		slaveTabMode: BC.utils.BehaviorUtils.modes.view,
		promoteActionVersionId: null,
		originalBudgetSectionState: null,
		originalTocSectionState: null,
		originalSimplePlanBudget: null,
		originalSimplePlanVolumeValue: null,
		isBudgetFileUploadFieldChanged: false,
		isTocFileUploadFieldChanged: false,
	}
});
