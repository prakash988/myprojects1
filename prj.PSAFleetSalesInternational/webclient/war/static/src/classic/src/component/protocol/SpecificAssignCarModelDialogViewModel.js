/**
 * Specific Assign Car Model Dialog ViewModel
 *
 * @author priyanka.khatawate
 * @since 20-11-2020
 */
Ext.define('PSAFS.component.protocol.SpecificAssignCarModelDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsSpecificAssignCarModelDialogViewModel',

    requires: [
        'BC.store.KeyValueStore'
    ],

    stores: {
        protocolCarModelStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: '{protocolControllerName}/readAvailableCarModelList.json',
            proxy: {
                extraParams: '{protocolCarModelStoreParams}'
            }
        }
    },

    formulas:{
        protocolCarModelStoreParams: {
            bind: {
                onlyOpenCarModels: '{onlyOpenCarModels}',
                onlySignificantCarModels: '{onlySignificantCarModels}',
                protocolId: '{protocolId}',
                transactionId: '{transactionId}',
				protocolRequestId: '{protocolRequestId}',
                carModelSelectionType: '{carModelSelectionType}',
                searchPattern: null
            },
            get: function (params) {
                if (PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants.MANUAL === params.carModelSelectionType) {
                    params.onlyOpenCarModels = null;
                    params.onlySignificantCarModels = null;
                }

                return BC.utils.RequestUtils.encodeRequestParams(params);
            }
        },
    },

    data: {
        onlyOpenCarModels: true,
        onlySignificantCarModels: true,
    }
});