/**
 * Modify Request Dialog View Model
 *
 * @author bretislav.kindl
 * @since 15.01.2021
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsModifyRequestDialogViewModel',

    requires: [
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'Ext.data.proxy.Memory'
    ],

    stores: {
        searchPromoCodeStore: {
            type: 'bcKeyValueStore',
            proxy: {
                type: 'memory',
            }
        },
        promoCodeStore: {
            type: 'bcKeyValueStore',
            proxy: {
                type: 'memory',
            },
            listeners: {
                datachanged: 'onPromoCodeDataChange'
            }
        },
        protocolTypeStore: {
            type: 'bcKeyValueStore',
            url: 'protocolRequest/readAvailableProtocolTypeList.json',
            model: 'BC.model.KeyValueModel',
            proxy: {
                extraParams: {
                    protocolRequestId:'{protocolRequestAssignmentData.protocolRequestId}'
                }
            }
        }
    },

    data: {
        protocolRequestAssignmentData: null,
        promoCodeContainsData: false
    }
});