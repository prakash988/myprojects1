/**
 * PromoteActionVersionBrowseTab ViewModel
 *
 * @author priyanka.khatawate
 * @since 23-09-2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionVersionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionVersionBrowseTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionItemOTOModel'
	],


	stores: {
		promoteActionVersionGridStore: {
			type: 'bcGridStore',
			url: 'promoteAction/readPromoteActionVersionBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.PromoteActionVersionItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		},

		promoteActionTypeGroupNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeGroupNameList.json'
		},

		promoteActionTypeNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'promoteAction/getAvailableFilterPromoteActionTypeNameList.json'
		},

		planningYearListStore: {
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

	data: {
		selectedRecord: null,
		makeRefreshOnTabActivate: false,
		promoteActionVersionExportListPermissionLevel: null,
		gridConfigCode: SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.DEFAULT.name
	}
});