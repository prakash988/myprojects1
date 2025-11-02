/**
 * Lw planer browse tab controller
 *
 * @author vladislav.kostka
 * @since 07.03.2019
 */
Ext.define('HDSM.view.lwplaner.browse.LwPlanerBrowseTabController', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabController',
	alias: 'controller.hdsmLwPlanerBrowseTabController',

	requires: [
		'HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewOTOModel'
	],

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewOTOModel.metadata;
		/** @type {HDSM.planer.lwplaner.browse.LwPlanerBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.planerListExportPermissionLevel.name, d.planerListExportPermissionLevel);
		this.getViewModel().set('planerManualReportPermission', d.lwPlanerManualReportPermissionLevel);
	}
});