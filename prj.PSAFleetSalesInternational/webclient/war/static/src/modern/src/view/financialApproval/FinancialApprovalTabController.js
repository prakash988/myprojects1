/**
 * Financial Approval Tab Controller
 *
 * @author bretislav.kindl
 * @since 09.08.2022
 */
Ext.define('PSAFS.view.financialApproval.FinancialApprovalTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalTabController',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.component.button.ButtonRequest',
		'PSAFS.view.requestList.RequestListTab'
	],

	uses: [
		'PSAFS.utils.FinancialApprovalUtils'
	],

	onRefresh: function () {
		var me = this,
			v = this.getView();

		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalAuthorizationRequest/readFinancialApprovalAuthorizationRequestSummaryList.json'
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestSummaryListOTO} data
					 */
					const data = result.data;
					const cRequestFilterType = PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants;

					let newItems = [];

					data.summaryList.forEach((summary) => {
						let buttonData = {
							requestCount: summary.requestCount,
							text: PSAFS.utils.FinancialApprovalUtils.getRequestFilterTypeName(summary.filterType)
						};
						switch (summary.filterType) {
							case cRequestFilterType.PENDING.name:
								buttonData.bg_color = '#ff0000';
								break;
							case cRequestFilterType.OPEN.name:
								buttonData.bg_color = '#fed706';
								break;
							case cRequestFilterType.CLOSED.name:
								buttonData.bg_color = '#cccccc';
								break;
						}

						let newItem = {
							xtype: 'psafsButtonRequest',
							data: buttonData,
							handler: function () {
								me.onOpenSummary(summary.filterType);
							}
						};
						newItems.push(newItem);
					})
					v.removeAll();
					v.add(newItems);
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},

	onOpenSummary: function (filterType) {
		PSAFS.component.main.MainBodyBar.openView({
			xtype: 'psafsRequestListTab',
			viewModel: {
				data: {
					filterType: filterType
				}
			}
		});
	}
});