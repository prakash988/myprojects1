/**
 * Protocol accounting definition browse tab
 *
 * @author simon.kohout
 * @since 22.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolAccountingDefinitionBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'PSAFS.component.Button',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel',
		'PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTabController',
		'PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTabViewModel'
	],

	viewModel: { type: 'psafsProtocolAccountingDefinitionBrowseTabViewModel' },
	controller: /*  */ 'psafsProtocolAccountingDefinitionBrowseTabController',

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},


	title: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionBrowseViewOTOModel.metadata.protocolAccountingDefinitionListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					PSAFS.component.Button.createButton({
						iconCls: 'bc-button-excel-icon',
						text: BC.i18n.text.common.grid.menu.item.exportLabel.TEXT,
						handler: 'onExportButton',
						bind: {
							behavior: '{importTemplateGenerationBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButton({
						iconCls: 'bc-button-import-icon',
						text: 'Import',
						handler: 'onImportButton',
						bind: {
							behavior: '{importBtnBehavior}'
						}
					})
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.accounting.ProtocolAccountingDefinitionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.MARKETNAME,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'protocolAccountingDefinition/readAvailableMarketNameListForFilter.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.MANDANT,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.MANDANT,
						metadata: metaData.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'protocolAccountingDefinition/readAvailableMandantListForFilter.json'
						},
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),

					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.PROMOCODE,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.PROMOCODE,
						metadata: metaData.promoCode,
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.SUBSUBCHANNELNAME,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.SUBSUBCHANNELNAME,
						metadata: metaData.subSubChannelName,
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.OPECODE,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.OPECODE,
						metadata: metaData.opeCode,
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.EOTPCODE,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.EOTPCODE,
						metadata: metaData.eotpCode,
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.VALIDSINCE,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.VALIDSINCE,
						metadata: metaData.validSince,
						cellTooltip: true,
						renderer: 'dateColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.VALIDUNTIL,
						metadata: metaData.validUntil,
						cellTooltip: true,

						renderer: 'dateColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.STATE,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.STATE,
						metadata: metaData.state,
						cellTooltip: true,
						renderer: 'columnFieldDefaultMetadataRender'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.INCONSISTENT,
						tooltip: PSAFS.i18n.text.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTa.column.tooltip.INCONSISTENT,
						metadata: metaData.inconsistent,
						renderer: 'inconsistencyRenderer'
					}),
					{
						xtype: 'widgetcolumn',
						formLine: true,
						width: 100,
						locked: true,
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									iconCls: '',
									text: PSAFS.i18n.text.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.btn.text.REPLACE,
									tooltip: PSAFS.i18n.text.protocol.accounting.ProtocolAccountingDefinitionBrowseTab.column.btn.tooltip.REPLACE,
									actionButtonName: 'replaceButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onReplaceBtnClick'
									},
									bind: {
										permissionLevel: '{record.protocolAccountingDefinitionSplittingPermissionLevel}'
									}
								})
							]
						}
					}
				]
			}  //columns end
		}  // browseGrid end
	]
});