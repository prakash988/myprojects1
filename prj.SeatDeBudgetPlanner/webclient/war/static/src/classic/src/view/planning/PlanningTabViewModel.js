/**
 * Planning Potenzialbasierte TabViewModel
 *
 * @author marek.svoboda
 * @since 13.09.2021
 */
Ext.define('SDBP.view.planning.PlanningTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPlanningTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.common.PlanningYearItemOTOModel',
		'SDBP.modelGen.planning.common.PublishedPlanningSheetItemOTOModel'
	],

	uses: [
		'BC.data.GridStore',
		'SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningSheetItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningSheetVisitHistoryItemOTOModel'
	],

	stores: {
		treepanelStore: {
			type: 'tree',
			root: {
				expanded: true
			},
			rootVisible: false,
			proxy: {
				type: 'memory'
			},
			model: 'SDBP.modelGen.planning.common.PlanningYearItemOTOModel'
		},
		sourcePotentialVolumePlanComboStore: {
			type: 'bcKeyValueStore',
			url: 'planning/getAvailablePotentialVolumePlanningList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					dataSourceType: '{dataSourceType}'
				}
			}
		},
		favouritesStore: {
			type: 'bcGridStore',
			model: 'SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel',
			proxy: { type: 'memory' }
		},
		publishedPlanningStore: {
			type: 'bcGridStore',
			model: 'SDBP.modelGen.planning.common.PublishedPlanningSheetItemOTOModel',
			proxy: { type: 'memory' }
		},
		historyStore: {
			type: 'bcGridStore',
			model: 'SDBP.modelGen.planning.common.PlanningSheetVisitHistoryItemOTOModel',
			proxy: { type: 'memory' }
		},
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.edit ? SDBP.i18n.text.planning.contextMenu.inputUmbenennen.TITLE
					: SDBP.i18n.text.planning.contextMenu.anglegenInput.TITLE;
			}
		},
		contextMenuCreateButtonHidden: {
			bind: {
				contextMenuNodeType: '{contextMenuNodeType}',
				permission: '{planningInputCreationPermissionLevel}'
			},
			get: function (data) {
				if (data && data.permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && (data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT.name || data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT.name)) {
					return false
				}
				return true
			}
		},
		contextMenuEditButtonHidden: {
			bind: {
				contextMenuNodeType: '{contextMenuNodeType}',
				permission: '{planningInputModificationPermissionLevel}'
			},
			get: function (data) {
				if (data && data.permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && (data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT_INPUT.name || data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT_INPUT.name)) {
					return false
				}
				return true
			}
		},
		contextMenuOpenCreatePotentialVolumePlanDialogButtonHidden: {
			bind: {
				contextMenuNodeType: '{contextMenuNodeType}',
				permission: '{potentialVolumePlanCreationPermissionLevel}'
			},
			get: function (data) {
				if (data && data.permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && (data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT_INPUT.name || data.contextMenuNodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT_INPUT.name)) {
					return false
				}
				return true
			}
		},

		treeContextMenuAddFavoritesHidden: {
			bind: {
				bindTo: '{selectedTreeRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PlanningSheetItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata;

				return record == null ||
					record.get(meta.planingItemType.name) !== SDBP.EnumMetadata.planning.PlanningItemType.constants.PLANNING_SHEET.name ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					record.get(meta.favourite.name);
			}
		},

		treeContextMenuRemoveFavoritesHidden: {
			bind: {
				bindTo: '{selectedTreeRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PlanningSheetItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata;

				return record == null ||
					record.get(meta.planingItemType.name) !== SDBP.EnumMetadata.planning.PlanningItemType.constants.PLANNING_SHEET.name ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					!record.get(meta.favourite.name);
			}
		},

		favouritesContextMenuRemoveFavoritesHidden: {
			bind: {
				bindTo: '{selectedFavouriteRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.FavouritePlanningSheetItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel.metadata;

				return record == null || record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name;
			}
		},

		historyContextMenuAddFavoritesHidden: {
			bind: {
				bindTo: '{selectedHistoryRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PlanningSheetVisitHistoryItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PlanningSheetVisitHistoryItemOTOModel.metadata;

				return record == null ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					record.get(meta.favourite.name);
			}
		},


		historyContextMenuRemoveFavoritesHidden: {
			bind: {
				bindTo: '{selectedHistoryRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PlanningSheetVisitHistoryItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PlanningSheetVisitHistoryItemOTOModel.metadata;

				return record == null ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					!record.get(meta.favourite.name);
			}
		},

		publishedPlanningContextMenuAddFavoritesHidden: {
			bind: {
				bindTo: '{selectedPublishedPlanningRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PublishedPlanningSheetItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PublishedPlanningSheetItemOTOModel.metadata;

				return record == null ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					record.get(meta.favourite.name);
			}
		},


		publishedPlanningContextMenuRemoveFavoritesHidden: {
			bind: {
				bindTo: '{selectedPublishedPlanningRecord}',
				deep: true
			},
			/** @param {SDBP.planning.common.PublishedPlanningSheetItemOTO} record */
			get: function (record) {
				const meta = SDBP.modelGen.planning.common.PublishedPlanningSheetItemOTOModel.metadata;

				return record == null ||
					record.get(meta.favouriteFlagTogglingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name ||
					!record.get(meta.favourite.name);
			}
		},

		planningYearCreationButtonBehavior: {
			bind: '{planningYearCreationPermissionLevel}',
			get: function (permissionLevel) {
				return permissionLevel ? BC.utils.BehaviorUtils.behaviors[permissionLevel] : BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		sourcePotentialVolumePlanComboDisabled: {
			bind: '{potentialVolumePlanCreationData.creationType}',
			get: function (creationData) {
				return SDBP.EnumMetadata.planning.volume.potential.PotentialVolumeCreationType.constants.COPY.name !== creationData.creationType;
			}
		},
		onVolumeForecastPlanPublishingButtonBehavior: {
			bind: '{onVolumeForecastPlanPublishingPermissionLevel}',
			get: function (permissionLevel) {
				return permissionLevel ? BC.utils.BehaviorUtils.behaviors[permissionLevel] : BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		onVolumeForecastPlanDataExportButtonBehavior: {
			bind: '{onVolumeForecastPlanDataExportPermissionLevel}',
			get: function (permissionLevel) {
				return permissionLevel ? BC.utils.BehaviorUtils.behaviors[permissionLevel] : BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		}
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		planningTreeConfigurationId: null,
		contextMenuNodeType: null,
		contextMenuNodeId: null,
		inputName: '',
		planningYearCreationPermissionLevel: BC.utils.BehaviorUtils.behaviors.HIDDEN.name,
		newYearAppended: false,
		planningInputCreationPermissionLevel: null,
		planningInputModificationPermissionLevel: null,
		potentialVolumePlanCreationPermissionLevel: null,
		onVolumeForecastPlanPublishingPermissionLevel: null,
		onVolumeForecastPlanDataExportPermissionLevel: null,
		potentialVolumePlanCreationData: {},
		forecastVolumePlanCreationData: {},
		forecastVolumePlanDetailData: {},
		/** @type {SDBP.planning.common.PlanningSheetItemOTO} */
		selectedTreeRecord: null,
		/** @type {SDBP.planning.common.PublishedPlanningSheetItemOTO} */
		selectedPublishedPlanningRecord: null,
		/** @type {SDBP.planning.common.FavouritePlanningSheetItemOTO} */
		selectedFavouriteRecord: null,
		/** @type {SDBP.planning.common.PlanningSheetVisitHistoryItemOTO} */
		selectedHistoryRecord: null
	}
});