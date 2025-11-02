/**
 * Potential Volume Plan Detail Tab ViewModel
 *
 * @author solana
 * @since 12-Oct-21
 */

Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPotentialVolumeDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel'
	],

	formulas: {
		sectionCreatingModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanningSectionCreationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		calculationModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanDataCalculationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		validateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanValidationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		freezeModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanFreezingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		exportModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanReportGenerationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		publishModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.potentialVolumePlanPublishingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		title: {
			bind: '{potentialVolumePlanRecord.planName}',
			get: function (planName) {
				return Ext.String.format(
					SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanDetailTabViewModel.TITLE,
					planName)
			}
		}
	},

	data: {
		potentialVolumePlanId: null,
		potentialVolumePlanRecord: null,
		potentialVolumePlanningSectionId: null,
		defaultActiveTab: null,
		validationOverlappingCarsText: null,
		validationNotFittingCarsText: null,
		validationStatusChange: false,
		validationStatusChangeText: null,
		validationLastAction: null,
		isInit: true,
	}
});
