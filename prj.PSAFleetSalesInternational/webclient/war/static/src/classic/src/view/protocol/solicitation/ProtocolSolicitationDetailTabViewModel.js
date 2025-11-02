/**
 * Protocol Solicitation Detail Tab View Model
 *
 * @author bretislav.kindl
 * @since 03.03.2023
 */
Ext.define('PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolSolicitationDetailTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolSegmentItemOTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {
		carModelGridStore: {
			type: 'bcGridStore',
			url: 'protocolSolicitation/readProtocolSolicitationCarModelBrowse.json',
			model: 'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel',
			pageSize: 100000,
			proxy: {
				extraParams: {
					protocolSolicitationId: '{protocolSolicitationData.protocolSolicitationId}',
					transactionId: '{protocolSolicitationData.transactionId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					summaryRootProperty: 'data.' + PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelBrowseViewOTOModel.metadata.protocolSolicitationOtherCarModelsItem.name
				}
			},
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onCarModelGridStoreResponseData'
			}
		},

		protocolTypeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocolSolicitation/readAvailableProtocolTypeList.json',
			proxy: {
				extraParams: {
					protocolSolicitationId: '{protocolSolicitationData.protocolSolicitationId}'
				}
			}
		},

		scoringGroupStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocolSolicitation/readAvailableScoringGroupList.json',
			proxy: {
				extraParams: {
					protocolSolicitationId: '{protocolSolicitationData.protocolSolicitationId}'
				}
			}
		},

		scoringGroupStateStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocolSolicitation/readAvailableScoringGroupStateList',
			proxy: {
				extraParams: {
					protocolSolicitationId: '{protocolSolicitationData.protocolSolicitationId}'
				}
			}
		},

		promoCodeStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocolSolicitation/readAvailablePromoCodeList.json',
			proxy: {
				extraParams: {
					protocolSolicitationId: '{protocolSolicitationData.protocolSolicitationId}',
					protocolTypeId: '{selectedProtocolType}',
					scoringGroupId: '{selectedScoringGroup}'
				}
			},
			listeners: {
				beforeload: 'onPromoCodeStoreBeforeLoad'
			}
		},

		carPoolGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolSegmentItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		commentDocumentListStore: {
			type: 'bcKeyValueStore',
			// model: 'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationDocumentOTOModel',
			proxy: {
				type: 'memory'
			},
			// listeners: {
			//     datachanged: 'onFinancialApprovalDocumentStoreErrorMsgStateChange'
			// }
		},
	},

	formulas: {
		removeCommentDocumentListBtnBehavior: {
			bind: {
				mode: '{tabMode}',
				selectedRecord: '{commentDocumentListSelection}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view)
					? BC.utils.BehaviorUtils.behaviors.HIDDEN
					: (data.selectedRecord)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		protocolTypeBehavior: {
			bind: {
				protocolTypeFieldPermissionLevel: '{protocolSolicitationData.protocolTypeFieldPermissionLevel}',
				protocolSolicitationSelectionApplyingPermissionLevel: '{protocolSolicitationData.protocolSolicitationSelectionApplyingPermissionLevel}'
			},
			get: function (data) {
				return (BC.utils.BehaviorUtils.isEnabled(data.protocolTypeFieldPermissionLevel))
					? BC.utils.BehaviorUtils.behaviors[data.protocolSolicitationSelectionApplyingPermissionLevel]
					: BC.utils.BehaviorUtils.behaviors[data.protocolTypeFieldPermissionLevel]
			}
		},

		scoringGroupBehavior: {
			bind: {
				scoringGroupFieldPermissionLevel: '{protocolSolicitationData.scoringGroupFieldPermissionLevel}',
				protocolSolicitationSelectionApplyingPermissionLevel: '{protocolSolicitationData.protocolSolicitationSelectionApplyingPermissionLevel}'
			},
			get: function (data) {
				return (BC.utils.BehaviorUtils.isEnabled(data.scoringGroupFieldPermissionLevel))
					? BC.utils.BehaviorUtils.behaviors[data.protocolSolicitationSelectionApplyingPermissionLevel]
					: BC.utils.BehaviorUtils.behaviors[data.scoringGroupFieldPermissionLevel]
			}
		},

		promoCodeBehavior: {
			bind: {
				mode: '{tabMode}',
				selectedProtocolType: '{selectedProtocolType}',
				selectedScoringGroup: '{selectedScoringGroup}',
				protocolSolicitationSelectionApplyingPermissionLevel: '{protocolSolicitationData.protocolSolicitationSelectionApplyingPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view || (Ext.isEmpty(data.selectedProtocolType) && Ext.isEmpty(data.selectedScoringGroup))) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (!Ext.isEmpty(data.selectedScoringGroup)) {
					const behavior = BC.utils.BehaviorUtils.behaviors[data.selectedScoringGroup.get('promoCodeFieldPermissionLevel')];
					if (behavior.name === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						return BC.utils.BehaviorUtils.behaviors[data.protocolSolicitationSelectionApplyingPermissionLevel];
					}
					return behavior;
				}

				if (!Ext.isEmpty(data.selectedProtocolType)) {
					return BC.utils.BehaviorUtils.behaviors[data.protocolSolicitationSelectionApplyingPermissionLevel];
				}
			}
		},
		protocolInfoBehavior: {
			bind: {
				mode: '{tabMode}',
				protocolId: '{protocolSolicitationData.protocolInfo.protocolId}'
			},
			get: function (data) {
				if (Ext.isEmpty(data.protocolId)) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},

		resetButtonBehavior: {
			bind: {
				mode: '{tabMode}',
				selectedProtocolType: '{selectedProtocolType}',
				selectedScoringGroup: '{selectedScoringGroup}'

			},
			get: function (data) {
				if (!Ext.isEmpty(data.selectedScoringGroup) && data.selectedScoringGroup.scoringGroupFieldPermissionLevel === 'HIDDEN') {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN
				}
				if (data.mode === BC.utils.BehaviorUtils.modes.view || (Ext.isEmpty(data.selectedProtocolType) && Ext.isEmpty(data.selectedScoringGroup))) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}

				if (!Ext.isEmpty(data.selectedScoringGroup)) {
					return BC.utils.BehaviorUtils.behaviors[data.selectedScoringGroup.get('promoCodeFieldPermissionLevel')];
				}

				if (!Ext.isEmpty(data.selectedProtocolType)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},

		carPoolTypeBehavior: {
			bind: {
				permissionLevel: '{protocolSolicitationData.carPoolData.protocolSolicitationCarPoolModificationPermissionLevel}',
			},
			get: function (data) {
				return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
			}
		},

		resetButtonBehavior: {
			bind: {
				permissionLevel: '{protocolSolicitationData.carPoolData.protocolSolicitationCarPoolModificationPermissionLevel}',
			},
			get: function (data) {
				return BC.utils.BehaviorUtils.behaviors[data.permissionLevel];
			}


		},
	},

	data: {
		customerId: null,
		dealerId: null,
		protocolSolicitationId: null,
		tabMode: BC.utils.BehaviorUtils.modes.view,
		protocolSolicitationData: null,
		commentDocumentListSelection: null,
		commentDocumentListNewRecord: null,
		modelDiscountGridConfig: PSAFS.EnumMetadata.grid.ProtocolSolicitationCarModelGridViewType.constants.DEFAULT.name,
		modelDiscountSelectedRecord: null,
		selectedProtocolType: null,
		selectedScoringGroup: null,
		selectedPromoCode: null,

		// private ----------------------------
		resetButtonBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED
	}
});