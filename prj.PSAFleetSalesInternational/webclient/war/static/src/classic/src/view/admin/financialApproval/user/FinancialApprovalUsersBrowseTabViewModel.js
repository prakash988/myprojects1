/**
 * FinancialApprovalUsersTabViewModel
 *
 * @author bretislav.kindl
 * @since 24.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalUsersBrowseTabViewModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.store.KeyValueStore',
        'PSAFS.modelGen.admin.finance.user.FinancialApprovalUserItemOTOModel',
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'financialApprovalUser/readFinancialApprovalUserBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.admin.finance.user.FinancialApprovalUserItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },

        marketNameStore: {
            type: 'bcKeyValueStore',
            url: 'financialApprovalUser/readAvailableFilterMarketNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        },

        userRoleStore: {
            type: 'bcKeyValueStore',
            url: 'financialApprovalUser/readAvailableFilterUserRoleList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        }
    },

    data: {
        selectedRecord: null,
        gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalUserGridViewType.constants.DEFAULT.name
    }
});