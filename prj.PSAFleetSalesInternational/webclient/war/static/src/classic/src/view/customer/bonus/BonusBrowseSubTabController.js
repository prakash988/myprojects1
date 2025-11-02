/**
 * Bonus Browse Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 29.07.2021
 */
Ext.define('PSAFS.view.customer.bonus.BonusBrowseSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBonusBrowseSubTabController',

	onRefresh: function () {
		const subTab = this.lookupReference('bonusBrowseSubTabItem');
		subTab.getController().onRefresh();
	}
});