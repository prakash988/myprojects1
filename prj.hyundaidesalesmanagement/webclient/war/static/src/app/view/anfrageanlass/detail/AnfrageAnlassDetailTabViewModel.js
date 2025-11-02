/**
 * AnfrageAnlass detail tab view model
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 * @abstract
 */
Ext.define('HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmAnfrageAnlassDetailTabViewModel',

	requires: [
		'BC.data.LocalGridStore',
		'BC.store.KeyValueStore',
		'HDSM.i18n'
	],

	uses: [
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
	],

	formulas: {

		mbFields: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'anfrageDetailData.anfrageAnlassModifyPermission',
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		mbDefineFields: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'anfrageDetailData.anfrageAnlassDefineFieldsPermission',
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		mbEditButton: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'anfrageDetailData.anfrageAnlassModifyPermission',
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		loesungDialogTitle: {
			bind: '{loesungDialogTitleSuffix}',
			get: function (suffix) {
				return BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTabViewModel|Loesung##") + ' - ' + suffix;
			}
		},
		loesungTextsModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'modifyTextsPermissionLevel',
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			BC.utils.BehaviorUtils.behaviors.ENABLED
		),
		loesungAktivModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'modifyAktivPermissionLevel',
			BC.utils.BehaviorUtils.behaviors.DISABLED,
			null,
			BC.utils.BehaviorUtils.behaviors.ENABLED
		),
		loesungDeleteButtonDisabled: {
			bind: '{selectedLoesung}',
			get: function (selection) {
				var perm = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.deletePermissionLevel.name;
				return !selection || !BC.utils.BehaviorUtils.isEnabled(selection.get(perm));
			}
		},
	},

	stores: {

		erstellungComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readBenutzerRolleList4ErstellungCombo.json',
			model: HDSM.modelGen.common.CommonLongAndStringOTOModel
		},

		sichtbarkeitComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readSichtbarkeitCombo.json',
			model: BC.modelGen.LocalizedEnumOTOModel
		},

		zustandigComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readBenutzerRolleList4EinzelfreigabeCombo.json',
			model: BC.modelGen.LocalizedEnumOTOModel
		},

		umsetzungComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readBenutzerGrpList4ZustaendigkeitCombo.json',
			model: BC.modelGen.LocalizedEnumOTOModel
		},

		bearbeitungComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readBenutzerRolleList4BearbeitungCombo.json',
			model: HDSM.modelGen.common.CommonLongAndStringOTOModel
		},

		einzelfreigabComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrageanlass/readBenutzerRolleList4EinzelfreigabeCombo.json',
			model: HDSM.modelGen.common.CommonLongAndStringOTOModel
		},

		loesungGridStore: {
			type: 'bcLocalGridStore',
			model: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel
		}
	},


	data: {
		masterTabMode: BC.utils.BehaviorUtils.modes.view,
		selectedLoesung: undefined,
		loesungDialogMode: undefined,
		loesungDialogTitleSuffix: undefined,
		/** @type {HDSM.anfrage.AnfrageAnlassInfoOTO} */
		anfrageDetailData: null
	}
});
