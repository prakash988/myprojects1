/**
 * Financial Approval Type Detail Model
 *
 * @author bretislav.kindl
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetailModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsFinancialApprovalTypeDetailModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'BC.utils.BehaviorUtils',
        'Ext.data.proxy.Memory',
        'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel'
    ],

    stores: {
        nationalGridStore: {
            type: 'bcGridStore',
            url: 'financialApprovalType/readFinancialApprovalTypeAuthorizationBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseDataNational'
            },
            proxy: {
                extraParams: {
                    financialApprovalTypeId: '{financialApprovalTypeId}',
                    authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.NATIONAL.name,
                    transactionId: '{transactionId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },

        internationalGridStore: {
            type: 'bcGridStore',
            url: 'financialApprovalType/readFinancialApprovalTypeAuthorizationBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeAuthorizationItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseDataInternational'
            },
            proxy: {
                extraParams: {
                    financialApprovalTypeId: '{financialApprovalTypeId}',
                    authorizationLevel: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationLevel.constants.INTERNATIONAL.name,
                    transactionId: '{transactionId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },

        mandantStore: {
            type: 'bcKeyValueStore',
            url: 'financialApprovalType/readAvailableMandantList.json',
            tContext: '{tContext}',
            addEmptyValue: true,
            proxy: {
                extraParams: {
                    marketId: '{financialApprovalTypeData.market.id}'
                }
            }
        },

        stateStore: {
            type: 'bcKeyValueStore',
            url: 'financialApprovalType/readAvailableFinancialApprovalTypeStateList.json',
            tContext: '{tContext}',
            addEmptyValue: true,
            proxy: {
                extraParams: {
                    financialApprovalTypeId: '{financialApprovalTypeId}'
                }
            }
        },

        availableCustomerCategoryStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            model: 'BC.model.KeyValueModel',
            url: 'financialApprovalType/readAvailableFinancialApprovalCustomerCategoryList.json',
            autoLoad: false,
            proxy: {
                extraParams: {
                    marketId: '{financialApprovalTypeData.market.id}'
                }
            }
        },
        customerCategoryStore: {
            type: 'bcKeyValueStore',
            proxy: {
                type: 'memory',
            }
        },
    },

    formulas: {
        selectedNationalRecordDeleteBtnBehavior: {
            bind: {
                selectedNationalRecord: '{selectedNationalRecord}',
                tabMode: '{tabMode}'
            },
            get: function (data) {
                if(data.tabMode === BC.utils.BehaviorUtils.modes.view){
                    return BC.utils.BehaviorUtils.behaviors.HIDDEN;
                }
                if(Ext.isObject(data.selectedNationalRecord) && BC.utils.BehaviorUtils.isEnabled(data.selectedNationalRecord.get('financialApprovalTypeAuthorizationDeletionPermissionLevel'))){
                    return BC.utils.BehaviorUtils.behaviors.ENABLED;
                }
                return BC.utils.BehaviorUtils.behaviors.DISABLED;
            }
        },
        selectedInternationalRecordDeleteBtnBehavior: {
            bind: {
                selectedInternationalRecord: '{selectedInternationalRecord}',
                tabMode: '{tabMode}'
            },
            get: function (data) {
                if(data.tabMode === BC.utils.BehaviorUtils.modes.view){
                    return BC.utils.BehaviorUtils.behaviors.HIDDEN;
                }
                if(Ext.isObject(data.selectedInternationalRecord) && BC.utils.BehaviorUtils.isEnabled(data.selectedInternationalRecord.get('financialApprovalTypeAuthorizationDeletionPermissionLevel'))){
                    return BC.utils.BehaviorUtils.behaviors.ENABLED;
                }
                return BC.utils.BehaviorUtils.behaviors.DISABLED;
            }
        }
    },

    data: {
        financialApprovalTypeData: null,
        financialApprovalTypeId: null,
        transactionId: null,
        sourceFinancialApprovalTypeId: null,
        tabMode: BC.utils.BehaviorUtils.modes.view,
        gridNationalConfig: null,
        gridInternationalConfig: null,
        selectedNationalRecord: null,
        selectedInternationalRecord: null,

    }
});