/**
 * Vfw planer browse tab controller
 *
 * @author vladislav.kostka
 * @since 07.03.2019
 */
Ext.define('HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTabController', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabController',
	alias: 'controller.hdsmVfwFilialenPlanerBrowseTabController',

	requires: [
		'HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewOTOModel'
	],

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewOTOModel.metadata;
		/** @type {HDSM.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.planerListExportPermissionLevel.name, d.planerListExportPermissionLevel);
		this.getViewModel().set('planerManualReportPermission', d.vfwFillialenPlanerManualReportPermissionLevel);
	}
});