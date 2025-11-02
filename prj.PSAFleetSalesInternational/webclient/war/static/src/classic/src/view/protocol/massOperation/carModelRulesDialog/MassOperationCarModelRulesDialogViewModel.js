/**
 * MassOperation CarModel Rules Dialog ViewModel
 *
 * @author ilja.meleskevic
 * @since 30/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMassOperationCarModelRulesDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readProtocolMassModificationCarModelBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel',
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
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		protocolMassModificationCarModelData: null,
		protocolMassModificationCarModelModificationPermissionLevel: null,
		transactionId: null,
	}
});