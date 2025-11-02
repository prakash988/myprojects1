/**
 * Bluelink Aktivierungsrate Portlet ViewModel
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.dashboard.BluelinkAktivierungsratePortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBluelinkAktivierungsratePortletViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.LocalGridStore',
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletBasicInfoOTOModel',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel',
		'HDSM.modelGen.haendler.HaendlerShortInfoOTOModel'
	],

	stores: {
		dOptionSearchPortletStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			url: 'bluelinkaktivierungsrate/readHaendlerList.json',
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

		selectedDateStore: {
			type: 'bcStore',
			proxy: 'memory',
		},

		tableDataStore: {
			type: 'bcLocalGridStore',
			model: 'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel',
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

		hdlComboSearchingTextAreaBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel =
					cOptionValue === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLER.name ?
						data.permission :
						BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		regionBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel = cOptionValue === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.REGION.name ?
					data.permission :
					BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		distrikteBehavior: {
			bind: {
				cOption: '{cOption}',
				permission: '{secondComponentByFirstPermissionLevel}'
			},
			get: (data) => {
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				let permissionLevel = cOptionValue === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.DISTRIKT.name ?
					data.permission :
					BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				return BC.utils.BehaviorUtils.behaviors[permissionLevel];
			}
		},

		cOptionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletBasicInfoOTOModel.metadata.firstComponentPermissionLevel.name
		),

		portletContentBehavior: {
			bind: {
				cOption: '{cOption}',
				dOption: '{dOption}',
				selectedIdHaendler: '{selectedIdHaendler}'
			},
			get: (data) => {
				const dOptionValue = data.dOption && data.dOption.id ? data.dOption.id : data.dOption;
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				const constants = HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants;

				let permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;

				if (cOptionValue === constants.HAENDLERNETZ_GESAMT.name) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				} else if (cOptionValue === constants.HAENDLER.name && data.selectedIdHaendler) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				} else if ((cOptionValue === constants.REGION.name || cOptionValue === constants.DISTRIKT.name) && dOptionValue) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}

				return BC.utils.BehaviorUtils.behaviors[permissionLevel]
			}
		},

		nonDOptionBehavior: {
			bind: {
				cOption: '{cOption}',
				dOption: '{dOption}',
				selectedIdHaendler: '{selectedIdHaendler}'
			},
			get: (data) => {
				const dOptionValue = data.dOption && data.dOption.id ? data.dOption.id : data.dOption;
				const cOptionValue = data.cOption && data.cOption.id ? data.cOption.id : data.cOption;
				const constants = HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants;

				let permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;

				if (cOptionValue === constants.HAENDLERNETZ_GESAMT.name) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				} else if (cOptionValue === constants.HAENDLER.name && data.selectedIdHaendler) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				} else if ((cOptionValue === constants.REGION.name || cOptionValue === constants.DISTRIKT.name) && dOptionValue) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name
				}

				return BC.utils.BehaviorUtils.behaviors[permissionLevel]
			}
		}
	},

	data: {
		cOption: null,
		dOption: null,
		showDelivered: null,
		selectedDate: null,
		defaultValueForFirstComponent: null,
		defaultValueForSecondComponent: null,
		firstComponentPermissionLevel: null,
		secondComponentPermissionLevels: null,
		selectedIdHaendler: null,
		isStoreLoadedForDefault: false,
		autoCompleteComboValue: null
	}
});