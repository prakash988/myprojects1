/**
 * transport Planning Parameter Detail Dialog ViewModel
 *
 * @author Vivek.gn
 * @since 21-06-2021
 */
Ext.define('SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpTransportPlanningParameterDetailDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterHistoryItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {
		carModelListSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/planning/getAvailableCarModelList.json',
			proxy: {
				extraParams: {
					planningParameterId: '{transportPlanningParameterId}',
					planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT
				}
			}
		},

		carModelListStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},

		transshipPointComboStore: {
			type: 'bcKeyValueStore',
			url: 'admin/planning/getAvailableTransshipPointList.json'
		},

		transportPlanningHistoryGridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readTransportPlanningParameterHistoryList.json',
			model: 'SDBP.modelGen.admin.planning.TransportPlanningParameterHistoryItemOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					transportPlanningParameterId: '{transportPlanningParameterId}'
				}
			}
		},
	},

	formulas: {
		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transportPlanningParameterDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnEdit: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transportPlanningParameterModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnCopy: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.TransportPlanningParameterDetailOTOModel.metadata.transportPlanningParameterCreationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

	data: {
		transportPlanningParameterDetailData: null,
		dialogMode: null,
		transportPlanningParameterId: null,
		transportPlanningParameterDeletionPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		transportPlanningParameterModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		transportPlanningParameterCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		validSinceOrig: undefined,
		validUntilOrig: undefined
	}
});