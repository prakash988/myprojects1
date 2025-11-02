/**
 * FinancialApprovalUsersTabController
 *
 * @author bretislav.kindl
 * @since 24.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsFinancialApprovalUsersBrowseTabController',

    requires: [
        'BC.utils.BehaviorUtils'
    ],

    onRefresh: function () {
        this.getViewModel().getStore('gridStore').reload();
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {

        var vm = this.getViewModel(),
            /** @type {PSAFS.admin.finance.user.FinancialApprovalUserBrowseViewOTO} */
            d = data.data;

        // vm.set(PSAFS.modelGen.admin.finance.user.FinancialApprovalUserBrowseViewOTOModel.metadata., d.financialApprovalInternationalTypeCreationPermissionLevel);
    },

    onBtnDetail: function () {
        const dlg = this.getView().getUserDetailDialog(),
            userId = this.getViewModel().get('selectedRecord.userId');

        dlg.center();
        dlg.getController().showUserDetail(userId, BC.utils.BehaviorUtils.modes.view);
    }
});