/**
 * CustomerContractCondition BrowseTab ViewModel
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContractConditionBrowseTabViewModel',

    requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'PSAFS.modelGen.admin.CustomerContractConditionItemOTOModel'
	],
    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'admin/readCustomerContractConditionBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.admin.CustomerContractConditionItemOTOModel',
            proxy: {
                extraParams: {
                    mandantContext: '{mandantContext}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },

        contractTypeNameStore: {
            type: 'bcLocalizedEnumStore',
            addEmptyValue: true,
            tContext: '{tContext}',
            url: 'customer/readAvailableCustomerContractTypeListForFilter.json',
            proxy: {
                extraParams: {
                    mandantContext: '{mandantContext}'
                }
            }
        }
    }
});