/**
 * Protocol Base Condition BrowseTab
 *
 * @author Vivek.gn
 * @since 26-08-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolBaseConditionBrowseTab',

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
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionItemOTOModel',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTabController',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTabViewModel'
	],

	viewModel: { type: 'psafsProtocolBaseConditionBrowseTabViewModel' },
	controller: /*  */ 'psafsProtocolBaseConditionBrowseTabController',

	title: PSAFS.i18n.text.BASE_CONDITIONS,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onProtocolBaseConditionCreate',
			bind: {
				permissionLevel: '{protocolBaseConditionCreationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDetail({
			handler: 'onProtocolBaseConditionDetailClick',
			disabled: true,
			bind: {
				disabled: '{!selectedBaseConditionRecord}'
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
				selection: '{selectedBaseConditionRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBrowseViewOTOModel.metadata.protocolBaseConditionListExportPermissionLevel.name
			},
			listeners: {
				itemdblclick: 'onProtocolBaseConditionDetailClick'
			},
			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.NAME,
						metadata: metaData.protocolBaseConditionName,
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
								url: 'protocolBaseCondition/readAvailableMarketNameListForFilter.json',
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
							storeLoadUrl: 'protocolBaseCondition/readAvailableMandantListForFilter.json'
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
						text: PSAFS.i18n.text.VALID_FROM,
						tooltip: PSAFS.i18n.text.VALID_FROM,
						metadata: metaData.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.VALID_TILL,
						tooltip: PSAFS.i18n.text.VALID_TILL,
						metadata: metaData.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.PROTOCOL_TYPE,
						tooltip: PSAFS.i18n.text.PROTOCOL_TYPE,
						metadata: metaData.protocolTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionBrowseTab.column.scoringLevel.TEXT1,
						tooltip: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionBrowseTab.column.scoringLevel.TOOLTIP1,
						metadata: metaData.scoringLevel,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionBrowseTab.column.scoringLevel.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.condition.ProtocolBaseConditionBrowseTab.column.scoringLevel.TOOLTIP,
						metadata: metaData.scoringGroupName,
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
					getCol({
						text: PSAFS.i18n.text.MODELSET_ID,
						tooltip: PSAFS.i18n.text.MODELSET_ID,
						metadata: metaData.carModelSetCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.MODELSET_DESCRIPTION,
						tooltip: PSAFS.i18n.text.MODELSET_DESCRIPTION,
						metadata: metaData.carModelSetName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.STANDARD_PROMO_CODES,
						tooltip: PSAFS.i18n.text.STANDARD_PROMO_CODES,
						metadata: metaData.defaultPromoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.AVAILABLE_PROMO_CODES,
						tooltip: PSAFS.i18n.text.AVAILABLE_PROMO_CODES,
						metadata: metaData.availablePromoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.STATUS,
						tooltip: PSAFS.i18n.text.STATUS,
						metadata: metaData.state,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolBaseConditionState.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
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