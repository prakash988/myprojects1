/**
 * Bonus Payment Export Selection Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 05.04.2022
 */
Ext.define('PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsBonusPaymentExportSelectionBrowseTabViewModel',

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'PSAFS.modelGen.bonus.BonusPaymentExportSelectionItemOTOModel',
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'bonus/readBonusPaymentExportSelectionBrowseView.json',
            model: 'PSAFS.modelGen.bonus.BonusPaymentExportSelectionItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    customerId: '{customerId}',
                    protocolId: '{protocolId}',
                    bonusId: '{bonusId}',
                    transactionId: '{transactionId}'
                },
                reader: {
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
                }
            },
            tContext: '{tContext}'
        },
    },

    data: {
        customerId: null,
        protocolId: null,
        bonusId: null,
        transactionId: null,
        gridConfig: {
            gridConfigCode: PSAFS.EnumMetadata.grid.BonusPaymentGridViewType.constants.DEFAULT.name
        }
    }
});