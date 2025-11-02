/**
 * ProtocolMassOperationDescriptorListDialogViewModel
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolMassOperationDescriptorListDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readProtocolOperationDescriptorBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel',
			proxy: {
				extraParams: {
					protocolMassOperationId: '{protocolMassOperationId}'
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
		protocolMassOperationId: null,
		dialogData: null,
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolOperationDescriptorGridViewType.constants.DEFAULT.name,
	}
});