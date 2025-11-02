/**
 * Bonus Payment View Model
 *
 * @author bretislav.kindl
 * @since 23.03.2022
 */
Ext.define('PSAFS.component.grid.bonus.BonusPaymentViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsBonusPaymentViewModel',

    requires: [
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'PSAFS.modelGen.bonus.BonusPaymentItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'bonus/readBonusPaymentBrowseView.json',
            model: 'PSAFS.modelGen.bonus.BonusPaymentItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    customerId: '{customerId}',
                    protocolId: '{protocolId}',
                    bonusId: '{bonusId}'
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
        // customerId is optional a locate  in the patent VM (CustomerDetailViewModel) when this view is reused as Customer's subTab
        // protocolId
        // bonusId
        // gridConfig is            located in the patent VM (ProtocolBrowseTab) when this view is reused as Customer's subTab
        //------------------------------------------------------------------------------------------------
        selectedRecord: null,
        // protocolCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
        // protocolCreationProblemList: null,
        // pagingLoadParams: {
        //     url: 'protocol/readProtocolBrowseTotalCount.json'
        // },

    }
});