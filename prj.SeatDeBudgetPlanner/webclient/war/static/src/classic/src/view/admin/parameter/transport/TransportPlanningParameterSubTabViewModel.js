/**
 * transport PlanningParameter SubTab ViewModel
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpTransportPlanningParameterSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'SDBP.EnumMetadata'
	],

	uses: [
		'BC.EnumMetadata',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readTransportPlanningParameterBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.planning.TransportPlanningParameterItemOTOModel',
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

		carModelCodesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/planning/getAvailableCarModelList.json',
			addEmptyValue: true,
			proxy: {
				extraParams: {
					planningParameterId: '{transportPlanningParameterId}',
					planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT
				}
			}
		},

		transshipPointNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/planning/getAvailableFilterTransshipPointNameList.json',
			addEmptyValue: true
		}
	},


	data: {
		selectedRecord: null,
		gridConfigCode: SDBP.EnumMetadata.grid.TransportPlanningParameterGridViewType.constants.DEFAULT.name,
		transportPlanningParameterCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		transportPlanningParameterListExportPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name

	}
});