/**
 * Promo Code Browse Tab
 *
 * @author Vivek.gn
 * @since 15-09-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsPromoCodeBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeItemOTOModel',
		'PSAFS.view.protocol.promoCode.PromoCodeBrowseTabController',
		'PSAFS.view.protocol.promoCode.PromoCodeBrowseTabViewModel',
		'PSAFS.view.protocol.promoCode.PromoCodeDetailDialog'
	],

	viewModel: { type: 'psafsPromoCodeBrowseTabViewModel' },
	controller: /*  */ 'psafsPromoCodeBrowseTabController',

	title: PSAFS.i18n.text.PROMO_CODES,

	lazyItems: [{ xtype: 'psafsPromoCodeDetailDialog', lazyConfigName: 'promoCodeDetailDialog' }],

	layout: 'fit',

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onCreatePromoCode',
			bind: {
				behavior: '{btnNewPromoCodeBehavior}'
			}
		}),
		BC.component.Button.createButtonDetail({
			handler: 'onPromoCodeDetailClick',
			highlight: true,
			bind: {
				disabled: '{!selectedPromoCodeRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedPromoCodeRecord}',
				gridConfig: '{gridConfig}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel.metadata.promoCodeListExportPermissionLevel.name
			},
			listeners: {
				itemdblclick: 'onPromoCodeDetailClick'
			},
			flex: 1,
			columns: function () {
				var metaData = PSAFS.modelGen.protocol.promocode.PromoCodeItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.PROMO_CODE,
						tooltip: PSAFS.i18n.text.PROMO_CODE,
						metadata: metaData.promoCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.DESCRIPTIVE_NAME,
						metadata: metaData.promoCodeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.GROUP,
						tooltip: PSAFS.i18n.text.GROUPING_FOR_REPORTING_ON_INTERNATIONAL_LEVEL,
						metadata: metaData.promoCodeGroupName,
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
								url: 'promoCode/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: metaData.mandant,
						cellTooltip: true,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'promoCode/readAvailableFilterMandantList.json'
						},
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.promoCode.PromoCodeBrowseTab.column.text.SUBSUBCHANNELNAMES,
						tooltip: PSAFS.i18n.text.protocol.promoCode.PromoCodeBrowseTab.column.tooltip.SUBSUBCHANNELNAMES,
						metadata: metaData.subSubChannelNames,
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
						text: PSAFS.i18n.text.STATUS,
						tooltip: PSAFS.i18n.text.STATUS,
						metadata: metaData.state,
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