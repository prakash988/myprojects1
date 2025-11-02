/**
 * Mass Operation Detail Tab ViewModel
 *
 * @author ilja.meleskevic
 * @since 06/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.MassOperationDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMassOperationDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readProtocolModificationDescriptorBrowseView.json',
			model: 'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					protocolMassOperationId: '{protocolMassOperationId}',
					transactionId: '{transactionId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
		},

		availableProtocolMassModificationLeaserListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'massOperation/readAvailableProtocolMassModificationLeaserList.json',
			autoLoad: false,
			proxy: {
				extraParams: {
					protocolMassOperationId: '{protocolMassOperationId}',
				}
			}
		}
	},
	formulas: {
		transactionSelectionExtraParams: {
			bind: {
				protocolMassModificationDetailData: '{protocolMassModificationDetailData}',
			},

			get: function (value) {
				if (value && value.hasOwnProperty('protocolMassModificationDetailData')) {
					const protocolMassOperationId = value.protocolMassModificationDetailData ? value.protocolMassModificationDetailData.protocolMassOperationId : undefined;
					return {
						protocolMassOperationId: protocolMassOperationId
					}
				} else {
					return '';
				}
			}
		},

		removeSelectedProtocolsBtnBehavior: {
			bind: {
				permissionLevel: '{actionPermissions.protocolModificationDescriptorsDeletionPermissionLevel}',
				transactionId: '{transactionId}'
			},
			get: function (data) {
				if (BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					return data.transactionId
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors[data.permissionLevel || 'HIDDEN'];
				}
			},
		},

		recalculateBtnBehavior: {
			bind: '{isImportantFieldChanged}',
			get: (isImportantFieldChanged) => {
				return isImportantFieldChanged
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		toolbarSeparator1Hidden: {
			bind: {
				permissionLevel: '{actionPermissions.protocolModificationDescriptorsCreationPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		toolbarSeparator2Hidden: {
			bind: {
				permissionLevel: '{actionPermissions.protocolModificationDescriptorSelectionModificationPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		toolbarSeparator3Hidden: {
			bind: {
				permissionLevel1: '{actionPermissions.protocolMassModificationCarModelListViewingPermissionLevel}',
				permissionLevel2: '{actionPermissions.protocolMassModificationInternalCommentViewingPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel1 === BC.utils.BehaviorUtils.behaviors.HIDDEN.name && data.permissionLevel2 === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		toolbarSeparator4Hidden: {
			bind: {
				permissionLevel: '{actionPermissions.protocolMassOperationAsReadyForExecutionMarkingPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		toolbarSeparator5Hidden: {
			bind: {
				permissionLevel1: '{actionPermissions.protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel}',
				permissionLevel2: '{actionPermissions.protocolMassOperationExecutionPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel1 === BC.utils.BehaviorUtils.behaviors.HIDDEN.name && data.permissionLevel2 === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		toolbarSeparator6Hidden: {
			bind: {
				permissionLevel: '{actionPermissions.scheduledProtocolMassOperationExecutionCancelingPermissionLevel}'
			},
			get: function (data) {
				return data.permissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		}

	},

	data: {
		selectedRecord: null,
		protocolMassModificationDetailData: null,
		processInfo: null,
		transactionId: null,
		headerMode: null,
		isFirstRender: true,
		isImportantFieldChanged: false
	}
});