/**
 * Report-Archiv portlet view model
 *
 * @author solan
 * @since 24-Jul-19
 */

Ext.define('HDSM.view.dashboard.ReportArchivPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmReportArchivPortletViewModel',

	requires: [
		'BC.data.Store',
		'Ext.data.proxy.Memory',
		'HDSM.modelGen.reportarchiv.ReportArchivPortletItemOTOModel'
	],

	stores: {
		reportArchiveGridStore: {
			type: 'bcStore',
			model: 'HDSM.modelGen.reportarchiv.ReportArchivPortletItemOTOModel',
			proxy:  'memory'
		}
	},

	formulas: {
		benutzerReportArchiveRecht: function (get) {
			return BC.Benutzer.rights.BCnReportArchivRecht;
		},
	},

	data: {}
});