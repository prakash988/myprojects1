/**
 * Planer Ausnahmegenehmigung Dialog ViewModel
 *
 * @author Ladislav Solana
 * @since 21-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerAusnahmegenehmigungDialogViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel',
		'HDSM.modelGen.planer.detail.PlanerDataOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	stores: {
		zeitraumVonStore: {
			type: 'bcStore',
			proxy: 'memory',
		},
		zeitraumBisStore: {
			type: 'bcStore',
			proxy: 'memory',
		},

		anfrageStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'vfwPlaner/readKulanzCombo.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			proxy: {
				extraParams: {
					IdHaendler: '{idHaendler}',
					Jahr: '{jahr}',
					IdModellSet: null, //'{ausnahmegenehmigungData.' + HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idModellSet.name + '}'
				}
			}
		},
	},

	formulas: {
		currentAusnahmegenehmigungDataType: {
			bind: {
				ausnahmegenehmigungData: '{ausnahmegenehmigungData}',
				stichtagMessungRadioValue: '{stichtagMessungRadioValue}',
				gruppeMessungRadioValue: '{gruppeMessungRadioValue}'
			},
			get: (data) => {
				let resultType;
				if (data.stichtagMessungRadioValue) {
					resultType = HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.STICHTAGMESSUNG.name;
				} else if (data.gruppeMessungRadioValue) {
					resultType = HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.MODELLSET.name;
				} else {
					resultType = data.ausnahmegenehmigungData ?
						data.ausnahmegenehmigungData[HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.type.name] :
						null;
				}
				return resultType;
			}
		},
		modeBehaviorEditAusnahmegenehmigung: {
			bind: '{schedulerDataPermissions.' +
				HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungModificationPermissionLevel.name + '}',
			get: (permissionLevel) => {
				let modeBehavior;
				if (permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					modeBehavior = BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly;
				} else {
					modeBehavior = BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
				}
				return modeBehavior;
			}
		},
		stichtagmessungValueFormula: {
			bind: {
				ausnahmegenehmigungData: '{ausnahmegenehmigungData}',
				stichtagMessungRadioValue: '{stichtagMessungRadioValue}'
			},
			get: (data) => {
				let defaultValue = false;

				if (data.ausnahmegenehmigungData && data.ausnahmegenehmigungData.stichtagmessungVon.idStichtagmessung !== null && data.ausnahmegenehmigungData.stichtagmessungBis.idStichtagmessung !== null) {
					defaultValue = true;
				}
				return data.stichtagMessungRadioValue === null ? defaultValue : (defaultValue || data.stichtagMessungRadioValue);
			}
		},
		gruppeMessungValueFormula: {
			bind: {
				ausnahmegenehmigungData: '{ausnahmegenehmigungData}',
				gruppeMessungRadioValue: '{gruppeMessungRadioValue}',
				isStichtagComponentsHidden: '{isStichtagComponentsHidden}'
			},
			get: (data) => {
				let defaultValue = false;

				if (data.ausnahmegenehmigungData && data.ausnahmegenehmigungData.stichtagmessungVon.idStichtagmessung === null && data.ausnahmegenehmigungData.stichtagmessungBis.idStichtagmessung === null) {
					defaultValue = true;
				}
				if (data.isStichtagComponentsHidden) {
					defaultValue = true;
				}
				return data.gruppeMessungRadioValue === null ? defaultValue : (defaultValue || data.gruppeMessungRadioValue);
			}
		},
		dateFieldVonMinDateFormula: {
			bind: '{jahr}',
			get: (jahr) => {
				return `1.1.${jahr}`;
			}
		},
		dateFieldMaxDateFormula: {
			bind: '{jahr}',
			get: (jahr) => {
				return `31.12.${jahr}`;
			}
		},
		dateFieldBisDateFormula: {
			bind: {
				modellSetVon: '{ausnahmegenehmigungData.' +
					HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.modellSetVon.name + '}',
			},
			get: (data) => {
				return data.modellSetVon;
			}
		},
		isStichtagComponentsHidden: {
			bind: '{stichtagmessungInAusnahmebedingungSupported}',
			get: (stichtagmessungInAusnahmebedingungSupported) => {
				return !stichtagmessungInAusnahmebedingungSupported;
			}
		},
		gruppeMessungModeBehavior: {
			bind: {
				defaultGruppeMessungModeBehavior: '{defaultGruppeMessungModeBehavior}',
				currentAusnahmegenehmigungDataType: '{currentAusnahmegenehmigungDataType}',
				ausnahmegenehmigungMode: '{ausnahmegenehmigungMode}'
			},
			get: (data) => {
				return data.ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.edit ?
					(data.currentAusnahmegenehmigungDataType === HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.MODELLSET.name ?
						BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly :
						BC.utils.BehaviorUtils.modeBehaviors.disabledForAll) :
					data.defaultGruppeMessungModeBehavior;
			}
		},
		gruppeMessungComponentsModeBehavior: {
			bind: {
				defaultGruppeMessungComponentsModeBehavior: '{defaultGruppeMessungComponentsModeBehavior}',
				gruppeMessungValueFormula: '{gruppeMessungValueFormula}'
			},
			get: (data) => {
				return data.gruppeMessungValueFormula ?
					BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
			}
		},
		stichtagmessungModeBehavior: {
			bind: {
				defaultStichtagmessungModeBehavior: '{defaultStichtagmessungModeBehavior}',
				isStichtagComponentsHidden: '{isStichtagComponentsHidden}',
				currentAusnahmegenehmigungDataType: '{currentAusnahmegenehmigungDataType}',
				ausnahmegenehmigungMode: '{ausnahmegenehmigungMode}'
			},
			get: (data) => {
				return data.isStichtagComponentsHidden ?
					BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
					(data.ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.edit ?
						(data.currentAusnahmegenehmigungDataType === HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.MODELLSET.name ?
							BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
							BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly) :
						data.defaultStichtagmessungModeBehavior);
			}
		},
		stichtagmessungComponentsModeBehavior: {
			bind: {
				defaultStichtagmessungComponentsModeBehavior: '{defaultStichtagmessungComponentsModeBehavior}',
				isStichtagComponentsHidden: '{isStichtagComponentsHidden}',
				stichtagmessungValueFormula: '{stichtagmessungValueFormula}'
			},
			get: (data) => {
				const defaultModeBehavior = data.stichtagmessungValueFormula ?
					BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				return data.isStichtagComponentsHidden ?
					BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
					defaultModeBehavior;
			}
		}
	},

	data: {
		gruppe: null,
		zeitraumVon: null,
		zeitraumBis: null,
		savedZeitraumForStichtagMessung: null,
		ausnahmegenehmigungData: null,
		defaultStichtagmessungModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
		defaultStichtagmessungComponentsModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		defaultGruppeMessungModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
		defaultGruppeMessungComponentsModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		begruendungModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		behaviorSaveAusnahmegenehmigung: BC.utils.BehaviorUtils.behaviors.DISABLED,
		isCheckedGruppe: false,
		isCheckedStichtagmessung: false,
		idStichtagmessungToInclude: null,
		gruppeMessungRadioValue: null,
		stichtagMessungRadioValue: null
	}
});