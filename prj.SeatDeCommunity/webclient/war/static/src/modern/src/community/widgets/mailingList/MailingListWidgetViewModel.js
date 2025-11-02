/**
 * MailingListWidgetViewModel
 *
 * @author ilja.meleskevic
 * @since 19/03/2024
 */
Ext.define('SDSC.community.widgets.mailingList.MailingListWidgetViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscMailingListWidgetViewModel',

    requires: [
        'BC.ToMetadata',
        'SDSC.modelGen.admin.mail.MailingListItemOTOModel',
        'SDSC.store.InfiniteStore'
    ],

    stores: {
        mailingListStore: {
            type: 'InfiniteStore',
            model: 'SDSC.modelGen.admin.mail.MailingListItemOTOModel',
            url: 'admin/readMailingListBrowseView.json',

            proxy: {
                extraParams: {
                    mailingListId: '{mailingListId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            },
            listeners: {
                responsedata: 'onMailingListResponseData'
            }
        },
    },

    data: {
        mailingListId: null,
        modifiedEmail: null
    }
});