/**
 * Stock Planning Parameter Sub Tab ViewModel
 *
 * @author Vivek.gn
 * @since 19-05-2021
 */
Ext.define('SDBP.view.admin.parameter.stock.StockPlanningParameterSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpStockPlanningParameterSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.admin.planning.StockPlanningParameterItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readStockPlanningParameterBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.planning.StockPlanningParameterItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		getAvailableCustomerCategoryCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'admin/planning/getAvailableFilterCustomerCategoryCodeList.json',
			proxy: {
				extraParams: {
					planningParameterId: '{dialogDetailRecord.stockPlanningParameterId}',
					planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK
				}
			}
		},

		getAvailableCarModelCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'admin/planning/getAvailableFilterCarModelCodeList.json'
		}
	},

	data: {
		selectedRecord: null,
		gridConfig: SDBP.EnumMetadata.grid.StockPlanningParameterGridViewType.constants.DEFAULT.name
	}
});