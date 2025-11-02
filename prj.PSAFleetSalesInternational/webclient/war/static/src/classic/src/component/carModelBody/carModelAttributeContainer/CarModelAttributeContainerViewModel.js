/**
 * Car Model Attribute Container View Model
 *
 * @author bretislav.kindl
 * @since 25.01.2023
 */
Ext.define('PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainerViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarModelAttributeContainerViewModel',

    requires: [
        'BC.store.KeyValueStore',
        'BC.utils.BehaviorUtils',
        'Ext.data.proxy.Memory',
    ],

    stores: {
        availableStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: 'admin/readAvailableCarModelAttributeValueList.json',
            proxy: {
                extraParams: {
                    carModelAttributeType: '{carModelData.carModelAttributeType.id}',
                    carLineId: '{carLineId}',
                    marketId: '{marketId}',
                    mandantId: '{mandantId}',
                    carModelId: '{carModelId}',
                    originType: '{originType}'
                }
            }
        },
        selectedStore: {
            type: 'bcKeyValueStore',
            proxy: {
                type: 'memory',
            },
            listeners: {
                datachanged: 'onMultiSelectorStoreChange'
            }
        },
    },

    formulas: {
        attrBehaviour: function (get) {
            let selectedCarLine = get('selectedCarLine'),
                carModelData = get('carModelData'),
                carModelAttributeModificationPermissionLevel = get('carModelData.carModelAttributeModificationPermissionLevel');

            if(Ext.isEmpty(selectedCarLine) || Ext.isEmpty(carModelData)){
                return BC.utils.BehaviorUtils.behaviors.HIDDEN;
            }else{
                return BC.utils.BehaviorUtils.getBehavior(carModelAttributeModificationPermissionLevel);
            }
        },
        multiselectorModeBehaviour: function (get) {
            let carModelAttributeAssignmentType = get('carModelData.carModelAttributeAssignmentType');

            if(Ext.isObject(carModelAttributeAssignmentType) && carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name){
                return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
            }else{
                return BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
            }
        }
    },

    data: {
        // carLineId: null, in parent vm
        // originType: null, in parent vm
        // selectedCarLine: null, in parent vm
        carModelData: null,
    }
});