/**
 * Financial Approval Email Notification - Dialog - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalEmailNotificationDialogViewModel',

	requires: [
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.MandantKeyValueOTOModel'
	],

	stores: {
		financialApprovalAuthorizationGroupStore: {
			type: 'bcKeyValueStore',
			url: 'admin/financialApproval/emailNotification/readAvailableFinancialApprovalAuthorizationGroupList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		},
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'admin/financialApproval/emailNotification/readAvailableMarketList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		},
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'admin/financialApproval/emailNotification/readAvailableMandantList.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.system.MandantKeyValueOTOModel',
			proxy: {
				extraParams: {
					marketId: '{emailNotificationDetail.market.id}'
				}
			}
		},
		financialApprovalCustomerCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'admin/financialApproval/emailNotification/readAvailableFinancialApprovalCustomerCategoryList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		},
		financialApprovalCarSegmentStore: {
			type: 'bcKeyValueStore',
			url: 'admin/financialApproval/emailNotification/readAvailableFinancialApprovalCarSegmentList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		}
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.TITLE
					: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		},
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		emailNotificationId: null,                             //it is required when the dialogMode is "view" or "edit"

		//private ------------------------------------------------------------------------------------
		emailNotificationDetail: null
	}
});