/**
 * Protocol Type BrowseTab ViewModel
 *
 * @author Vivek.gn
 * @since 24-08-2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsProtocolTypeBrowseTabViewModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'PSAFS.modelGen.protocol.type.ProtocolTypeItemOTOModel'
    ],

    mixins: ['BC.data.mixin.TContextModelMixin'],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'protocolType/readProtocolTypeBrowse.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.protocol.type.ProtocolTypeItemOTOModel',
            proxy: {
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            },
            listeners: {
                responsedata: 'onGridStoreResponseData'
            }
        }
    },

    data: {
        gridConfig: PSAFS.EnumMetadata.grid.ProtocolTypeGridViewType.constants.DEFAULT.name,
        protocolTypeListExportPermissionLevel: null,
        protocolTypeCreationPermissionLevel: null,
        selectedRecord: null
    }
});