/**
 * Meine Fzg browse tab controller
 *
 * @author Ladislav Solana
 * @since 05-Dec-19
 */

Ext.define('HDSM.view.meinefzg.browse.MeineFzgBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmMeineFzgBrowseTabController',

	requires: [
		'HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel',
	],

	onRender: function () {
		this.getViewModel().notify();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('meineFzgGridStore');
		if (store) {
			store.reload();
		}
	},

	onResponseData: function (store, result) {
		const metadata = HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel.metadata;
		/** @type {HDSM.meinefzg.MeineFzgBrowseOTO} */
		const d = result.data;
		this.getViewModel().set(metadata.meineFzgListExportPermissionLevel.name, d.meineFzgListExportPermissionLevel);
	}

});