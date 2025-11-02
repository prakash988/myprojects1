/**
 * Financial Approval Request Browse Controller
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowseController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsFinancialApprovalRequestBrowseController',

    requires: [
        'BC.utils.BehaviorUtils',
        'BC.utils.MessageUtils',
        'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestBrowseViewOTOModel',
        'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel',
        'PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog'
    ],

    onRefresh: function () {
        const store = this.getStore('gridStore');

        if (store) {
            store.reload();
        }
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {

        var vm = this.getViewModel(),
            /** @type {PSAFS.finance.approval.request.FinancialApprovalRequestBrowseViewOTO} */
            d = data.data;

        vm.set(PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestBrowseViewOTOModel.metadata.financialApprovalRequestCreationPermissionLevel.name, d.financialApprovalRequestCreationPermissionLevel);
    },

    onBtnDetail: function (){
        const me = this,
            vm = me.getViewModel(),
            v = me.getView(),
            record = vm.get('selectedRecord');
        let dlg = v.add({
            xtype: 'psafsFinancialApprovalRequestDetailDialog',
            viewModel: {
                data: {
                    financialApprovalRequestId: record.get(PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel.metadata.financialApprovalRequestId.name)
                }
            }
        });
        dlg.show();
        dlg.on('datachanged', ()=>{me.onRefresh()});
    },

    onNewChat: function (){
        const me = this,
            vm = me.getViewModel(),
            v = me.getView();
        let dlg = v.add({
            xtype: 'psafsFinancialApprovalRequestDetailDialog',
            viewModel: {
                data: {
                    financialApprovalId: vm.get('financialApprovalId'),
                    dialogMode: BC.utils.BehaviorUtils.modes.create
                }
            }
        });
        dlg.show();
        dlg.on('datachanged',()=>{me.onRefresh()});
    },
});