/**
 *
 * @author adam.dressler
 * @since 03.06.2019
 */
Ext.define('PSAFS.view.admin.car.ExternalCarBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsExternalCarBrowseTabController',

	onRefresh: function () {
		this.getViewModel().getStore('externalCarGridStore').reload();
	}
});