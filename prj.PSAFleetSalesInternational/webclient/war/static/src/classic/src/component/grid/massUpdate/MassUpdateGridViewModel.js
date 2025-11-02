// /**
//  * Protocol Mass Operation BrowseTab ViewModel
//  *
//  * @author ilja.meleskevic
//  * @since 18/04/2024
//  */
// Ext.define('PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGridViewModel', {
// 	extend: 'Ext.app.ViewModel',
// 	alias: 'viewmodel.psafsProtocolMassOperationGridViewModel',
//
//     requires: [
//         'BC.ToMetadata',
//         'BC.data.GridStore',
//         'BC.data.Store',
//         'BC.modelGen.datalist.BaseDataListOTOModel',
//         'Ext.data.proxy.Memory',
//         'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCreationDataOTOModel',
//         'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel'
//     ],
//
//     stores: {
//         gridStore: {
//             type: 'bcGridStore',
//             url: 'massOperation/readProtocolMassOperationBrowseView.json',
//             tContext: '{tContext}',
//             model: 'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
//             proxy: {
//                 extraParams: {
//                     protocolBaseConditionId: '{protocolBaseConditionId}',
//                     protocolMassOperationContext: '{protocolMassOperationContext}'
//                 },
//                 reader: {
//                     totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
//                     rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
//                 }
//             },
//             listeners: {
//                 responsedata: 'onGridStoreResponseData'
//             }
//         },
//         protocolMassModificationStore: {
//             type: 'bcStore',
//             model: 'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCreationDataOTOModel',
//             proxy: {
//                 type: 'memory',
//                 reader: {
//                     rootProperty: 'data.' + PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCreationDataOTOModel.metadata.availableModificationTypeList.name
//                 }
//             },
//         }
//     },
//
//     data: {
//         selectedRecord: null,
//         protocolMassModificationCreationData: null,
//         massUpdateDialogText: null,
//         selectedMassUpdateActionType: null,
//         //------------------------------------------------------
//         // gridConfig                   required, set by parent VM
//         // protocolBaseConditionId:     optional in BCnProtocolMassOperationContext.GLOBAL
//         //                              required in BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION, set by ProtocolBaseConditionProtocolUpdateSubTab
//         //                              required in BCnProtocolMassOperationContext.PROTOCOL_CREATION
//         // protocolMassOperationContext: required, in parent VM
//
//     }
// });