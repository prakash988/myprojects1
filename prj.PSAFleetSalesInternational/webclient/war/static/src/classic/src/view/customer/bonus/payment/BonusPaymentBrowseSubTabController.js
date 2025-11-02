/**
 * Controller for BonusPaymentBrowseSubTab
 *
 * @author bretislav.kindl
 * @since 29.03.2022
 */
Ext.define('PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsBonusPaymentBrowseSubTabController',

    onRefresh: function(){
        var me = this,
            subTab = me.lookupReference('bonusPaymentBrowseSubTabItem');
        subTab.getController().onRefresh();
    }
});