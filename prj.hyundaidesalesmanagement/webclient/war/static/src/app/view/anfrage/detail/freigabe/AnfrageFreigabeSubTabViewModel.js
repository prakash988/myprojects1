/**
 * Anfrage detail - Bezüge subtab view model
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageFreigabeSubTabViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'HDSM.EnumMetadata'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBezugInfoOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	stores: {

		benutzerGrpComboStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readBenutzerGrp4Freigabe.json',
			tContext: '{tContext}',
			//model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
		}
	},

	formulas: {
		bezugDialogTitle: {
			bind: '{bezugDialogTitleSuffix}',
			get: function (suffix) {
				return BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTabViewModel|'Anfrage bezieht sich auf'##") + ' - ' + suffix;
			}
		},
		bezugImportButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'permissions.' + HDSM.modelGen.anfrage.AnfrageBezugInfoOTOModel.metadata.importPermission.name,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			null,
			null
		),
		bezugNewButtonsBehavior: {
			bind: {
				mode: '{masterTabMode}',
				anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}',
				permission: '{permissions.bezugemodifyPermission}',
			},
			get: function (data) {
				if (data.anfrageTyp) {
					return {
						hidden: data.mode === BC.utils.BehaviorUtils.modes.view ||
							!BC.utils.BehaviorUtils.isEnabled(data.permission) ||
							data.anfrageTyp.id === HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.constants.SONSTIGE.name,
						disabled: false
					}
				} else {
					return {
						hidden: true,
						disabled: true
					}
				}
			}
		},
		bezugEditDeleteButtonBehavior: {
			bind: {
				mode: '{masterTabMode}',
				selection: '{selectedBezugRecord}',
				anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}',
				permission: '{permissions.bezugemodifyPermission}',
			},
			get: function (data) {
				if (data.anfrageTyp) {
					return {
						hidden: data.mode === BC.utils.BehaviorUtils.modes.view ||
							!BC.utils.BehaviorUtils.isEnabled(data.permission) ||
							data.anfrageTyp.id === HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.constants.SONSTIGE.name,
						disabled: !data.selection //|| !BC.utils.BehaviorUtils.isEnabled(data.selection.get(HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.modifyBezugPermission.name))
					}
				} else {
					return {
						hidden: true,
						disabled: true
					}
				}
			}
		},

		carlineBehavior: {
			bind: {
				anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}',
				mode: '{bezugDialogMode}'
			},
			get: function (data) {
				if (data.anfrageTyp) {
					const hidden = data.anfrageTyp.id !== HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.constants.VFW_HALTUNG.name &&
						data.anfrageTyp.id !== HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.constants.LW_HALTUNG.name;
					return {
						hidden: hidden,
						disabled: hidden || data.mode === BC.utils.BehaviorUtils.modes.view
					}
				} else {
					return {
						hidden: true,
						disabled: true
					}
				}
			}
		},

		fgnBehavior: {
			bind: {
				anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}',
				mode: '{bezugDialogMode}'
			},
			get: function (data) {
				if (data.anfrageTyp) {
					return {
						hidden: data.anfrageTyp.id !== HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.constants.PRAEMIENANTRAG.name,
						disabled: data.mode === BC.utils.BehaviorUtils.modes.view
					}
				} else { // see the antragNumberBehavior above for explanation
					return {
						hidden: true,
						disabled: true
					}
				}
			}
		}
	},

	data: {
		selectedBezugRecord: null,
		selectedBezugRecordBackup: null,
		bezugDialogMode: undefined,
		bezugDialogTitleSuffix: undefined,
		bestellung: null,
		uploadValue: null,
		selectedCheckcolumn: [],
		isNotCheckedAuswahl: true,
		permissions: null,

		kalkulationUploadModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		formButtonModeBehavior: null,
		freigabeUploadModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		bezugImportButtonModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
		auswahlButtonBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		copyButtonBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll

	}
});