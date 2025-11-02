/**
 * Request Approval Tab Model
 *
 * @author bretislav.kindl
 * @since 30.08.2022
 */
Ext.define('PSAFS.view.request.approval.RequestApprovalTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsRequestApprovalTabModel',

	requires: [
		'PSAFS.i18n'
	],

	stores: {},

	formulas: {
		title: {
			bind: {
				rejectFlag: '{rejectFlag}'
			},
			get: function (data) {

				return (data.rejectFlag)
					? PSAFS.i18n.text.view.request.approval.RequestApprovalTab.TITLE_REJECT
					: PSAFS.i18n.text.view.request.approval.RequestApprovalTab.TITLE_APPROVE
			}
		},
		commentHeader: {
			bind: {
				requestData: '{requestData}',
				rejectFlag: '{rejectFlag}'
			},
			get: function (data) {
				let output = (data.rejectFlag)
					? PSAFS.i18n.text.view.request.approval.RequestApprovalTab.LABEL_REJECT
					: PSAFS.i18n.text.view.request.approval.RequestApprovalTab.LABEL_APPROVE;

				if (data.requestData && data.requestData.hasOwnProperty('authorizationCode')) {
					output += ': ';
					output += '<h2>' + data.requestData.authorizationCode + '</h2>';
				}
				return output;
			}
		},
	},

	data: {
		requestData: null,
		rejectFlag: false,
		comment: ''
	}
});