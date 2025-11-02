/**
 * Bluelink FahrzeugeTab Tab Controller
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmBluelinkFahrzeugeTabController',

	requires: [
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel'
	],

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('bluelinkFahrzeugeGridStore');
		if (store) {
			store.reload();
		}
	},

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel.metadata;
		/** @type {HDSM.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.bluelinkAktivierungsrateFahrzeugeListExportPermissionLevel.name, d.bluelinkAktivierungsrateFahrzeugeListExportPermissionLevel);
	}
});