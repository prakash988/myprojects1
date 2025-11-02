/**
 * Financial Approval Authorization Rule BrowseTab ViewModel
 *
 * @author petr.darbujan
 * @since 18.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalAuthorizationRuleBrowseTabViewModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.EnumMetadata',
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'BC.store.KeyValueStore',
        'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleItemOTOModel'
    ],

    stores:{
        gridStore: {
            type: 'bcGridStore',
            url: 'financialApproval/authorizationRuleBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
                }
            }
        },

        financialApprovalCustomerCategoryNameStore: {
            type: 'bcKeyValueStore',
            url: 'financialApproval/readAvailableFilterFinancialApprovalCustomerCategoryNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        }
    },

    data: {
        selectedRecord: null,
        financialApprovalAuthorizationRuleCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN
    }
});