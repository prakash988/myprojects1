/**
 * Controller for RequestForDiscountSubTab
 *
 * @author bretislav.kindl
 * @since 05.03.2021
 */
Ext.define('PSAFS.view.customer.protocol.RequestForDiscountSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsRequestForDiscountSubTabController',

    onRefresh: function(){
        var me = this,
            subTab = me.lookupReference('requestForDiscountBrowseTabItem');
        subTab.getController().onRefresh();
    }
});