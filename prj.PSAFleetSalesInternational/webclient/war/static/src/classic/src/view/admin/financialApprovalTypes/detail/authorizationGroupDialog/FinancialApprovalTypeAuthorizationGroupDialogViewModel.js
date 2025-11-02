/**
 * Financial Approval Type Authorization Group Dialog View Model
 *
 * @author bretislav.kindl
 * @since 12.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalTypeAuthorizationGroupDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel'
	],

	stores: {
		availableFinancialApprovalGroupList: {
			type: 'bcKeyValueStore',
			url: 'financialApprovalType/readAvailableFinancialApprovalGroupList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					financialApprovalTypeId: '{financialApprovalTypeId}',
					financialApprovalTypeAuthorizationId: '{financialApprovalTypeAuthorizationId}',
					authorizationLevel: '{authorizationLevel}',
					transactionId: '{transactionId}'
				}
			}
		},
		marketRestrictionStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},
		availableMarketRestrictionStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'financialApprovalType/readAvailableMarketList.json',
			autoLoad: false
		},
		availableVolumeMarketRestrictionStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'financialApprovalType/readAvailableMarketList.json',
			proxy: {
				extraParams: '{availableVolumeMarketRestrictionStoreParams}'
			}
		},
		restrictionListStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationRestrictionItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		title: {
			bind: '{authorizationLevel}',
			get: function (authorizationLevel) {
				if (authorizationLevel === PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.INTERNATIONAL.name) {
					return PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogViewModel.TITLE_INTERNATIONAL;
				} else {
					return PSAFS.i18n.text.view.admin.financialApprovalTypes.detail.authorizationGroupDialog.FinancialApprovalTypeAuthorizationGroupDialogViewModel.TITLE_NATIONAL;
				}
			}
		},
		availableVolumeMarketRestrictionStoreParams: {
			bind: {
				excludedMarketIdList: '{excludedMarketIdList}'
			},
			get: function (params) {
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
		editRestrictionDisabled: {
			bind: {
				selectedRestrictionRecord: '{selectedRestrictionRecord}',
				dialogData: '{dialogData}'
			},
			get: function (data) {
				if (data.dialogData && data.dialogData.hasOwnProperty('restrictionFieldPermissionLevel') && !BC.utils.BehaviorUtils.isEnabled(data.dialogData.restrictionFieldPermissionLevel)) {
					return true;
				}
				return !Ext.isObject(data.selectedRestrictionRecord);
			}
		},
		deleteRestrictionDisabled: {
			bind: {
				selectedRestrictionRecord: '{selectedRestrictionRecord}',
				dialogData: '{dialogData}'
			},
			get: function (data) {
				if (data.dialogData && data.dialogData.hasOwnProperty('restrictionFieldPermissionLevel') && !BC.utils.BehaviorUtils.isEnabled(data.dialogData.restrictionFieldPermissionLevel)) {
					return true;
				}
				return !Ext.isObject(data.selectedRestrictionRecord) || data.selectedRestrictionRecord.get('marketId') === null;
			}
		},

		marketRestrictionFieldBehavior: function (get) {
			const dialogData = get('dialogData');

			if (dialogData && dialogData.hasOwnProperty('marketRestrictionFieldPermissionLevel')) {
				if (dialogData.marketRestrictionFieldPermissionLevel !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
			return BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		restrictionFieldBehavior: function (get) {
			const dialogData = get('dialogData');

			if (dialogData && dialogData.hasOwnProperty('restrictionFieldPermissionLevel')) {
				if (dialogData.restrictionFieldPermissionLevel !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
			return BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		isMarketRestrictionListHidden: function (get) {
			const marketRestrictionType = get('dialogData.marketRestrictionType'),
				marketRestrictionFieldPermissionLevel = get('dialogData.marketRestrictionFieldPermissionLevel');

			return (marketRestrictionFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name ||
				BC.utils.RecordUtils.idOf(marketRestrictionType) === PSAFS.EnumMetadata.finance.approval.type.FinancialApprovalTypeAuthorizationMarketRestrictionType.constants.IGNORE.name);
		}
	},

	data: {
		authorizationLevel: null,
		selectedRestrictionRecord: null,
		financialApprovalTypeAuthorizationId: null,
		restrictionDialogData: null,
		excludedMarketIdList: null,
		specialAllRecordFlag: false,
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
	}
});