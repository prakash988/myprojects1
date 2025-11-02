/**
 * view model for MeineFzgPortlet
 *
 * @author solan
 * @since 30-Oct-19
 */

Ext.define('HDSM.view.dashboard.KundenauftragsbankPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmKundenauftragsbankPortletViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'BC.EnumMetadata',
		'Ext.data.proxy.Memory',
		'HDSM.i18n',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.haendler.HaendlerShortInfoOTOModel',
		'HDSM.modelGen.meinefzg.MeineFzgPortletBasicInfoOTOModel'
	],

	stores: {
		dOptionSearchPortletStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			url: 'meineFzg/readHaendlerList.json',
			proxy: {
				extraParams: {
					cOption: '{cOption}'
				}
			},
			listeners: {
				load: 'onLoadStore'
			},
			model: 'HDSM.modelGen.haendler.HaendlerShortInfoOTOModel'
		},
		dOptionPortletStore: {
			type: 'bcStore',
			proxy: 'memory'
		},
		cOptionPortletStore: {
			type: 'bcStore',
			proxy: 'memory'
		},
	},

	formulas: {

		secondComponentByFirstPermissionLevel: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentPermissionLevels}'
			},
			get: (data) => {
				let permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				if (data.permission && data.permission.length > 0) {
					// get permission according to selected cOption
					const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
					const permissions = data.permission.filter(item => item.id && item.id.id === cOptionValue);
					permissionLevel = permissions && permissions.length > 0 && permissions[0].text ?
						permissions[0].text :
						permissionLevel;
				}
				return permissionLevel;
			}
		},

		meineFzgSearchingTextAreaBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel =
					cOptionValue === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER.name ||
					cOptionValue === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER_GRUPPE.name ?
						data.permission :
						BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		meineFzgSearchingTextAreaEmptyTextFormula: {
			bind: '{cOption}',
			get: (option) => {
				const cOptionValue = option && option.id ? option.id : option;
				let value = HDSM.i18n.text.NACH_HDL_NR__NAME_ODER_ORT_SUCHEN;
				if (cOptionValue === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER_GRUPPE.name) {
					value = HDSM.i18n.text.NACH_HEANDLERGRUPPE_SUCHEN;
				}
				return value;
			}
		},

		meineFzgRegionBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel = cOptionValue === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.REGION.name ?
					data.permission :
					BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		meineFzgDistrikteBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel = cOptionValue === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.DISTRIKT.name ?
					data.permission :
					BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		cOptionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.meinefzg.MeineFzgPortletBasicInfoOTOModel.metadata.firstComponentPermissionLevel.name
		)
	},

	data: {
		cOption: null,
		dOption: null,
		defaultValueForFirstComponent: null,
		defaultValueForSecondComponent: null,
		firstComponentPermissionLevel: null,
		secondComponentPermissionLevels: null,
		meineFzgData: [],
		selectedIdHaendler: null,
		isStoreLoadedForDefault: false,
		autoCompleteComboValue: null
	}
});
