/**
 * PromoteActionBrowseViewModel
 *
 * @author vivek.gn
 * @since 7/31/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'promoteAction/readPromoteActionBrowse.json',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			model: 'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel',
			proxy: {
				extraParams: {
					publishedSince: '{publishedSince}',
					publishedUntil: '{publishedUntil}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		getAvailableFilterPromoteActionTypeNameListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeNameList.json'
		},

		getAvailableFilterPromoteActionTypeGroupNameListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeGroupNameList.json'
		},

		planningYearFilterStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPlanningYearList.json'
		},

		getAvailableFilterCarModelCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'promoteAction/getAvailableFilterCarModelCodeList.json'
		},

		getAvailableFilterCustomerCategoryCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'promoteAction/getAvailableFilterCustomerCategoryCodeList.json'
		}
	},

	formulas: {
		createPromoteActionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel.metadata.promoteActionCreationPermissionLevel.name
		),

		promoteActionCopyingPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionBrowseViewOTOModel.metadata.promoteActionCopyingPermissionLevel.name
		),

		copyPromoteActionBehavior: {
			bind: {
				selectedRecord: '{selectedRecord}',
				promoteActionCopyingPermission: '{promoteActionCopyingPermission}'
			},
			get: function (val) {
				if (val.selectedRecord) {
					if (val.promoteActionCopyingPermission.name === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						return BC.utils.BehaviorUtils.behaviors.ENABLED;
					} else {
						return val.promoteActionCopyingPermission;
					}
				} else {
					if (val.promoteActionCopyingPermission.name === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						return BC.utils.BehaviorUtils.behaviors.DISABLED;
					} else {
						return val.promoteActionCopyingPermission
					}
				}
			}
		}
	},

	data: {
		gridConfig: SDBP.EnumMetadata.grid.PromoteActionGridViewType.constants.DEFAULT.name,
		publishedSince: null,
		publishedUntil: null,
		//---------------------------------------------------------------------------------------------
		selectedRecord: null,
		makeRefreshOnTabActivate: false,
		promoteActionCopyingPermissionLevel: null
	}
});