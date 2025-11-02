/**
 * Anfrage detail - Grundlagen subtab view model
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageGrundlagenSubTabViewModel',

	requires: [
		'BC.data.LocalGridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
	],

	uses: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.i18n',
		'BC.utils.CommonUtils',
		'HDSM.modelGen.anfrage.AnfrageCommentItemOTOModel',
		'HDSM.modelGen.common.CommonCommentItemOTOModel',
	],

	stores: {
		bemerkungenGridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'anfrage/readBemerkungenDokumente.json',
			model: 'HDSM.modelGen.anfrage.AnfrageCommentItemOTOModel',
			listeners: { beforeload: "onBemerkungenStoreBeforeLoad" }
		},
	},

	formulas: {

		isDefineCommentRecipientEnabled: {
			bind: '{permissionDefineCommentRecipient}',
			get: function (permissionDefineCommentRecipient) {
				return BC.utils.CommonUtils.getPermissionValue(permissionDefineCommentRecipient) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
			}
		},

		istGelesenBehavior: {
			bind: '{bemerkungSelectedGridRecord.istGelesen}',
			get: function (istGelesen) {
				const bu = BC.utils.BehaviorUtils;
				let modeBehaviors = bu.createModeBehavior(bu.behaviors.DISABLED, bu.behaviors.ENABLED, bu.behaviors.HIDDEN);

				if (istGelesen === null || istGelesen === undefined) {
					modeBehaviors = bu.modeBehaviors.hiddenForAll;
				}
				return modeBehaviors;
			}
		},

		permissionModificationBehavior: {
			get: function (get) {
				const behaviorUtils = BC.utils.BehaviorUtils;

				//only for forcing call the formula after showing dialog
				get("bemerkungDialogForm.rendered");

				return behaviorUtils.createModeBehavior(behaviorUtils.behaviors.READ_ONLY, get("permissionModification"), behaviorUtils.behaviors.ENABLED);
			}
		},

		empfaengerRadioGroupBehavior: {
			bind: {
				permissionEmpfaengerModification: '{permissionEmpfaengerModification}',
				rendered: '{bemerkungDialogForm.rendered}'  //only for forcing call the formula after showing dialog
				//permissionDefineCommentRecipient: '{permissionDefineCommentRecipient}'
			},
			get: function (data) {
				const behaviorUtils = BC.utils.BehaviorUtils;

				//DISABLED is solved with the help of buttons so here it is overridden

				const permission = behaviorUtils.getMostRestrictiveMergedPermission(
					data.permissionEmpfaengerModification /*, data.permissionDefineCommentRecipient*/);

				return behaviorUtils.getMergedPermissionRestrictedModeBehavior(permission, behaviorUtils.modeBehaviors.hiddenForViewOnly);
			}
		},

		mbBemerkungModify: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'bemerkungSelectedGridRecord.' + HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.modificationRight.name,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			null,
			null
		)
	},

	data: {
		anlassBackup: null,
		anlassComboActivated: false,

		bemerkungSelectedGridRecord: null,

		mbBemerkungModify: BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled,
	}
});