/**
 * Financial Approval Base Data Sub Tab View Model
 *
 * @author bretislav.kindl
 * @since 21.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalBaseDataSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.TreeStore',
		'BC.data.TreeStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.finance.approval.base.AvailableFinancialApprovalCarSegmentOTOModel',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalDocumentOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel'
	],

	stores: {
		financialApprovalDocumentStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.finance.approval.base.FinancialApprovalDocumentOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableMandantList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				}
			}
		},

		responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableResponsibleUserList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}',
					isConfidential: '{isConfidential}'
				}
			}
		},

		financialApprovalCustomerCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableFinancialApprovalCustomerCategoryList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				}
			}
		},

		financialApprovalSalesTypeStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableFinancialApprovalSalesTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				}
			}
		},

		protocolFinancingTypeStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableProtocolFinancingTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				}
			}
		},

		availableFinancialApprovalCarSegmentTreeStore: {
			type: 'bcTreeStore',
			url: 'finance/readAvailableFinancialApprovalCarSegmentList2.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				},
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: PSAFS.modelGen.finance.approval.base.AvailableFinancialApprovalCarSegmentOTOModel.metadata.itemIdentifier.name
				},
				{ name: 'checked', defaultValue: false }]

		},


		financialApprovalCarSegmentStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},

		financialApprovalBuybackTypeStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readAvailableFinancialApprovalBuybackTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					protocolRequestId: '{protocolRequestId}',
					profitabilityStudyId: '{profitabilityStudyId}',
					financialApprovalId: '{financialApprovalId}'
				}
			}
		},

		financialApprovalDocumentTypeStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readFinancialApprovalDocumentTypeList.json',
			tContext: '{tContext}',
		}
	},

	formulas: {
		removeDocumentGridBtnBehavior: {
			bind: {
				mode: '{tabMode}',
				selectedRecord: '{financialApprovalDocumentSelection}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view)
					? BC.utils.BehaviorUtils.behaviors.HIDDEN
					: (data.selectedRecord && BC.utils.BehaviorUtils.isEnabled(data.selectedRecord.get(PSAFS.modelGen.finance.approval.base.FinancialApprovalDocumentOTOModel.metadata.modificationPermissionLevel.name)))
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		financialApprovalDocumentStoreMsgHidden: {
			get: function (get) {
				const isStoreEmpty = get('financialApprovalDocumentStoreEmpty'),
					mode = get('tabMode');
				if (mode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				return !isStoreEmpty;
			}
		},

		availableFinancialApprovalCarSegmentStoreExtraParams: {
			bind: {
				customerId: '{customerId}',
				profitabilityStudyId: '{profitabilityStudyId}',
				financialApprovalId: '{financialApprovalId}'
			},
			get: function (data) {
				return data == null ? null : data
			}
		},

		financialApprovalPropertiesFieldsetBehavior: {
			bind: '{financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalPropertiesFieldPermissionLevel.name + '}',
			get: function (value) {
				return (!value || value === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
					? BC.utils.BehaviorUtils.behaviors.HIDDEN
					: BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},

		profitabilityStudyDocumentSpinnerBehavior: {
			get: function (get) {
				const isStoreEmpty = get('profitabilityStudyDocument'),
					mode = get('tabMode');
				if (mode !== BC.utils.BehaviorUtils.modes.create) {
					return true;
				}
				return (get('financialApprovalBaseDataSubTabRecord.delayedProfitabilityStudyDocumentWarning') && Ext.isEmpty(get('profitabilityStudyDocument')))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
	},

	data: {
		financialApprovalBaseDataSubTabRecord: null,
		financialApprovalDocumentSelection: null,
		financialApprovalNewDocumentRecord: null,
		financialApprovalDocumentStoreEmpty: true,

		profitabilityStudyDocument: null,

		// copy previous FAW
		sourceFinancialApprovalId : null,
		copySourceFinancialApprovalDocuments: null
	}
});