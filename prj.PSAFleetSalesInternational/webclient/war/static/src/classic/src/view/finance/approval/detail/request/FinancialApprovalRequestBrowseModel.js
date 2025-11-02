/**
 * Financial Approval Request Browse Model
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.FinancialApprovalRequestBrowseModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalRequestBrowseModel',

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'PSAFS.i18n',
        'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel',
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'finance/financialApprovalRequestBrowseView.json',
            model: 'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    financialApprovalId: '{financialApprovalId}'
                },
                reader: {
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
                }
            },
            tContext: '{tContext}'
        }
    },

    data: {
        selectedRecord: null,
        gridConfig: {
            gridConfigCode: PSAFS.EnumMetadata.grid.FinancialApprovalRequestGridViewType.constants.DEFAULT.name
        }
    }
});