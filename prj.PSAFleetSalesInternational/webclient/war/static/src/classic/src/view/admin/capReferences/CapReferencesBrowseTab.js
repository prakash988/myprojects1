/**
 * Cap References Browse Tab
 *
 * @author bretislav.kindl
 * @since 14.02.2022
 */
Ext.define('PSAFS.view.admin.capReferences.CapReferencesBrowseTab', {
    extend: 'BC.view.panel.Tab',
    alias: 'widget.psafsCapReferencesBrowseTab',

    requires: [
        'BC.EnumMetadata',
        'BC.component.form.KeyValueCombo',
        'BC.component.grid.BrowseGridPanel',
        'BC.component.grid.FilterLocalizedEnumCombo',
        'BC.store.KeyValueStore',
        'BC.utils.ClassicGridUtils',
        'Ext.layout.container.VBox',
        'Ext.toolbar.Separator',
        'PSAFS.component.grid.filter.MandantColumnFilter',
        'PSAFS.i18n',
        'PSAFS.modelGen.admin.CapReferenceBrowseViewOTOModel',
        'PSAFS.modelGen.admin.CapReferenceItemOTOModel',
        'PSAFS.view.admin.capReferences.CapReferencesBrowseTabController',
        'PSAFS.view.admin.capReferences.CapReferencesBrowseTabViewModel',
        'PSAFS.view.admin.capReferences.CapReferencesDetailDialog'
    ],

    viewModel: {
        type: 'psafsCapReferencesBrowseTabViewModel'
    },

    lazyItems: [
        {
            xtype: 'psafsCapReferencesDetailDialog',
            lazyConfigName: 'capReferencesDetailDialog',
        }
    ],

    controller: 'psafsCapReferencesBrowseTabController',

    title: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.TITLE,

    layout: {
        type: 'vbox',
        align: 'stretch'
    },

    listeners: {
        render: 'onRefresh'
    },

    scrollable: true,

    items: [
        {
            xtype: 'bcBrowseGridPanel',
            gridConfig: 'later',
            bind: {
                store: '{gridStore}',
                gridConfig: '{gridConfigCode}',
                selection: '{selectedRecord}'
            },
            pagingConfig: {
                buttons: [
                    BC.component.Button.createButtonDetail({
                        handler: 'onOpenDetail',
                        modeBehavior: undefined,
                        disabled: true,
                        bind: {
                            disabled: '{!selectedRecord}'
                        }
                    }),
                    '-'
                ],
                prependButtons: true
            },
            listeners: {
                itemdblclick: 'onOpenDetail'
            },
            flex: 1,
            exportConfig: {
                permissionFieldName: PSAFS.modelGen.admin.CapReferenceBrowseViewOTOModel.metadata.capReferenceListExportPermissionLevel.name
            },
            columns: function () {

                var getCol = BC.utils.ClassicGridUtils.getColumnByType,
                    metaData = PSAFS.modelGen.admin.CapReferenceItemOTOModel.metadata;

                return [
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.STATE,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.STATE,
                        metadata: metaData.state,
                        filter: {
                            xtype: 'bcFilterLocalizedEnumCombo',
                            enumName: PSAFS.EnumMetadata.car.CarModelAttributeState.systemName,
                            addEmptyValue: true,
                            listConfig: {
                                minWidth: 120
                            }
                        },
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.LCDVCODE,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.LCDVCODE,
                        metadata: metaData.carModelVersionCode,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPREFERENCEEFFECTIVEDATE,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPREFERENCEEFFECTIVEDATE,
                        metadata: metaData.capReferenceEffectiveDate,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPIDENT,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPIDENT,
                        metadata: metaData.capIdent,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPCODE,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPCODE,
                        metadata: metaData.capCode,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.MARKETNAME,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.MARKETNAME,
                        metadata: metaData.marketName,
                        filter: {
                            xtype: 'bcKeyValueCombo',
                            operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
                            store: {
                                type: 'bcKeyValueStore',
                                url: 'capReferences/readAvailableFilterMarketNameListForCapReference.json',
                                addEmptyValue: true
                            }
                        },
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.MANDANT,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.MANDANT,
                        metadata: metaData.mandant,
                        filter: {
                            xtype: 'bcMandantColumnFilter',
                            storeLoadUrl: 'capReferences/readAvailableFilterMandantListForCapReference.json'
                        },
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPMODELDESCRIPTION,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.CAPMODELDESCRIPTION,
                        metadata: metaData.capModelDescription,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.DERIVATIVEDESCRIPTION,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.DERIVATIVEDESCRIPTION,
                        metadata: metaData.derivativeDescription,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.LATESTCARMODELYEAR,
                        tooltip: PSAFS.i18n.text.admin.capReferences.CapReferencesBrowseTab.columns.LATESTCARMODELYEAR,
                        metadata: metaData.latestCarModelYear,
                        cellTooltip: true
                    })
                ];
            }
        }
    ]
});