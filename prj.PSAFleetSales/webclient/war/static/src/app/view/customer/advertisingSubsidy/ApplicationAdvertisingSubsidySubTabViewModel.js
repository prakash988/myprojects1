/**
 *
 * @author adam.dressler
 * @since 04.04.2019
 */
Ext.define('PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsApplicationAdvertisingSubsidySubTabViewModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.store.LocalizedEnumStore',
        'PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyItemOTOModel'
    ],

    stores: {
        applicationAdvertisingSubsidyStore: {
            type: 'bcGridStore',
            url: 'car/readApplicationAdvertisingSubsidyBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyItemOTOModel',
            listeners: {
                load: 'onApplicationAdvertisingSubsidyStoreLoad'
            },
            proxy: {
                extraParams: {
                    customerId: '{customerId}',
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
    },

    data: {
        gridConfig: PSAFS.EnumMetadata.grid.CarBonusApplicationAdvertisingSubsidyGridViewType.constants.DEFAULT.name,
        applicationAdvertisingSubsidySelection: null
    }
});