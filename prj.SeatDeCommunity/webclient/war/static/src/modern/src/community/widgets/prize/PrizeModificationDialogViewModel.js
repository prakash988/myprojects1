/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 24. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.PrizeModificationDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscPrizeModificationDialogViewModel',

    requires: [
        'BC.store.KeyValueStore'
    ],

    stores: {
        salesmanStore: {
            type: 'bcKeyValueStore',
            url: 'system/readAvailableSalesmanListModern.json',
            proxy: {
                extraParams: {
                    onlyActive: true,
                    likeString: ''
                }
            }
        }
    },

    data: {
        prizeId: null,
        prizeData: null,
        salesmanSelection: null,
        defPrizeCount: null,
        defSalesmanId: null,
        defRefused: null,
        dateWonAt: null
    }
});