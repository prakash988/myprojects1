/**
 * UserList Widget ViewModel
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.widgets.participation.UserListWidgetViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscUserListWidgetViewModel',

    requires: [
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'SDSC.modelGen.participation.UserItemOTOModel',
        'SDSC.store.InfiniteStore'
    ],


    stores: {
        userListStore: {
            type: 'InfiniteStore',
            model: 'SDSC.modelGen.participation.UserItemOTOModel',
            url: 'participation/readUserListBrowseView.json',
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
                }
            },
            listeners: {
                responsedata: 'onUserListResponseData'
            }
        }
    },

    data: {
        userListExportPermissionLevel: null
    }
});