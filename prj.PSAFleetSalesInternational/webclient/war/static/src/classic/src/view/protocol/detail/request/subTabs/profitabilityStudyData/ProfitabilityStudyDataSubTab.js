/**
 * Profitability Study Data Sub Tab
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTab', {
    extend: 'BC.view.panel.SlaveTab',
    alias: 'widget.psafsProfitabilityStudyDataSubTab',

    requires: [
        'Ext.layout.container.VBox',
        'PSAFS.component.protocol.profitability.ProfitabilityStudy',
        'PSAFS.i18n',
        'PSAFS.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTabController',
        'PSAFS.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTabModel'
    ],


    viewModel: {
        type: 'psafsProfitabilityStudyDataSubTabModel'
    },

    controller: 'psafsProfitabilityStudyDataSubTabController',

    title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTab.TITLE,
    width: '100%',
    layout: {
        type: 'vbox',
        align: 'stretch'
    },
    scrollable: true,

    listeners: {
        render: 'onRefresh',
        modelmodificationrefresh: 'onRefresh'
    },

    items: [
        {
            xtype: 'psafsProfitabilityStudy',
            bind: {
                profitabilityStudyData: '{profitabilityStudyData}',
                protocolId: '{protocolId}',								//"protocolId" is located in parent vm
                protocolRequestId: '{protocolRequestId}',               //"protocolRequestId" is located in parent vm
                changeTimestamp: '{protocolRecord.changeTimestamp}',   	//"protocolRecord" is located in parent vm
            },
            listeners: {
                'datachanged': 'onRefresh',
            },
            disableCollapse: true,
            hidden: false,
            margin: 10
        },
    ]
});