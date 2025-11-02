/**
 * Protocol Base ConditionMass Operation Sub Tab
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolBaseConditionProtocolCreationSubTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.grid.massUpdate.MassUpdateProcessInfo',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel',
		'PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTabController',
		'PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTabViewModel'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel',
		'PSAFS.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog'
	],

	viewModel: { type: 'psafsProtocolBaseConditionProtocolCreationSubTabViewModel' },
	controller: /*  */ 'psafsProtocolBaseConditionProtocolCreationSubTabController',

	title: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.TITLE,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	importDialog: {
		xtype: 'psafsProtocolMassOperationImportDialog',
		listeners: {
			save: 'onImportDialogSave'
		},
		lazyConfigName: 'protocolMassOperationImportDialog'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				//selection: '{selectedRecord}'
			},
			// exportConfig: {
			// 	permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.
			// },

			listeners: {
				cellclick: 'onGridCellClick'
			},

			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButton({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.button.IMPORT_TEMPLATE,
						handler: 'onImportTemplate',
						iconCls: 'fas fa-file-excel',
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassCreationDataImportTemplateGenerationPermissionLevel.name + '}'
						}
					}),
					PSAFS.component.Button.createButton({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.button.IMPORT,
						handler: 'onImport',
						iconCls: 'fas fa-file-upload',
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassCreationDataImportPermissionLevel.name + '}'
						}
					}),
					PSAFS.component.Button.createButton({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.button.EXECUTION,
						handler: 'onExecution',
						iconCls: 'fas fa-file-plus',
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationExecutionPermissionLevel.name + '}'
						}
					}),
					PSAFS.component.Button.createButton({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.button.EXECUTION1,
						handler: 'onRejection',
						iconCls: 'fas fa-trash-alt',
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationRejectionPermissionLevel.name + '}'
						}
					}),
					PSAFS.component.Button.createButton({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.button.LIST_VIEWING,
						handler: 'onListViewing',
						iconCls: 'fas fa-clipboard-list-check',
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationListViewingPermissionLevel.name + '}'
						}
					}),
				],
				prependButtons: true
			},
			plugins: [
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						'-',  //toolbox-separator
						{
							xtype: 'psafsMassUpdateProcessInfo',
							fontSize: '20px',
							bind: {
								processInfo: '{processInfo}',
								protocolMassOperationId: '{protocolMassOperationId}',
								tContext: '{tContext}'
							}
						}
					]
				}
			],

			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.CUSTOMERNATIONALIDENT,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.customerNationalIdent.TOOLTIP,
						metadata: metaData.customerNationalIdent,
						renderer: 'customerRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.CUSTOMERNAME,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.customerName.TOOLTIP,
						metadata: metaData.customerName,
						renderer: 'customerRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.TCOCODE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.tcoCode.TOOLTIP,
						metadata: metaData.tcoCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.CASHCCBCODE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.cashCcbCode.TOOLTIP,
						metadata: metaData.cashCcbCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.LEASERCCBCODE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.leaserCcbCode.TOOLTIP,
						metadata: metaData.leaserCcbCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROMOCODES,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.promoCodes.TOOLTIP,
						metadata: metaData.promoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLOWNEARAREANAME,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolOwnearAreaName.TOOLTIP,
						metadata: metaData.protocolOwnerAreaName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.DATACONSISTENCYSTATE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.dataConsistencyState.TOOLTIP,
						metadata: metaData.dataConsistencyState,
						renderer: function (value, meta, record) {
							const state = BC.utils.RecordUtils.idOf(value),
								c = PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants;


							switch (state) {
								case c.OK.name:
									meta.style = 'background-color: green'
									break;
								case c.WARNING.name:
									meta.style = 'background-color: orange'
									break;
								case c.ERROR.name:
									meta.style = 'background-color: red; color: white'
									break;
								case c.INFO.name:
									meta.style = 'background-color: yellow'
									break;
								default:
									meta.style = 'background-color: transparent'
							}
							return (value) ? value.text : '';
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLVALIDSINCE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolValidSince.TOOLTIP,
						metadata: metaData.protocolValidSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLVALIDUNTIL,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolValidUntil.TOOLTIP,
						metadata: metaData.protocolValidUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.OPERATIONTYPE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.operationType.TOOLTIP,
						metadata: metaData.operationType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLSTATE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolState.TOOLTIP,
						metadata: metaData.protocolState,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLCODE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolcode.TOOLTIP,
						metadata: metaData.protocolCode,
						renderer: 'protocolCellRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.PROTOCOLDEALERACCESSTYPE1,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.protocolDealerAccessType.TOOLTIP1,
						metadata: metaData.protocolDealerAccessType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.DEALERNUMBERS,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.dealerNumbers.TOOLTIP,
						metadata: metaData.dealerNumbers,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.LEASERS,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.leasers.TOOLTIP,
						metadata: metaData.leasers,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.MESSAGE,
						tooltip: PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.message.TOOLTIP,
						metadata: metaData.message,
						renderer: function (value, meta) {
							if (value) {
								meta.style = 'background-color: #83786f;cursor: pointer; color: white;    margin: 0px 12px 0px 12px;';
								return PSAFS.i18n.text.protocol.condition.massOperation.ProtocolMassOperationBrowseTab.column.message.BUTTON_TEXT;
							}
							return '';
						},
						cellTooltip: false
					})
				]
			}  //columns end
		}  // browseGrid end
	]
});