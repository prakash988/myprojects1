/**
 * Financial Approval Authorization Rule Dialog - ViewModel
 *
 * @author petr.darbujan
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalAuthorizationRuleDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n'
	],

	uses: [
		'BC.i18n'
	],

	stores: {
		customerCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'financialApproval/readAvailableFinancialApprovalCustomerCategoryList.json',
			tContext: '{tContext}'
		},

		marketStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},
		searchMarketStore: {
			type: 'bcKeyValueStore',
			url: 'financialApproval/readAvailableMarketList.json',
			tContext: '{tContext}'
		},

		supportedOperatorListStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		}
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.create
					? PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.TITLE + ' - ' + BC.i18n.text.common.common.create.TITLE
					: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.TITLE
			}
		},

		commonFieldsModeBehavior: {
			bind: '{authorizationRuleDetail}',
			get: function (authorizationRuleDetail) {
				return (authorizationRuleDetail)
					? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		}
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		authorizationRuleId: null,     //it is required when the dialogMode is "view" or "edit"

		//private ------------------------------------------------------------------------------------
		/** @type{PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTO | null} */
		authorizationRuleDetail: null,
		isAuthorizationRuleDetailLoaded: false
	}
});