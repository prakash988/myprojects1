/**
 * Authorization Inconsistency Browse Tab
 *
 * @author bretislav.kindl
 * @since 04.11.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsAuthorizationInconsistencyBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyItemOTOModel',
		'PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTabController',
		'PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTabViewModel'
	],

	viewModel: { type: 'psafsAuthorizationInconsistencyBrowseTabViewModel' },
	controller: 'psafsAuthorizationInconsistencyBrowseTabController',

	layout: 'fit',

	title: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.ProtocolAuthorizationInconsistencyGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			flex: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyBrowseViewOTOModel.metadata.protocolAuthorizationInconsistencyListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROTOCOLAUTHORIZATIONLEVEL,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROTOCOLAUTHORIZATIONLEVEL_TOOLTIP,
						metadata: metaData.protocolAuthorizationLevel,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.MARKETNAME_TOOLTIP,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'authorization/readAvailableMarketList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.MANDANT,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.MANDANT_TOOLTIP,
						metadata: metaData.mandant,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.CARMODELCODE,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.CARMODELCODE_TOOLTIP,
						metadata: metaData.carModelCode,
						cellTooltip: true,
						renderer: 'onCarModelCodeRender'
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.CARMODELNAME,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.CARMODELNAME_TOOLTIP,
						metadata: metaData.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROMOCODE,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROMOCODE_TOOLTIP,
						metadata: metaData.promoCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.DISCOUNTBYPROTOCOLBASECONDITION,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.DISCOUNTBYPROTOCOLBASECONDITION_TOOLTIP,
						metadata: metaData.discountByProtocolBaseCondition,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROTOCOLBASECONDITIONNAME,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.PROTOCOLBASECONDITIONNAME_TOOLTIP,
						metadata: metaData.protocolBaseConditionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.DISCOUNTBYPROTOCOLAUTHORIZATION,
						tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationInconsistencyBrowseTab.column.DISCOUNTBYPROTOCOLAUTHORIZATION_TOOLTIP,
						metadata: metaData.discountByProtocolAuthorization,
						cellTooltip: true,
						renderer: 'onDiscountByProtocolAuthorizationRender'
					})
				]
			}
		}
	]
});