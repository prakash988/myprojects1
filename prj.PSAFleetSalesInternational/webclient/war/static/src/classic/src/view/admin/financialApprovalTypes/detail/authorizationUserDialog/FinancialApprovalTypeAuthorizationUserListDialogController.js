/**
 * FinancialApprovalTypeAuthorizationUserListDialogController
 *
 * @author bretislav.kindl
 * @since 15.01.2024
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsFinancialApprovalTypeAuthorizationUserListDialogController',

    onRefresh: function () {
        const v = this.getView();
        v.setLoading(true);
        // this.getViewModel().getStore('gridStore').reload();
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {

        var vm = this.getViewModel(),
            v = this.getView(),
            /** @type {PSAFS.finance.approval.type.FinancialApprovalTypeAuthorizationUserBrowseViewOTO} */
            d = data.data;

        vm.set('authorizationGroupName', d.authorizationGroupName);
        v.setLoading(false);
    },

    onCloseButton: function (){
        this.getView().destroy();
    }
});