/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 05.04.2023
 */
Ext.define('PSAFS.view.dashboard.financialApproval.FinancialApprovalPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils'
	],

	onRefresh: function () {

		let view = this.getView(),
			vm = this.getViewModel(),
			params;

		view.setLoading(true);

		params = {
			financialApprovalAuthorizationGroupId: vm.get('financialApprovalAuthorizationGroupId'),
			useDefault: vm.get('useDefault')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/readFinancialApprovalAuthorizationOverview.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {PSAFS.finance.approval.FinancialApprovalOverviewOTO} data */
					const data = result.data;
					if (result.success && data) {
						vm.set('financialApprovalOverviewData', data);
						vm.set('financialApprovalAuthorizationGroupId', BC.utils.RecordUtils.idOf(data.authorizationGroup));
						vm.set('viewFinancialApprovalListPermissionLevel', data.viewFinancialApprovalListPermissionLevel);
						vm.set('useDefault', false);

					}
				}
			).always(view.setLoading.bind(view, false))
			.done();

	},

	linkRenderer: function (value) {
		if (Ext.isDefined(value)) {
			const me = this,
				vm = me.getViewModel(),
				financialApprovalAuthorizationGroupId = vm.get('financialApprovalAuthorizationGroupId'),
				label = Ext.isObject(value) ? value.count : value,
				browseGridConfig = {
					gridConfigCode: value.gridViewType,
					financialApprovalAuthorizationGroupId: financialApprovalAuthorizationGroupId
				};
			if (BC.utils.BehaviorUtils.isEnabled(vm.get('viewFinancialApprovalListPermissionLevel'))) {
				return BC.utils.LinkUtils.generateLink(label, function () {
						PSAFS.MainTabPanel.openFinancialApprovalBrowseTab(browseGridConfig, financialApprovalAuthorizationGroupId);
					}, label
				);
			} else {
				return label;
			}
		} else {
			return 0;
		}
	},

	onPortletButtonClick: function () {
		PSAFS.MainTabPanel.openFinancialApprovalBrowseTab();
	},

	onAuthorizationGroupSelect: function (cmp, value) {
		if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
			const me = this,
				vm = me.getViewModel();
			vm.set('financialApprovalAuthorizationGroupId', BC.utils.RecordUtils.idOf(value));
			me.onRefresh();
		}
	}

});