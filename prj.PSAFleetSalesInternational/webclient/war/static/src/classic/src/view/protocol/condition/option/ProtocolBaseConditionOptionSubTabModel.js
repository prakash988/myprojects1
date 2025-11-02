/**
 * Protocol Base Condition Option Sub Tab Model
 *
 * @author bretislav.kindl
 * @since 13.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTabModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsProtocolBaseConditionOptionSubTabModel',

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'protocolBaseCondition/readProtocolBaseConditionOptionBrowseView.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionItemOTOModel',
            proxy: {
                extraParams: {
                    protocolBaseConditionId: '{protocolBaseConditionId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        }
    },

    data: {
        gridConfig: PSAFS.EnumMetadata.grid.ProtocolBaseConditionOptionGridViewType.constants.DEFAULT.name,
        selectedBaseConditionOptionRecord: null
    }
});