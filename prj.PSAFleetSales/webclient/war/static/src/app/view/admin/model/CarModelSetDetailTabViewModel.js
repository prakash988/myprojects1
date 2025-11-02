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
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.model.admin.CarModelSetMemberItemModel',
		'PSAFS.modelGen.admin.CarModelSetDetailOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.model.admin.CarModelSetMemberItemModel',
			proxy: {
				type: 'memory',
				enablePaging: true,
				reader: {
					totalProperty: BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			remoteSort: false,
			listeners: {
				datachanged: 'carModelSetStoreDatachanged'
			}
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
					excludedCarModelIdList: '{carModelIdList}',
					year: '{carModelSetDetailData.year}',
					mandantContext: '{mandantContext}'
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
		gridBtnBehavior: {
			bind: {
				tabMode: '{tabMode}',
				isPositionChangeMode: '{isPositionChangeMode}'
			},
			get: function (data) {
				if (data.tabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				}

				if (data.isPositionChangeMode) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
				}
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
				return mode === BC.utils.BehaviorUtils.modes.create ? PSAFS.i18n.text.admin.model.detail.title.MODEL_SET + '-' + BC.i18n.text.common.btn.neu.LABEL:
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
		templateGenerationBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetConditionTemplateGenerationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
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
		isPositionChangeMode: null
	}
});
