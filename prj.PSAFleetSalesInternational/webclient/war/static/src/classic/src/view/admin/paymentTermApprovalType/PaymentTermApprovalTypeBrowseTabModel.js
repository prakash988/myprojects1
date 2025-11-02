/**
 * Payment Term Approval Type Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 20.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPaymentTermApprovalTypeBrowseTabModel',

	requires: [
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel',
			remoteSort: false,
			sorters: PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata.ranking.name,
			proxy: {
				type: 'memory'
			},
		},

		paymentTermApprovalAuthorizationGroupStore: {
			type: 'bcKeyValueStore',
			url: 'paymentTermApproval/readAvailablePaymentTermApprovalAuthorizationGroupList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: '{paymentTermApprovalAuthorizationGroupStoreParams}'
			},
			tContext: '{tContext}'
		}

	},

	formulas: {
		removeBtnBehavior: {
			bind: {
				tabMode: '{tabMode}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				return (data.tabMode && data.tabMode !== BC.utils.BehaviorUtils.modes.view)
					? Ext.isEmpty(data.selectedRecord)
						? BC.utils.BehaviorUtils.behaviors.DISABLED
						: BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;

			}
		},

		dialogTitle: {
			bind: '{tabMode}',
			get: function (tabMode) {
				return tabMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.dialog.TITLE
					: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.dialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(tabMode);
			}
		},
		paymentTermApprovalAuthorizationGroupStoreParams: {
			bind: {
				excludedPaymentTermApprovalAuthorizationGroupIdList: '{excludedPaymentTermApprovalAuthorizationGroupIdList}'
			},
			get: function (params) {
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
	},

	data: {
		data: null,
		selectedRecord: null,
		dialogRecord: null,
		tabMode: BC.utils.BehaviorUtils.modes.view,
		excludedPaymentTermApprovalAuthorizationGroupIdList: null
	}
});