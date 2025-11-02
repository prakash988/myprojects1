/**
 * CustomerSelectionDetailTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSelectionDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerSelectionMemberItemOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerSelectionMemberBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerSelectionMemberItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerSelectionId: '{customerSelectionId}',
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		addCustomerPersonBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.addMemberPermissionLevel.name
		),
		removeCustomerPersonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.removeMemberPermissionLevel.name
		),
		markForSelectionBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.addMembersPermissionLevel.name
		),
		removeSelectionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.removeMembersPermissionLevel.name
		),
		clearSelectionBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.removeAllMembersPermissionLevel.name
		),

		removeCustomerPersonBtnBehavior: {
			bind: {
				removeCustomerPersonBehavior: '{removeCustomerPersonBehavior}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				return data.removeCustomerPersonBehavior === BC.utils.BehaviorUtils.behaviors.ENABLED ? Ext.isEmpty(data.selectedRecord) ? BC.utils.BehaviorUtils.behaviors.DISABLED:
					BC.utils.BehaviorUtils.behaviors.ENABLED: data.removeCustomerPersonBehavior;
			}
		},

		removeSelectionBtnBehavior: {
			bind: {
				removeSelectionBehavior: '{removeSelectionBehavior}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				return data.removeSelectionBehavior === BC.utils.BehaviorUtils.behaviors.ENABLED ? Ext.isEmpty(data.selectedRecord) ? BC.utils.BehaviorUtils.behaviors.DISABLED:
					BC.utils.BehaviorUtils.behaviors.ENABLED: data.removeSelectionBehavior;
			}
		},
		customerSelectionModificationBehavior: {
			bind: {
				customerSelectionModificationPermissionLevel: '{customerSelectionModificationPermissionLevel}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.customerSelectionModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.customerSelectionModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || !data.selectedRecord) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED
				}

				if (data.customerSelectionModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name && data.selectedRecord) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED
				}
			}
		},
		customerSelectionDeletionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.customerSelectionDeletionPermissionLevel.name
		),
		titleSuffix: {
			bind: '{customerSelectionName}',
			get: function (name) {
				if (name) {
					return name.substring(0, 3);
				}
			}
		}
	},

	data: {
		customerSelectionDetail: null,
		customerSelectionName: null,
		customerSelectionId: null,
		selectedRecord: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		filterDialogMode: BC.utils.BehaviorUtils.modes.view,
		customerPersonsDialogMode: BC.utils.BehaviorUtils.modes.create,
		gridConfig: PSAFS.EnumMetadata.grid.CustomerSelectionMemberGridViewType.constants.DEFAULT.name
	}
});