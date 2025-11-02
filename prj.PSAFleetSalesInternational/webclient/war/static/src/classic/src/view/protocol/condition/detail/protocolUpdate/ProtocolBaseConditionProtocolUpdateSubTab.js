// /**
//  * Protocol BaseCondition Protocol Update SubTab
//  *
//  * @author ilja.meleskevic
//  * @since 30/04/2024
//  */
// Ext.define('PSAFS.view.protocol.condition.detail.protocolUpdate.ProtocolBaseConditionProtocolUpdateSubTab', {
// 	extend: 'BC.view.panel.SlaveTab',
// 	alias: 'widget.psafsProtocolBaseConditionProtocolUpdateSubTab---------------',
//
// 	requires: [
// 		'PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGrid',
// 		'PSAFS.i18n',
// 		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel'
// 	],
//
// 	layout: {
// 		type: 'fit'
// 	},
//
// 	title: PSAFS.i18n.text.view.protocol.condition.protocolUpdate.ProtocolBaseConditionProtocolUpdateSubTab.TITLE,
//
// 	listeners: {
// 		activate: function () {
// 			const vm = this.lookupViewModel(),
// 				protocolBaseConditionId = vm.get(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata.protocolBaseConditionId.name);
//
// 			this.down('psafsProtocolMassOperationGrid').getViewModel().set(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata.protocolBaseConditionId.name, protocolBaseConditionId);
// 		}
// 	},
// 	items: [
// 		{
// 			xtype: 'psafsProtocolMassOperationGrid',
// 			viewModel: {
// 				data: {
// 					gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
// 					protocolMassOperationContext: PSAFS.EnumMetadata.protocol.ProtocolMassOperationContext.constants.PROTOCOL_MODIFICATION.name
// 				}
// 			}
// 		}
// 	]
// });