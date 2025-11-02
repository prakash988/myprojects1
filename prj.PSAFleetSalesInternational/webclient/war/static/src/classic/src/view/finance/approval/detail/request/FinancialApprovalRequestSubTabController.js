/**
 * Financial Approval Request Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsFinancialApprovalRequestSubTabController',

    onRefresh: function(){
        var me = this,
            subTab = me.lookupReference('financialApprovalRequestBrowse');
        subTab.getController().onRefresh();
    }
});