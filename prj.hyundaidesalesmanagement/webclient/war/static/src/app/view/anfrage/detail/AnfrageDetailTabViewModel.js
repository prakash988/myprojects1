/**
 * Anfrage detail tab view model
 *
 * @author roman.klimes
 * @since 01.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageDetailTabViewModel', {
	extend: 'HDSM.view.anfrage.detail.AnfrageCommonTabViewModel',
	alias: 'viewmodel.hdsmAnfrageDetailTabViewModel',

	requires: [
		'HDSM.i18n'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.i18n'
	],


	stores: {
		// anfragetypComboStore: {
		// 	type: 'bcKeyValueStore',
		// 	tContext: '{tContext}',
		// 	url: 'anfrage/readAnfrageTypList4ComboNewAnfrage.json',
		// 	model: 'BC.modelGen.LocalizedEnumOTOModel'
		// },
		anlassComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'anfrage/readAnlassCombo.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			// when the model above is used there is some problem like:
			// "Uncaught Error: The model ID configured in data (" HDSM.modelGen.common.CommonLongAndStringOTOModel-1")
			// has been rejected by the int field converter for the id field"
			proxy: {
				extraParams: {
					anfrageTyp: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp.name + '}'
				}
			}
		}
	},

	formulas: {
		title: {
			bind: '{anfrageNumber}',
			get: function (number) {
				return number
					? BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageDetailTabViewModel|Anfrage##") + ' ' + number
					: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageDetailTabViewModel|Anfrage##");
			}
		},
		regionGebiet: {
			bind: {
				region: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.regionCode.name + '}',
				glvGebiet: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.gebietCode.name + '}',
				//glfGebiet: '{dataAnfrage.' +HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.glfGebietCode.name + '}'
			},
			get: function (data) {
				return data.region + ' / ' + (data.glvGebiet || '') /*+ ' / ' + (data.glfGebiet || '')*/;
			}
		},
		// modifyModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.MODIFY_ANFRAGE.name,
		// 	null,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),
		// kulanzModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'dataAnfrage.' +HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.kulanzButtonPermission.name,
		// 	null,
		// 	//BC.utils.BehaviorUtils.behaviors.HIDDEN,
		// 	//BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),
		// anfragetypModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.ANFRAGE_TYP_MODIFY.name,
		// 	null,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),
		// fsAgModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.FS_AG_BUTTON_ACCESS.name,
		// 	null,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),
		kulanzModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.kulanzButtonPermission.name,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		bearbeitenButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bearbeitenPermission.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		modifyFieldsModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.modifyFieldsPermission.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY,
			null,
			null
		)
		// headerHdlHiddenModeBehavior: {
		// 	bind: {
		// 		modifyFieldsModeBehavior: '{modifyFieldsModeBehavior}',
		// 		dataAnfrage: '{dataAnfrage}'
		// 	},
		// 	get: function (data) {
		// 		if (data.dataAnfrage.isRestrictedLayout) {
		// 			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		// 		} else {
		// 			return data.modifyFieldsModeBehavior;
		// 		}
		// 	}
		// },
		// bearbeiterHiddenModeBehavior: {
		// 	bind: {
		// 		modifyFieldsModeBehavior: '{bearbeiterFieldModeBehavior}',
		// 		dataAnfrage: '{dataAnfrage}'
		// 	},
		// 	get: function (data) {
		// 		if (data.dataAnfrage.isRestrictedLayout) {
		// 			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
		// 		} else {
		// 			return data.bearbeiterFieldModeBehavior;
		// 		}
		// 	}
		// },

		// mbEntsperrenButton: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	'permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.ALLOW_ENTSPERREN.name,
		// 	null,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),

		// entsperrenIconCls: {
		// 	bind: '{dataAnfrage.gesperrtAm}',
		// 	get: function (gesperrtAm) {
		// 		return gesperrtAm == null ? 'fa fa-unlock' : 'fa fa-lock';
		// 	}
		// },

		// entsperrenTitle: {
		// 	bind: '{dataAnfrage.gesperrtAm}',
		// 	get: function (gesperrtAm) {
		// 		return gesperrtAm == null ? HDSM.i18n.text.SPERREN : HDSM.i18n.text.ANFRAGE_ANFRAGEDETAILTAB_ENTSPERREN;
		// 	}
		// }
	},

	data: {
		dataAnfrage: undefined,
		anfrageNumber: null,
		bearbeiterBackup: undefined,
		//anfrageTypBackup: undefined,
		//bereichBackup: undefined,
		anlassBackup: undefined,
		masterTabMode: BC.utils.BehaviorUtils.modes.view,
		//wizard: false,
		//isEntsperrt: undefined,
		//bonusSanktionierungAccess: null,
		anfrageButton: false,
		defaultActiveTabPermissionName: undefined,

		//modifyModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		statusModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		//anfragetypModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		//fsAgModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		anfrageModeBehavior: BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.HIDDEN, BC.utils.BehaviorUtils.behaviors.ENABLED, BC.utils.BehaviorUtils.behaviors.HIDDEN),

		//mbEntsperrenButton: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,


	}
});