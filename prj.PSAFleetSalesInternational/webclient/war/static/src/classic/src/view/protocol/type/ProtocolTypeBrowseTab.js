/**
 * Protocol Type BrowseTab
 *
 * @author Vivek.gn
 * @since 24-08-2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolTypeBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.type.ProtocolTypeBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.type.ProtocolTypeItemOTOModel',
		'PSAFS.view.protocol.type.ProtocolTypeBrowseTabController',
		'PSAFS.view.protocol.type.ProtocolTypeBrowseTabViewModel'
	],

	viewModel: { type: 'psafsProtocolTypeBrowseTabViewModel' },
	controller: /*  */ 'psafsProtocolTypeBrowseTabController',

	title: PSAFS.i18n.text.PROTOCOL_TYPES,

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			handler: 'onNewProtocol',
			bind: {
				permissionLevel: '{protocolTypeCreationPermissionLevel}',
				disabled: '{btnNewCustomerBehavior.disabled}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.type.ProtocolTypeBrowseViewOTOModel.metadata.protocolTypeListExportPermissionLevel.name
			},
			flex: 1,
			columns: function () {
				var metaData = PSAFS.modelGen.protocol.type.ProtocolTypeItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					// getCol({
					// 	text: PSAFS.i18n.text.PROTOCOL_TYPE_ID,
					// 	tooltip: PSAFS.i18n.text.PROTOCOL_TYPE_ID,
					// 	metadata: metaData.,
					// 	cellTooltip: true
					// }),
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.NAME,
						metadata: metaData.protocolTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.PROTOCOL_LEVEL,
						tooltip: PSAFS.i18n.text.PROTOCOL_LEVEL,
						metadata: metaData.protocolLevel,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolLevel.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.SALES_TYPE1,
						tooltip: PSAFS.i18n.text.SALES_TYPE1,
						metadata: metaData.salesType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolSalesType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'protocolType/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: metaData.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'protocolType/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.column.text.ORIGIN_TYPE,
						tooltip: PSAFS.i18n.text.common.column.tooltip.ORIGIN_TYPE,
						metadata: metaData.originType,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							iconMapper: PSAFS.IconClassMap,
							matchFieldWidth: false,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.STATUS,
						tooltip: PSAFS.i18n.text.STATUS,
						metadata: metaData.protocolTypeState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.common.DataLifecycleState.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.BUY_BACK_TYPE,
						tooltip: PSAFS.i18n.text.BUY_BACK_TYPE,
						metadata: metaData.buybackType,
						filter: {
							matchFieldWidth: false
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.PROTOCOL_BEHAVIOR,
						tooltip: PSAFS.i18n.text.PROTOCOL_BEHAVIOR,
						metadata: metaData.protocolBehavior,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolBehavior.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
				]
			}  //columns end
		}  // browseGrid end
	]
});
