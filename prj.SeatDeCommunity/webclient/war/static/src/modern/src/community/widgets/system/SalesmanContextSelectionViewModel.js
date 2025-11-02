/**
 *
 * @author adam.dressler
 * @since 14.01.2019
 */
Ext.define('SDSC.community.widgets.system.SalesmanContextSelectionViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscSalesmanContextSelectionViewModel',

    requires: [
        'BC.store.KeyValueStore'
    ],

    stores: {
        salesmanStore: {
            type: 'bcKeyValueStore',
            url: 'competition/readAvailableSalesmanList.json'
        }
    },

    data: {
        searchPattern: null,
        salesmanSelection: null
    }
});