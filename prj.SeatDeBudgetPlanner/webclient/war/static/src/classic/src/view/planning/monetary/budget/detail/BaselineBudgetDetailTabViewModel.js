/**
 * BaselineBudget Detail Tab ViewModel
 *
 * @author rulda
 * @since 19/2/2020
 */
Ext.define('SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpBaselineBudgetDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.DateUtils',
		'SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel'
	],

	stores: {
		planningYearStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'budget/getAvailablePlanningYearList.json'
		}
	},

	formulas: {

		tabTitle: {
			bind: '{baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetName.name + '}',
			get: function (val) {
				return val ? val : SDBP.i18n.text.BASELINEBUDGETDETAIL_EMPTY_TAB_TITLE_NEUE_BUDGET;
			}
		},

		mbBtnEdit: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetDeletionPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		mbBtnNewVersion: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetVersionCreationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),
		mbBtnCopyVersion: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetVersionCopyingPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),
		updateModeBehaviorPermission: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		mbName: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetNameModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		mbDescription: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetDescriptionModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		mbCarBrand: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetCarBrandModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		mbYear: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetPlanningYearModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),
		mbTemplateGeneration: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetPlanTemplateGenerationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),
		mbDocumentModification: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'baselineBudgetRecord.' + SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetPlanDocumentModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY, BC.utils.BehaviorUtils.behaviors.ENABLED, BC.utils.BehaviorUtils.behaviors.ENABLED)
		)
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('tabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		baselineBudgetId: undefined,       //@param {String} BCcDataId
		tabMode: BC.utils.BehaviorUtils.modes.view,
		/** @type {SDBP.budget.baseline.BaselineBudgetDetailOTO} */
		baselineBudgetRecord: undefined,
		baselineBudgetPlanData: undefined
	}
});
