/**
 * Anfrage detail - Anfrage subtab view model
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageWertigkeitSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'HDSM.i18n',
	],

	uses: [
		'BC.EnumMetadata',
		'BC.i18n',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageLoesungItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	stores: {
		wertigkeitStore: {
			type: 'bcGridStore',
			proxy: {
				type: 'memory'
			}
		},

		benutzerGrpComboStore: {
			type: 'bcKeyValueStore',
			url: 'anfrage/readBenutzerGrp4Freigabe.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
		},

		loesungComboStore: {
			type: 'bcStore',
			url: 'anfrage/readAnfrageAnlassLoesungList4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.anfrage.AnfrageLoesungItemOTOModel',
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
		freigabenAddButtonsHidden: {
			bind: {
				mode: '{masterTabMode}',
				permission: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.modifyFieldsPermission.name + '}',
			},
			get: function (data) {
				return data.mode === BC.utils.BehaviorUtils.modes.view
						|| !BC.utils.BehaviorUtils.isEnabled(data.permission);
			}
		},

		freigabenButtonsBehavior: {
			bind: {
				mode: '{masterTabMode}',
				selection: '{selectedFreigabeRecord}',
				permission: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.modifyFieldsPermission.name + '}',
			},
			get: function (data) {
				return {
					hidden: data.mode === BC.utils.BehaviorUtils.modes.view
					|| !BC.utils.BehaviorUtils.isEnabled(data.permission),
					disabled: !data.selection || !BC.utils.BehaviorUtils.isEnabled(data.selection.get(HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.deleteEditEinzelfreigabeRight.name))
				}
			}
		},
		freigabeDialogTitle: {
			bind: '{freigabeDialogTitleSuffix}',
			get: function (suffix) {
				return BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabViewModel|Freigaben##") + ' - ' + suffix;
			}
		},
		entscheidungModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'selectedFreigabeRecord.' + HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.modifyDecisionRight.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			null
		)
	},

	data: {
		betrachtung: undefined,
		datenstand: undefined,
		isBetrachtungVisible: undefined,
		kulanzAnlassLoesung: null,
		loesung: undefined,
		wertigkeitTitle: undefined,
		freigabeDialogTitleSuffix: undefined,
		freigabeDialogMode: undefined,
		selectedFreigabeRecord: null
	}
});