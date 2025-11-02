/**
 * Stock Planning Detail Dialog ViewModel
 *
 * @author petr.darbujan
 * @since 14.10.2021
 */
Ext.define('SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpStockPlanningDetailDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.admin.planning.StockPlanningParameterHistoryItemOTOModel',
		'SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel'
	],

	stores: {
		stockModelHistoryGridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readStockPlanningParameterHistory.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.planning.StockPlanningParameterHistoryItemOTOModel',
			proxy: {
				extraParams: {
					stockPlanningParameterId: '{dialogDetailRecord.stockPlanningParameterId}'
				}
			}
		},

		carListSearchStore: {
			type: 'bcKeyValueStore',
			url: 'admin/planning/getAvailableCarModelList.json',
			model: 'BC.model.KeyValueModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					planningParameterId: '{dialogDetailRecord.stockPlanningParameterId}',
					planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK.name
				}
			}
		},

		carListStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},

		customerCategorySearchStore: {
			type: 'tree',
			proxy: {
				type: 'memory',
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel.metadata.customerCategoryId.name
				},
				{ name: 'checked', defaultValue: false }]
		},

		customerCategoryStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' }
		}
	},

	data: {
		stockPlanningParameterId: null,
		dialogDetailRecord: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		validSinceOrig: undefined,
		validUntilOrig: undefined
	}
});