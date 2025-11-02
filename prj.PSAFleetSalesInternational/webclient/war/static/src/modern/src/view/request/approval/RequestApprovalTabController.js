/**
 * Request Approval Tab Controller
 *
 * @author bretislav.kindl
 * @since 30.08.2022
 */
Ext.define('PSAFS.view.request.approval.RequestApprovalTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsRequestApprovalTabController',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.i18n'
	],

	onRefresh: function () {
	},

	disapproveRequest: function () {
		let me = this;

		BC.Msg.confirm(
			PSAFS.i18n.text.view.request.approval.RequestApprovalTab.confirm.disapproveRequest.TITLE,
			PSAFS.i18n.text.view.request.approval.RequestApprovalTab.confirm.disapproveRequest.QUESTION,
			function (button) {
				if (button === 'yes') {
					me.sendRequestDecision();
				}
			});
	},

	sendRequestDecision: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let rejectFlag = vm.get('rejectFlag'),
			url = rejectFlag
				? 'financialApprovalAuthorizationRequest/rejectFinancialApprovalAuthorizationRequest.json'
				: 'financialApprovalAuthorizationRequest/acceptFinancialApprovalAuthorizationRequest.json';
		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: {
					financialApprovalAuthorizationId: vm.get('requestData.financialApprovalAuthorizationId'),
					comment: vm.get('comment')
				}
			})
			.then(function (result) {
				if (result.success) {
                    if(v.hasListener('scheduleitemsrefresh')){
                        v.fireEvent('scheduleitemsrefresh');
                    }
					PSAFS.component.main.MainBodyBar.removeActualItem(v);
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},

	approveRequest: function () {
		let me = this;

		BC.Msg.confirm(
			PSAFS.i18n.text.view.request.approval.RequestApprovalTab.confirm.approveRequest.TITLE,
			PSAFS.i18n.text.view.request.approval.RequestApprovalTab.confirm.approveRequest.QUESTION,
			function (button) {
				if (button === 'yes') {
					me.sendRequestDecision();
				}
			});
	},

	/**
	 * @param {Object} newActiveItem
	 */
	onTabActivate: function (newActiveItem) {
		newActiveItem.down('bcTextArea').focus();
	}
});