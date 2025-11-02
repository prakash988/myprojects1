/**
 * Kulanz common view model for detail and wizard tab
 *
 * @author roman.klimes
 * @since 03.11.2017
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageCommonTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdmsAnfrageCommonTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'Ext.data.proxy.Memory'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	stores: {
		bezugStore: {
			type: 'bcStore',
			model: 'HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		freigabeStore: {
			type: 'bcStore',
			model: 'HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		statusComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrage/readStatus4StatusDlgCombo.json',
			model: 'BC.modelGen.LocalizedEnumOTOModel',
			proxy: {
				extraParams: '{extraParams4statusCombos}'
			}
		},
		zustaendigComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrage/readZustaendig4StatusDlgCombo.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onZustaendigComboBeforeload'
			}
		},
		bearbeiterComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrage/readBearbeiterStatusDlgCombo.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			proxy: {
				extraParams: '{extraParams4statusCombos}'
			}
		}
	},

	formulas: {
		extraParams4statusCombos: {
			bind: {
				idAnfrage: '{idAnfrage}',
				idHaendler: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.idHaendler.name + '}',
				anlass: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anlass.name + '}',
				istAnfrage: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.istAnfrage.name + '}'
			},
			get: function (data) {
				/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
				const params = {};
				params.idAnfrage = data.idAnfrage;
				params.idHaendler = data.idHaendler;
				params.anlass = data.anlass;
				params.istAnfrage = data.istAnfrage;
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
		// extraParams4anlassCombo: {
		// 	bind: {
		// 		bereich: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bereich.name + '}',
		// 		kulanzTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.kulanzTyp.name + '}'
		// 	},
		// 	get: function (data) {
		// 		var params = {};
		// 		params.bereich = data.bereich;
		// 		params.kulanzTyp = data.kulanzTyp;
		// 		return BC.utils.RequestUtils.encodeRequestParams(params);
		// 	}
		// },
		// modifyFieldsModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' + HDSM.ManualRechtMetadata.KULANZ.MODIFY_FIELDS.name,
		// 	BC.utils.BehaviorUtils.behaviors.READ_ONLY,
		// 	null,
		// 	null
		// ),
		statusFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dataStatus.' + HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.statusChangePermission.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			null
		),
		zustaendigFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dataStatus.' + HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.zustaendigChangePermission.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			null
		),
		// bearbeiterFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' + HDSM.ManualRechtMetadata.KULANZ.BEARBEITER_FIELD_STATUS_DIALOG.name,
		// 	BC.utils.BehaviorUtils.behaviors.DISABLED,
		// 	null,
		// 	null
		// ),
		// istAbweichungenDesVerkaufendenTextModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'dataStatus.' + HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAbweichungenDesVerkaufendenTextAvailablePermission.name,
		// 	BC.utils.BehaviorUtils.behaviors.DISABLED,
		// 	null,
		// 	null
		// ),
		// istAbweichungenDesVerkaufendenTextModeBehaviorWithCheckBoxModeBehavior: {
		// 	bind: {
		// 		istAnfrageKannAbweichungen: '{istAnfrageKannAbweichungen}',
		// 		istAbweichungenDesVerkaufendenTextModeBehavior: '{istAbweichungenDesVerkaufendenTextModeBehavior}'
		// 	},
		// 	get: function (data) {
		// 		if (data.istAnfrageKannAbweichungen) {
		// 			return BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
		// 		} else {
		// 			return data.istAbweichungenDesVerkaufendenTextModeBehavior;
		// 		}
		// 	}
		// }
	},

	data: {
		idAnfrage: undefined,
		dataAnfrage: undefined,
		dataStatus: undefined,
		permissions: undefined,
		statusDialogMode: BC.utils.BehaviorUtils.modes.edit,

		//bezugListForStatusDialogData: null,
		//step3Loaded: null,

		modifyFieldsModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		bearbeiterFieldModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		istAbweichungenDesVerkaufendenTextModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
		istAbweichungenDesVerkaufendenTextModeBehaviorWithCheckBoxModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
	}
});