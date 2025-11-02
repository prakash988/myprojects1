/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 05.04.2023
 */
Ext.define('PSAFS.view.dashboard.financialApproval.FinancialApprovalPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalPortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		authorizationGroupStore: {
			type: 'bcKeyValueStore',
			url: 'finance/readFinancialApprovalAuthorizationGroups.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					query: null
				}
			}
		}
	},

	data: {
		financialApprovalOverviewData: null,
		viewFinancialApprovalListPermissionLevel: 'HIDDEN',
		financialApprovalAuthorizationGroupId: null,
		useDefault: true
	}
});