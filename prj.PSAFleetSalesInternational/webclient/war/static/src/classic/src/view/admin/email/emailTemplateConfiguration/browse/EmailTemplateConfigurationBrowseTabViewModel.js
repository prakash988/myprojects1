/**
 * Financial Approval Email Configuration Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsEmailTemplateConfigurationBrowseTabModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'BC.store.KeyValueStore',
        'PSAFS.modelGen.admin.email.EmailTemplateConfigurationItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'admin/email/emailTemplateConfiguration/readEmailTemplateConfigurationBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.admin.email.EmailTemplateConfigurationItemOTOModel',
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
        marketNameStore: {
            type: 'bcKeyValueStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableFilterMarketNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        },
        languageNameStore: {
            type: 'bcKeyValueStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableFilterLanguageNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        },
    },

    data: {
        selectedRecord: null,
        gridConfig: PSAFS.EnumMetadata.grid.EmailTemplateConfigurationGridViewType.constants.DEFAULT.name
    }
});