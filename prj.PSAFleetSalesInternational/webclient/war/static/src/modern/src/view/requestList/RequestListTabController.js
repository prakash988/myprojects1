/**
 * Request Tab Controller
 *
 * @author bretislav.kindl
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.requestList.RequestListTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsRequestListTabController',

	requires: [
		'BC.utils.DateUtils',
		'BC.utils.RequestUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.button.ButtonMandant',
		'PSAFS.i18n',
		'PSAFS.view.request.RequestTab'
	],

	uses: [
		'PSAFS.EnumMetadata'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			me = this,
			v = this.getView();

		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalAuthorizationRequest/readFinancialApprovalAuthorizationRequestList.json',
				tContext: vm.get('tContext'),
				params: {
					filterType: vm.get('filterType'),
				}
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestListOTO} data
					 */
					const data = result.data;

					vm.set('requestCount', data.requestCount);
					let newItems = [];
					data.requestList.forEach((request) => {
						let mainText = request.market.text;
						(data.filterType === PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.CLOSED.name)
							? mainText += ' - ' + request.financialApprovalState.text
							: mainText += ' - ' + request.financialApprovalAuthorizationType.text;


						mainText += ' (' + request.totalCarCount;
						(request.totalCarCount === 1)
							? mainText += PSAFS.i18n.text.view.requestList.RequestListTab.totalCarCount.UNIT
							: mainText += PSAFS.i18n.text.view.requestList.RequestListTab.totalCarCount.UNITS;
						mainText += ')';

						let dateText = BC.utils.DateUtils.formatDate(request.createdAt, 'Y-m-d');
						dateText += ' ';
						dateText += request.financialApprovalAuthorizationCode;

						let buttonData = {
							text: mainText,
							mandantCls: PSAFS.IconClassMap.mandantCode.items[request.mandantCode].iconClass,
							date: dateText
						};
						let newItem = {
							xtype: 'psafsButtonMandant',
							data: buttonData,
							handler: function () {
								me.onOpenRequest(request);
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

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestItemOTO} request
	 */
	onOpenRequest: function (request) {
		PSAFS.component.main.MainBodyBar.openView({
			xtype: 'psafsRequestTab',
			viewModel: {
				data: {
					financialApprovalAuthorizationId: request.financialApprovalAuthorizationId
				}
			}
		});
	}

});