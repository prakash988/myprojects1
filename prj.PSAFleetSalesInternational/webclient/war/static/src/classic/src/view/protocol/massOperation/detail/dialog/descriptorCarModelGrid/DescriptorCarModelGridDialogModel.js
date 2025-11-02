/**
 * Descriptor Car Model Grid Dialog Model
 *
 * @author bretislav.kindl
 * @since 27.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialogModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsDescriptorCarModelGridDialogModel',

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'PSAFS.i18n',
        'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelItemOTOModel'
    ],

    stores: {
        descriptorCarModelGridStore: {
            type: 'bcGridStore',
            url: 'massOperation/readProtocolModificationDescriptorCarModelBrowseView.json',
            model: 'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorCarModelItemOTOModel',
            tContext: '{tContext}',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    protocolModificationDescriptorId: '{protocolModificationDescriptorId}'
                },
                reader: {
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
                }
            },
        },
    },

    formulas: {
        dialogTitle: {
            bind: '{protocolCode}',
            get: function (protocolCode) {
                return  Ext.String.format(
                    PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog.TITLE1,
                    protocolCode);
            }
        }
    },

    data: {
        protocolModificationDescriptorId: null,
        protocolCode: null,
    }
});