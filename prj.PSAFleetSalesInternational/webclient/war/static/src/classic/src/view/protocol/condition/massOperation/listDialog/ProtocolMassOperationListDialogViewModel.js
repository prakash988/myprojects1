/**
 * ProtocolMassOperationListDialogViewModel
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolMassOperationListDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readProtocolMassOperationBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
			proxy: {
				extraParams: {
					protocolMassOperationContext: '{protocolMassOperationContext}',
					protocolBaseConditionId: '{protocolBaseConditionId}'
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
		selection: null,
		viewProtocolOperationDescriptorListPermissionLevel: null,
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
		protocolMassOperationContext: PSAFS.EnumMetadata.protocol.ProtocolMassOperationContext.constants.PROTOCOL_CREATION.name
	}
});