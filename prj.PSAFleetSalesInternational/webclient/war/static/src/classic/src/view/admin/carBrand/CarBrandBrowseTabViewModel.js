/**
 * Car Brand BrowseTab ViewModel
 *
 * @author Vivek.gn
 * @since 09-04-2021
 */
Ext.define('PSAFS.view.admin.carBrand.CarBrandBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarBrandBrowseTabViewModel',

    requires: [
        'BC.EnumMetadata',
        'BC.data.GridStore',
        'BC.modelGen.datalist.BaseDataListOTOModel',
        'BC.store.KeyValueStore',
        'BC.store.PrimitiveValueStore',
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel',
        'PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'carBrand/readCarBrandConfigurationBrowseView.json',
            model: 'PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel',
            listeners: {
                responsedata: 'onGridStoreResponseData'
            },
            proxy: {
                extraParams: {
                    marketId: '{selectedMarket.id}',
                    year: '{selectedYear}'
                },
                reader: {
                    rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
                    totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
                }
            },
            tContext: '{tContext}'
        },

        marketComboStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: 'carBrand/readAvailableMarketList.json',
            proxy:{
                extraParams: {
                    year: '{selectedYear}'
                },
            }
        },

        yearComboStore: {
            type: 'bcPrimitiveValueStore',
            url: 'carBrand/readAvailableCarBrandConfigurationYearList.json',
            proxy:{
                extraParams: {
                    marketId: '{selectedMarket.id}'
                },
            }
        },

        addBrandComboStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: 'carBrand/readAvailableCarBrandList.json',
            proxy:{
                extraParams: {
                    year: '{selectedYear}',
                    marketId: '{selectedMarket.id}'
                },
            }
        }
    },

    formulas: {
        upButtonPermissionLevel: function (get) {
            const selection = get('selectedRecord');
            const permission = get('carBrandConfigurationModificationPermissionLevel');

            if (permission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
                return permission;
            } else if (selection) {
                const gridStore = this.get('gridStore');
                if (gridStore.indexOf(selection) === 0) {
                    return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
                } else {
                    return BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
                }
            } else {
                return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
            }
        },

        downButtonPermissionLevel: function (get) {
            const selection = get('selectedRecord');
            const permission = get('carBrandConfigurationModificationPermissionLevel');

            if (permission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
                return permission;
            } else if (selection) {
                const gridStore = this.get('gridStore');
                if (gridStore.indexOf(selection) === gridStore.totalCount - 1) {
                    return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
                } else {
                    return BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
                }
            } else {
                return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
            }
        },

        deleteButtonBehavior: function (get) {
            const selectedRecord = get('selectedRecord');

            return (selectedRecord && BC.utils.BehaviorUtils.isEnabled(selectedRecord.get(PSAFS.modelGen.admin.carbrand.CarBrandConfigurationItemOTOModel.metadata.carBrandConfigurationDeletionPermissionLevel.name)))
                ? BC.utils.BehaviorUtils.behaviors.ENABLED
                : BC.utils.BehaviorUtils.behaviors.DISABLED;
        },

        carBrandDetailDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            'carBrandDetailData.' + PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel.metadata.carBrandDeletionPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),

        carBrandDetailModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            'carBrandDetailData.' + PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel.metadata.carBrandModificationPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),

        isExternalCarBrandDataHidden: function (get) {
            const permission = get('externalCarBrandDataViewingPermissionLevel');

            return permission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
        },
    },

    data: {
        carBrandDetailData: null,
        selectedMarket: {
            id: null,
            name: null
        },
        selectedYear: null,
        selectedRecord: null,
        carBrandConfigurationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
        carBrandConfigurationCopyingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
        carBrandConfigurationModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
        carBrandCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
        selectedCarBrand: null,
        carBrandId: null,
        externalCarPoolCarBrandCodeLabel: null,
        externalCarBrandDataViewingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
        //externalCarBrandDataView - dialog
        externalCarBrandConfigurationDialogData: null,
        dialogMode: BC.utils.BehaviorUtils.modes.view
    }
});