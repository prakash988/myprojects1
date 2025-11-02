/**
 * Protocol Accounting Definition Browse Tab View Model
 *
 * @author simon.kohout
 * @since 22.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolAccountingDefinitionBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'protocolAccountingDefinition/readProtocolAccountingDefinitionBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel',
			proxy: {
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

	formulas: {
		importTemplateGenerationBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel.name
		),
		importBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionDataImportPermissionLevel.name
		)
	},

	data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolAccountingDefinitionGridViewType.constants.DEFAULT.name,
		protocolAccountingDefinitionListExportPermissionLevel: null,
		protocolAccountingDefinitionDataImportPermissionLevel: null,
		protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel: null,
		importDocumentId: null
	}
});