/**
 * CarModelSetDetailTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelSetDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelSetDetailOTOModel',
		'PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel',
			proxy: {
				type: 'memory',
				enablePaging: true
			},
			remoteSort: false,
			remoteFilter: true,
			listeners: {
				datachanged: 'carModelSetStoreDatachanged'
			},
			/** Override for onFilterEndUpdate to enable remoteFilter together with paging functionality */
			onFilterEndUpdate: function() {
				var me = this,
					suppressNext = me.suppressNextFilter,
					filters = me.getFilters(false);

				if (me.destroying || me.destroyed) {
					return;
				}

				// Filtering changes the items reference of the collection, and that array
				// object if directly referenced by Ranges. The ranges have to refresh themselves
				// upon add.
				if (me.activeRanges) {
					me.syncActiveRanges();
				}

				// If the collection is not instantiated yet, it's because we are constructing.
				if (!filters) {
					return;
				}

				if (me.getRemoteFilter()) {
					//<debug>
					// me.getFilters().each(function(filter) {
					// 	if (filter.getInitialConfig().filterFn) {
					// 		Ext.raise('Unable to use a filtering function in conjunction with ' +
					// 			'remote filtering.');
					// 	}
					// });
					//</debug>
					me.currentPage = 1;

					if (!suppressNext) {
						me.load();
					}
				}
				else if (!suppressNext) {
					me.fireEvent('datachanged', me);
					me.fireEvent('refresh', me);
				}

				if (me.trackStateChanges) {
					// We just mutated the filter collection so let's save stateful filters
					// from this point forward.
					me.saveStatefulFilters = true;
				}

				// This is not affected by suppressEvent.
				me.fireEvent('filterchange', me, me.getFilters().getRange());
				me.callObservers('Filter');
			},
		},
		yearComboStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableYearList.json'
		},
		carModelStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelList.json',
			proxy: {
				extraParams: {
					marketId: '{marketId}',
					mandantId: '{mandantId}',
					carModelSetId: '{carModelSetId}',
					excludedCarModelIdList: '{carModelIdList}',
					year: '{carModelSetDetailData.year}',
					mandantContext: '{mandantContext}'
				}
			}
		},

		marketStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableMarketListForNewCarModelSet.json',
			tContext: '{tContext}'
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableMandantListForNewCarModelSet.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{marketId}'
				}
			}
		}
	},

	formulas: {
		isViewMode: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view;
			}
		},
		gridBtnCreateAndEditBehavior: {
			bind: {
				isPositionChangeMode: '{isPositionChangeMode}',
				selectedYear: '{selectedYear}',
				marketId: '{marketId}',
				mandantId: '{mandantId}',
				carModelAddingPermissionLevel: '{carModelAddingPermissionLevel}'
			},
			get: function (data) {
				if (data.isPositionChangeMode) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
				}
				if (!data.marketId || !data.mandantId || !data.selectedYear) {
					return BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.HIDDEN, BC.utils.BehaviorUtils.behaviors.DISABLED, BC.utils.BehaviorUtils.behaviors.DISABLED);
				}

				return BC.utils.BehaviorUtils.createModeBehavior(
					BC.utils.BehaviorUtils.behaviors.HIDDEN,
					data.carModelAddingPermissionLevel,
					data.carModelAddingPermissionLevel
				);
			}
		},
		gridBtnAddBehavior: {
			bind: {
				isPositionChangeMode: '{isPositionChangeMode}',
				selectedYear: '{selectedYear}',
				marketId: '{marketId}',
				mandantId: '{mandantId}',
				carModelAddingPermissionLevel: '{carModelAddingPermissionLevel}'
			},
			get: function (data) {
				if (!data.marketId || !data.mandantId || !data.selectedYear) {
					return BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.HIDDEN, BC.utils.BehaviorUtils.behaviors.DISABLED, BC.utils.BehaviorUtils.behaviors.DISABLED);
				}

				return BC.utils.BehaviorUtils.createModeBehavior(
					BC.utils.BehaviorUtils.behaviors.HIDDEN,
					data.carModelAddingPermissionLevel,
					data.carModelAddingPermissionLevel
				);
			}
		},
		gridBtnRemoveBehavior: {
			get: function (get) {
				const isPositionChangeMode = get('isPositionChangeMode'),
					selectedYear = get('selectedYear'),
					marketId = get('marketId'),
					mandantId = get('mandantId'),
					selectedRecord = get('selectedRecord');
				if (!marketId || !mandantId || !selectedYear) {
					return BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.HIDDEN, BC.utils.BehaviorUtils.behaviors.DISABLED, BC.utils.BehaviorUtils.behaviors.DISABLED);
				}
				if (Ext.isEmpty(selectedRecord)) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
				}

				return BC.utils.BehaviorUtils.createModeBehavior(
					BC.utils.BehaviorUtils.behaviors.HIDDEN,
					selectedRecord.get(PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel.metadata.carModelRemovingPermissionLevel.name),
					selectedRecord.get(PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel.metadata.carModelRemovingPermissionLevel.name)
				);

			}
		},
		isEditMode: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.edit;
			}
		},
		tabTitle: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.create ? PSAFS.i18n.text.admin.model.detail.title.MODEL_SET + '-' + BC.i18n.text.common.btn.neu.LABEL :
					PSAFS.i18n.text.admin.model.detail.title.MODEL_SET
			}
		},
		isValidateResultHidden: {
			get: function (get) {
				var tabMode = get('tabMode'),
					isCarModelSetChanged = get('isCarModelSetChanged');

				return tabMode === BC.utils.BehaviorUtils.modes.view || isCarModelSetChanged;
			}
		},
		carModelSetModificationBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		carModelSetDeletionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		carModelSetCopyBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetCopyingPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		marketFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.marketFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		mandantFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.mandantFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		carModelSetNameFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetNameFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		descriptionFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.descriptionFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		yearFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.yearFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		activeFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.activeFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		carModelAddingModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelAddingPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		)
	},

	data: {
		tabMode: null,
		iconCls: 'fa-thumbs-up icon-blue',
		carModelSetId: null,
		selectedRecord: null,
		carModelIdList: null,
		validateLink: null,
		selectedYear: null,
		selectedCarModel: null,
		isCarModelSetChanged: false,
		carModelSetDetailData: null,
		isPositionChangeMode: null,
		marketId: null,
		mandantId: null,
		mandantSelection: null,
		mandantFieldPermissionLevel: null,
		marketFieldPermissionLevel: null
	}
});
