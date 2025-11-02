/**
 * Email Notification Configuration Browse Tab View Model
 * @author ilja.meleskevic
 * @since 16.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsEmailNotificationConfigurationBrowseTabViewModel',
    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.EnumMetadata',
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'BC.store.KeyValueStore',
        'PSAFS.modelGen.admin.email.EmailNotificationConfigurationItemOTOModel'
    ],
    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'admin/email/emailNotificationConfiguration/readEmailNotificationConfigurationBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.admin.email.EmailNotificationConfigurationItemOTOModel',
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
            url: 'admin/email/emailNotificationConfiguration/readAvailableFilterMarketNameList.json',
            tContext: '{tContext}',
            addEmptyValue: true
        },
    },

    data: {
        selectedRecord: null,
        emailNotificationConfigurationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
    }
});