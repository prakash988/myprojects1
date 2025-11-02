/**
 * Mass Operation AddProtocol Dialog ViewModel
 *
 * @author ilja.meleskevic
 * @since 23/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMassOperationAddProtocolDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readAvailableProtocolMassModificationProtocolBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel',
			proxy: {
				extraParams: {
					protocolMassOperationId: '{protocolMassOperationId}',
					transactionId: '{transactionId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		}
	},

	data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
		transactionId: null,
		availableProtocolMassModificationData: null,
		transactionSelectionExtraParams: null,
	}
});