/**
 * Benutzer browseTab controller
 *
 * @author Vladislav Kostka
 * @since 14.01.2019
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmBenutzerBrowseTabController',

	requires: [
		'HDSM.modelGen.admin.BenutzerBrowseViewOTOModel'
	],

	onBtnDetail: function () {
		const me = this;
		const currentRecord = me.getViewModel().get('selectedBenutzerRecord');
		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					idBenutzer: currentRecord.getId()
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onRender: function () {
		this.getViewModel().notify();
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('benutzerGridStore');
		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onBenutzerGridStoreResponseData: function (store, data) {
		const metadata = HDSM.modelGen.admin.BenutzerBrowseViewOTOModel.metadata;
		/** @type {HDSM.admin.BenutzerBrowseViewOTO} */
		const d = data.data;
		this.getViewModel().set(metadata.benutzerCreationPermissionLevel.name, d.benutzerCreationPermissionLevel);
	}
});