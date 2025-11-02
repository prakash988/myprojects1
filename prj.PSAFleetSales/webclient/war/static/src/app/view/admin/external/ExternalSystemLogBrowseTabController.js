/**
 * ExternalSystemLogBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 16-02-2018
 */
Ext.define('PSAFS.view.admin.external.ExternalSystemLogBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsExternalSystemLogBrowseTabController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {PSAFS.extsys.ExternalSystemLogBrowseViewOTO} data
	 */
	onGridResponse: function (store, data) {
		this.getViewModel().set(
			PSAFS.modelGen.extsys.ExternalSystemLogBrowseViewOTOModel.metadata.externalSystemLogListExportPermissionLevel.name,
			data.externalSystemLogListExportPermissionLevel
		);
	},

	downloadColumnRenderer: function (value, metaData, record) {
		var me = this,
			/** @type {PSAFS.resource.DataDocumentItemOTO} data */
			data = record.getData(),
			icon = '<i class="fa fa-download columnIcon"></i>';

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';
			return '';
		}
		else {
			return BC.utils.LinkUtils.generateLink(icon, function () {
				BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", {
					docId: data.documentId
				}, true, null, { mandantContext: me.getViewModel().get('mandantContext') });
			}, null, true);
		}
	}
});