/**
 * Vfw planer browse tab controller
 *
 * @author vladislav.kostka
 * @since 07.03.2019
 */
Ext.define('HDSM.view.vfwplaner.browse.VfwPlanerBrowseTabController', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabController',
	alias: 'controller.hdsmVfwPlanerBrowseTabController',

	requires: [
		'HDSM.modelGen.planer.vfwplaner.browse.VfwPlanerBrowseViewOTOModel'
	],

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.planer.vfwplaner.browse.VfwPlanerBrowseViewOTOModel.metadata;
		/** @type {HDSM.planer.vfwplaner.browse.VfwPlanerBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.planerListExportPermissionLevel.name, d.planerListExportPermissionLevel);
		this.getViewModel().set('planerManualReportPermission', d.vfwPlanerManualReportPermissionLevel);
	}
});