/**
 * Protocol History View Model
 *
 * @author bretislav.kindl
 * @since 24.05.2021
 */
Ext.define('PSAFS.view.protocol.protocolHistory.ProtocolHistoryModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsProtocolHistoryModel',

    requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel'
	],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'protocolHistory/readProtocolHistoryBrowse.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel',
            proxy: {
                extraParams: {
                    protocolId: '{protocolId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            },
            listeners: {
                responsedata: 'onGridStoreResponseData'
            }
        },
    },

    formulas: {
      tabTitle:{
          bind: '{protocolCode}',
          get: function (protocolCode){
              return PSAFS.i18n.text.protocol.protocolHistory.tab.TITLE + " - " + protocolCode;
          }
      }
    },

    data: {
        protocolId: null,
        gridConfig: PSAFS.EnumMetadata.grid.PromoCodeGridViewType.constants.DEFAULT.name,
        selectedRecord: null,
        protocolCode: null,
		viewProtocolRequestListPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		viewFinancialApprovalListPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
    }
});
