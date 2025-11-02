/**
 * ExternalBankProduct BrowseTab Controller
 *
 * @author User
 * @since 27-06-2019
 */
Ext.define('PSAFS.view.externalBankProduct.ExternalBankProductBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsExternalBankBrowseTabController',
	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	}
});