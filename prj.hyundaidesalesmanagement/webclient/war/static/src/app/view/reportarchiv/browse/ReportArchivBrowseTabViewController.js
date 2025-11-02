/**
 * Report Archive browse tab controller
 *
 * @author vladislav.kostka
 * @since 24. 7. 2019
 */
Ext.define('HDSM.view.reportarchiv.browse.ReportArchivBrowseTabViewController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmReportArchivBrowseTabViewController',

	requires: [
		'BC.utils.ResourceUtils'
	],

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');
		if (store) {
			store.reload();
		}
	},

	downloadDocument: function () {
		const me = this;
		const currentRecord = me.getViewModel().get('currentRecord');
		const idReportArchiv = currentRecord.getId();
		/** @type HDSM.reportarchiv.ReportArchivItemOTO */
		let request = {};
		if (idReportArchiv) {
			request.id = idReportArchiv;
			BC.utils.ResourceUtils.downloadDocument(
				'reportArchiv/readBrowseReportDocument.downmedia',
				request,
				true
			);
		}
		return false;
	}


});