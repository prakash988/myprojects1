/**
 * PenetrationsRate FahrzeugeTab Tab Controller
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.penetrationsrate.PenetrationsRateFahrzeugeTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPenetrationsRateFahrzeugeTabController',

	requires: [

	],

	uses: [
		'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel'
	],

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('penetrationsRateFahrzeugeGridStore');
		if (store) {
			store.reload();
		}
	},

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel.metadata;
		/** @type {HDSM.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.penetrationsRateFahrzeugeListExportPermissionLevel.name, d.penetrationsRateFahrzeugeListExportPermissionLevel);
	}
});