/**
 * TODO - add description
 *
 * @author jaroslav.rulisek
 * @since 19.07.2023
 */
Ext.define('HDSM.view.common.BemerkungEditDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBemerkungEditDialogViewModel',

	uses: [
		'BC.EnumMetadata',
		'BC.data.LocalGridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.common.CommonEmpfaengerItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	stores: {
		werKannSehenStore: {
			type: 'bcLocalizedEnumStore',
			tContext: '{tContext}',
			url: 'anfrage/readSichtbarFuerCombo.json'
		},

		empfaengerGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonEmpfaengerItemOTOModel'
		},
		empfaengerSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrage/readCommentUserGroups.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onEmpfaengerBeforeLoad'
			}
		},


		/*
				anfrageStore: {
					type: 'bcKeyValueStore',
					url: 'anfrage/readExistingAnfrageCombo.json',
					tContext: '{tContext}',
					model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
				},
				dealerStore: {
					type: 'bcStore',
					url: 'haendler/readHaendlerRestrictCombo.json',
					tContext: '{tContext}',
					model: 'HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel'
				},
				anfrageTypComboStore: {
					type: 'bcKeyValueStore',
					tContext: '{tContext}',
					url: 'anfrage/readAnfrageTypList4ComboNewAnfrage.json',
					model: 'BC.modelGen.LocalizedEnumOTOModel'
				},
				anlassComboStore: {
					type: 'bcKeyValueStore',
					tContext: '{tContext}',
					url: 'anfrage/readAnlassCombo.json',
					model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
					// when the model above is used there is some problem like:
					// "Uncaught Error: The model ID configured in data ("HDSM.modelGen.common.CommonLongAndString4ComboOTOModel-1")
					// has been rejected by the int field converter for the id field"
					proxy: {
						extraParams: {
							anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}'
						}
					}
				},
		 */
		loesungComboStore: {
			type: 'bcStore',
			url: 'anfrage/readAnfrageAnlassLoesungList4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
			proxy: {
				extraParams: {
					typ: HDSM.EnumMetadata.anfrage.AnfrageAnlassLoesungTyp.constants.LOESUNG.name,
					idAnfrageAnlass: '{dataAnfrage.idAnfrageAnlass}',
					idAnfrageAnlassLoesung: '{dataAnfrage.anlass.id}'
				}
			},
			addEmptyValue: true
		},

	},

	formulas: {
		empfaengerMultiselectBehavior: {
			bind: {
				permissionEmpfaengerModification: '{permissionEmpfaengerModification}',
				recipientType: '{bemerkungSelectedGridRecord.recipientType}',
				rendered: '{bemerkungDialogForm.rendered}'  //only for forcing call the formula after showing dialog
				//permissionDefineCommentRecipient: '{permissionDefineCommentRecipient}'
			},
			get: function (data) {
				const behaviorUtils = BC.utils.BehaviorUtils;

				//DISABLED is solved with the help of buttons so here it is overridden

				let permission = data.permissionEmpfaengerModification;

				if (BC.utils.RecordUtils.idOf(data.recipientType) === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name) {
					permission = BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
				}

				return behaviorUtils.getMergedPermissionRestrictedModeBehavior(permission, behaviorUtils.modeBehaviors.hiddenForViewOnly);
			}
		},

		bemerkungDialogTitle: {
			bind: '{bemerkungDialogMode}',
			get: function (mode) {
				let title = BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.DLG.BEMERKUNGENDOKUMENTE.TITLE||Bemerkungen##") + ' - ';

				if (BC.utils.BehaviorUtils.modes.edit === mode) {
					title = title + BC.i18n.text.common.btn.edit.LABEL;
				} else if (BC.utils.BehaviorUtils.modes.create === mode) {
					title = title + BC.i18n.text.common.btn.neu.LABEL;
				} else {
					title = title + BC.i18n.text.common.btn.details.LABEL;
				}
				return title;
			}
		}


		// empfaengerPanelBehavior: {
		// 	get: function (get) {
		// 		var behaviorUtils = BC.utils.BehaviorUtils;
		//
		// 		//DISABLED is solved with the help of buttons so here it is overridden
		//
		// 		var permission = behaviorUtils.getMostRestrictiveMergedPermission(
		// 			get("permissionEmpfaengerModification"), get("permissionDefineCommentRecipient"));
		//
		// 		if (permission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
		// 			permission = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
		// 		}
		//
		// 		//only for forcing call the formula after showing dialog
		// 		get("bemerkungDialogForm.rendered");
		//
		// 		//extra logic for Quelle combo
		// 		if (Ext.isDefined(get("quelleCombo")) && !get("quelleCombo.hidden") && !get("quelleCombo.selection")
		// 			|| get("quelleCombo.selection.id") === HDSM.EnumMetadata.vorgang.AntragKfzQuelle.constants.KFZ.name
		// 			|| get("quelleCombo.selection.id") === HDSM.EnumMetadata.vorgang.AntragKfzQuelle.constants.OTHERS.name
		// 		) {
		// 			return behaviorUtils.behaviors.HIDDEN;
		// 		}
		//
		// 		return behaviorUtils.getMergedPermissionRestrictedModeBehavior(permission, behaviorUtils.modeBehaviors.enabledForAll)[get("bemerkungDialogMode")];
		// 	}
		// },
	},

	data: {
		newBemerkungMode: null,
		bemerkungRecipientType: HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name,
		/** @type { HDSM.anfrage.AnfrageCommentInfoITO[]} */
		vorgangCommentInfo: [],
		bemerkungDialogMode: BC.utils.BehaviorUtils.modes.create,
	}
});