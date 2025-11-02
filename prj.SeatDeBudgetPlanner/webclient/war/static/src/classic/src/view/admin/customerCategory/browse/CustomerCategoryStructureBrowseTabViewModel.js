/**
 * Customer category browse tab ViewModel
 *
 * @author ilja.meleskevic
 * @since 15/08/2023
 */
Ext.define('SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdbpCustomerCategoryStructureBrowseTabViewModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'SDBP.modelGen.admin.customer.CustomerCategoryStructureItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'admin/customerCategory/readCustomerCategoryStructureBrowse.json',
            tContext: '{tContext}',
            model: 'SDBP.modelGen.admin.customer.CustomerCategoryStructureItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData',
            },
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
                }
            }
        },
    },

    data: {
        selectedRecord: null,
    }
});