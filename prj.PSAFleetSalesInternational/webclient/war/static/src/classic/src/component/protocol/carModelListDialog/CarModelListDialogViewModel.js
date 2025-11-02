/**
 * Car Model List Dialog View Model
 *
 * @author bretislav.kindl
 * @since 21.02.2022
 */
Ext.define('PSAFS.component.protocol.carModelListDialog.CarModelListDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarModelListDialogViewModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'Ext.data.proxy.Memory',
        'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel',
            proxy: {
                type: 'memory',
                enablePaging: false,
                reader: {
                    totalProperty: BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            },
            remoteSort: false,
            listeners: {
                datachanged: 'carModelStoreDatachanged'
            }
        },
    },

    data: {
        selectedRecord: null,
        carModelIdList: null,
        isCarModelSetChanged: false,
        carModelListLength: null,
        urlPrefix: null,
        protocolId: null,
        transactionId: null
    }
});