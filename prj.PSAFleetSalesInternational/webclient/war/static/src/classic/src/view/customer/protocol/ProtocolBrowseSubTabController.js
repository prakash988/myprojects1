/**
 * Controller for ProtocolBrowseSubTab
 *
 * @author bretislav.kindl
 * @since 05.03.2021
 */
Ext.define('PSAFS.view.customer.protocol.ProtocolBrowseSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsProtocolBrowseSubTabController',

    onRefresh: function(){
        var me = this,
            subTab = me.lookupReference('protocolBrowseSubTabItem');
        subTab.getController().onRefresh();
    }
});