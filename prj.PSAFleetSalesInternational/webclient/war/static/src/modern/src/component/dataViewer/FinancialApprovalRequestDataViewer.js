/**
 * Button Financial Approval Request
 *
 * @author bretislav.kindl
 * @since 25.08.2022
 */
Ext.define('PSAFS.component.dataViewer.FinancialApprovalRequestDataViewer', {
	extend: 'PSAFS.component.button.ButtonTemplate',
	alias: 'widget.psafsFinancialApprovalRequestDataViewer',

	requires: [
		'BC.utils.DateUtils'
	],

	height: 120,
	maxWidth: 500,
	minWidth: 250,
	cls: 'financial-approval-request-data-viewer',
	tpl: new Ext.XTemplate(
		'<span class="request-icon-outer-wrap"><i class="fa fa-comments"></i></span>' +
		'<span class="request-text-wrap">' +
		'<span class="request-date-line">Date: {[this.formatDate(values.date)]}</span>' +
		'<span class="request-user-line">From: {user}</span>' +
		'<span class="request-subject-line">Subject: {subject}</span>' +
		'<span class="request-group-line">To: {group}</span>' +
		'<span class="request-status-line">Type: {status}</span>' +
		'</span>'
	,{
		formatDate: function(value){
			return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
		}
	}),
});