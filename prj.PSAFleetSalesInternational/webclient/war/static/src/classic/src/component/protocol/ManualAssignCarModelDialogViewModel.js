/**
 * Manual Assign Car Model Dialog ViewModel
 *
 * @author priyanka.khatawate
 * @since 23-11-2020
 */
Ext.define('PSAFS.component.protocol.ManualAssignCarModelDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsManualAssignCarModelDialogViewModel',

    requires: [
        'BC.store.KeyValueStore'
    ],

    stores: {
        protocolCarModelStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: '{protocolControllerName}/readAvailableCarModelList.json',
            proxy:{
                extraParams: {
                    onlyOpenCarModels: null,
                    onlySignificantCarModels: null,
                    protocolId: '{protocolId}',
                    protocolRequestId: '{protocolRequestId}',
                    transactionId: '{transactionId}',
                    carModelSelectionType: '{carModelSelectionType}',
                    searchPattern: null
                },
            }
        }
    },

    data: {}
});