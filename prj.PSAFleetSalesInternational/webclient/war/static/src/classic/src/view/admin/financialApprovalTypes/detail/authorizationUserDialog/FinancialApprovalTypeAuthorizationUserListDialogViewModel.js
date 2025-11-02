/**
 * FinancialApprovalTypeAuthorizationUserListDialogViewModel
 *
 * @author bretislav.kindl
 * @since 15.01.2024
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalTypeAuthorizationUserListDialogViewModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'PSAFS.i18n',
        'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationUserItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'financialApprovalType/readFinancialApprovalTypeAuthorizationUserBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationUserItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    financialApprovalTypeId: '{financialApprovalTypeId}',
                    financialApprovalTypeAuthorizationId: '{financialApprovalTypeAuthorizationId}',
                    transactionId: '{transactionId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },
    },

    formulas: {
        authorizationGroupNameHtml: {
            bind: '{authorizationGroupName}',
            get: function (authorizationGroupName) {
                if(authorizationGroupName){
					return PSAFS.i18n.text.admin.financialApprovalTypes.detail.authorizationUserDialog.FinancialApprovalTypeAuthorizationUserListDialogViewModel.AUTHORIZATIONGROUPNAMEHTML +
                        ' "' + authorizationGroupName + '"';
                }
                return '';

            }
        },
    },

    data: {
        financialApprovalTypeAuthorizationId: null,
        selectedRecord: null,
        gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalTypeAuthorizationUserGridViewType.constants.DEFAULT.name,
        authorizationGroupName: null,
    }
});