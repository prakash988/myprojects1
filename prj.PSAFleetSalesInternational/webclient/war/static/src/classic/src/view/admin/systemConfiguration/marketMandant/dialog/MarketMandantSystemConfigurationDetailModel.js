/**
 * Market Mandant System Configuration Detail Model
 *
 * @author mariia.myhulia
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetailModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsMarketMandantSystemConfigurationDetailModel',

    requires: [
        'BC.data.Store',
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'BC.store.PrimitiveValueStore',
        'BC.utils.BehaviorUtils',
        'Ext.data.proxy.Memory',
        'PSAFS.modelGen.system.MandantKeyValueOTOModel'
    ],

    mixins: ['BC.data.mixin.TContextModelMixin'],

    stores: {
        marketStore: {
            type: 'bcKeyValueStore',
            url: 'systemConfiguration/readAvailableFilterMarketNameList.json',
            addEmptyValue: true,
            tContext: '{tContext}',

        },

        mandantStore: {
            type: 'bcKeyValueStore',
            url: 'systemConfiguration/readAvailableFilterMandantList.json',
            model: 'PSAFS.modelGen.system.MandantKeyValueOTOModel',
            proxy: {
                extraParams: {
                    systemConfigurationId: '{marketMandantDetail.systemConfigurationId}',
                }
            },
            tContext: '{tContext}'
        },

        centralAccountActorTypeListStore: {
            type: 'bcPrimitiveValueStore',
            primitiveDataTransformation: true,
            proxy: {
                type: 'memory',
            }
        },
        availableCentralAccountActorTypeListStore: {
            type: 'bcPrimitiveValueStore',
            tContext: '{tContext}',
            url: 'systemConfiguration/readAvailableCentralAccountActorTypeList.json',
            proxy: {
                extraParams: {
                    systemConfigurationId: '{marketMandantDetail.systemConfigurationId}',
                }
            },
        },

    },

    data: {
        dialogMode: BC.utils.BehaviorUtils.modes.view,
        marketMandantId: null,     //it is required when the dialogMode is "view" or "edit"

        //private ------------------------------------------------------------------------------------
        /** @type{PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel | null} */
        marketMandantDetail: null,
        isMarketMandantDetailLoaded: false
    }
});