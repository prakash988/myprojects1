/**
 * Anfrage wizard dialog view model
 *
 * @author roman.klimes
 * @since 13.03.2023
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageWizardDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageWizardDialogViewModel',

	uses: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'HDSM.i18n',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
	],

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'HDSM.EnumMetadata'
	],

	stores: {
		anfrageStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readExistingAnfrageCombo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
		},
		anfrageTypStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readAnfrageTypList4ComboNewAnfrage.json',
			tContext: '{tContext}'
		},
		anlassStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readAnlassCombo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onAnlassBeforeLoad'
			}
		},
		bemerkungStore: {
			type: 'bcStore',
			url: 'anfrage/readAnfrageAnlassLoesungList4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
			listeners: {
				beforeload: 'onBemerkungBeforeLoad'
			},
			addEmptyValue: true
		},
		werKannSehenStore: {
			type: 'bcLocalizedEnumStore',
			tContext: '{tContext}',
			url: 'anfrage/readSichtbarFuerCombo.json'
		},
		empfaengerListStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readCommentUserGroups.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onEmpfaengerListBeforeLoad'
			}
		},
		statusComboStore: {
			type: 'bcLocalizedEnumStore',
			url: 'anfrage/readStatus4StatusDlgCombo.json',
			tContext: '{tContext}',
			listeners: {
				beforeload: 'onStatusCombosBeforeload'
			}
		},
		zustaendigComboStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readZustaendig4StatusDlgCombo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onZustaendigComboBeforeload'
			}
		},
		bearbeiterComboStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readBearbeiterStatusDlgCombo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onStatusCombosBeforeload'
			}
		}
	},

	formulas: {
		title: {
			bind: {
				radioValue: '{radioValue}',
				anfrage: `{selectedAnfrage}`
			},
			get: function (data) {
				const text = HDSM.modelGen.common.CommonLongAndStringOTOModel.metadata.text.name,
					anfrageNr = data.anfrage && (data.anfrage[text] || data.anfrage.get(text)),
					title = BC.i18n.Localizator.createKey("HDSM.i18n", "$$Bemerkung zu neuer Anfrage##")
				return data.radioValue === 'new'
					? title
					: `${title} ${anfrageNr || "XXXXXX"}`;
			}
		},
		buttonDisabled: {
			bind: {
				activeTab: '{activeTab}',
				step1Valid: '{step1Valid}',
				step2Valid: '{step2Valid}'
			},
			get: function (data) {
				switch (data.activeTab) {
					case 0:
						return !data.step1Valid;
					case 1:
						return !data.step2Valid;
					default:
						return true;
				}
			}
		},
		haendlerBehavior: {
			bind: {
				radioValue: '{radioValue}',
				//permission: `{permissions.${ HDSM.ManualRechtMetadata.ANFRAGE.HAENDLER_FIELD.name}}`
			},
			get: function (data) {
				return data.radioValue === 'new'
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
		otherBehavior: {
			bind: {
				anlass: `{wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}}`,
				//permission: `{permissions.${ HDSM.ManualRechtMetadata.ANFRAGE.OTHER_FIELDS.name}}`
			},
			get: function (data) {
				//if (BC.utils.BehaviorUtils.isEnabled(data.permission)) {
				return data.anlass
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
				// } else {
				// 	return BC.utils.BehaviorUtils.behaviors[BC.utils.CommonUtils.getPermissionValue(data.permission)];
				// }
			}
		},
		anlassDisabled: {
			bind: {
				radioValue: '{radioValue}',
				anfrageTyp: '{wizardData.' + HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anfrageTyp.name + '}',
				//bereich: '{wizardData.' +HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.bereich.name + '}'
			},
			get: function (data) {
				return !(data.radioValue === 'new' && data.anfrageTyp/* && data.bereich*/);
			}
		},
		empfaengerListBehavior: {
			bind: {
				//permission: '{permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.EMPFAENGER_MODIFICATION.name + '}',
				anlass: '{wizardData.' + HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name + '}',
				recipientType: '{wizardData.' + HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.recipientType.name + '}'
			},
			get: function (data) {
				//if (BC.utils.BehaviorUtils.isEnabled(data.permission)) {
				return data.anlass && data.recipientType === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
				// } else {
				// 	return BC.utils.BehaviorUtils.behaviors[BC.utils.CommonUtils.getPermissionValue(data.permission)];
				// }
			}
		}
	},

	data: {
		wizardData: BC.utils.RecordUtils.createNullTOByMetadata(HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata),
		//moduleSpecificData: {},
		//urlSuffix: 'NewAnfrage', // VfwPlanner, SfbcPlanner, LbPlanner, QVorgang or Kfz
		//fahrzeuglisteErgebnisData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.create,
		activeTab: 0,
		radioValue: 'new',
		selectedAnfrage: null,
		preselectedHaendler: null,
		//permissions: null,
		step1Valid: false,
		step2Valid: false,
		resetStatus: true,
		wizardPermissions: {
			step1: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
			step2: BC.EnumMetadata.permissionLevel.constants.ENABLED.name
		}
	}
});