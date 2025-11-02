/**
 * Financial Approval Request Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsFinancialApprovalAuthorizationSubTabController',

    onRefresh: function(){
        var me = this,
            subTab = me.lookupReference('financialApprovalAuthorizationBrowse');
        subTab.getController().onRefresh();
    }
});