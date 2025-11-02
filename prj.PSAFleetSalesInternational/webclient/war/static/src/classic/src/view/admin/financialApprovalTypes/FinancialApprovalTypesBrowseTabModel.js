/**
 * Financial Approval Types Model
 *
 * @author bretislav.kindl
 * @since 04.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTabModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalTypesModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.store.KeyValueStore',
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel',
        'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'financialApprovalType/readFinancialApprovalTypeBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeItemOTOModel',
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
            url: 'financialApprovalType/readAvailableFilterMarketNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        },

        financialApprovalCustomerCategoryNameStore: {
            type: 'bcKeyValueStore',
            url: 'financialApprovalType/readAvailableFilterFinancialApprovalCustomerCategoryNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        }
    },

    formulas: {
        createBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
            PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel.metadata.financialApprovalInternationalTypeCreationPermissionLevel.name
        )
    },

    data: {
        selectedRecord: null,
        gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalTypeGridViewType.constants.DEFAULT.name
    }
});