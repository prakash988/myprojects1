/**
 * Fbc-Vfw planer browse tab controller
 *
 * @author jakub.moravec
 * @since 19.10.2021
 */
Ext.define('HDSM.view.fbcvfwplaner.browse.FbcVfwPlanerBrowseTabController', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabController',
	alias: 'controller.hdsmFbcVfwPlanerBrowseTabController',

	requires: [
		'HDSM.modelGen.planer.fbcvfwplaner.browse.FbcVfwPlanerBrowseViewOTOModel'
	],

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.planer.fbcvfwplaner.browse.FbcVfwPlanerBrowseViewOTOModel.metadata;
		/** @type {HDSM.planer.fbcvfwplaner.browse.FbcVfwPlanerBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.planerListExportPermissionLevel.name, d.planerListExportPermissionLevel);
		this.getViewModel().set('planerManualReportPermission', d.fbcPlanerManualReportPermissionLevel);
	}
});