/**
 * Bonus Grid View Model
 *
 * @author bretislav.kindl
 * @since 28.07.2021
 */
Ext.define('PSAFS.component.bonus.grid.BonusGridViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsBonusGridViewModel',

    requires: [
        'BC.data.GridStore',
        'BC.data.Store',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'PSAFS.modelGen.bonus.BonusItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'bonus/readBonusBrowse.json',
            model: 'PSAFS.modelGen.bonus.BonusItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    customerId: '{customerId}'
                },
                reader: {
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
                }
            },
            tContext: '{tContext}'
        },

        clientComboStore: {
            type: 'bcStore',
            url: 'bonus/readCustomerForNewBonus.json',
            proxy: {
                extraParams: {
                    bonusId: '{bonusId}',
                    excludedCustomerIdList: '{excludedCustomerIdList}'
                }
            }
        }
    },

    data: {
        // customerId is optional a locate  in the patent VM
        // gridConfig is            located in the patent VM
        //--------------------------------------------------
        selectedRecord: null,
        selectedClient: null
    }
});