/**
 * Protocol Base Condition Protocol Creation Sub Tab View Model
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionProtocolCreationSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'massOperation/readProtocolCreationDescriptorBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel',
			proxy: {
				extraParams: {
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
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
		// protocolMassOperationId property from the parentTab should be available for psafsMassUpdateProcessInfo component BEFORE gridStore responsedata
		// protocolMassOperationId: null,
		protocolMassCreationDataImportTemplateGenerationPermissionLevel: null,
		protocolMassCreationDataImportPermissionLevel: null,
		protocolMassOperationRejectionPermissionLevel: null,
		protocolMassOperationListViewingPermissionLevel: null,
		protocolMassOperationExecutionPermissionLevel: null,
		selectedRecord: null
	}
});