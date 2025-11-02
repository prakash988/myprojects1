/**
 * Text Block Browse Grid
 *
 * @author bretislav.kindl
 * @since 15.09.2022
 */
Ext.define('SDBP.view.textBlock.browse.TextBlockBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpTextBlockBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.IconClassMap',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockBrowseViewOTOModel',
		'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel',
		'SDBP.view.textBlock.browse.TextBlockBrowseTabController',
		'SDBP.view.textBlock.browse.TextBlockBrowseTabViewModel'
	],

	viewModel: {
		type: 'sdbpTextBlockBrowseTabViewModel'
	},

	controller: 'sdbpTextBlockBrowseTabController',

	listeners: {
		activate: 'onActivateRefresh'
	},

	title: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.planning.monetary.TocTextBlockBrowseViewOTOModel.metadata.tocTextBlockExportListPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',
			},

			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onBtnNew',
						hidden: true,
						bind: {
							permissionLevel: '{tocTextBlockCreationPermissionLevel}'
						}
					}),

					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: false,
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true
			},
			columns: function () {
				const metadata = SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.active.TOOLTIP,
						metadata: metadata.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.TOCCATEGORYNAME,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.tocCategoryName.TOOLTIP,
						metadata: metadata.tocCategoryName,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{availableTocCategoryStore}'
							},
						}
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.TOCTEXTBLOCKCODE,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.tocTextBlockCode.TOOLTIP,
						metadata: metadata.tocTextBlockCode,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.PLAINTEXT,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.plainText.TOOLTIP,
						metadata: metadata.plainText,
						cellTooltip: true,
						cellTooltipRenderer: function (recordValue, record) {
							return record.get(metadata.formattedText.name);
						},
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.isImportant.TEXT,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.isImportant.TOOLTIP,
						metadata: metadata.isImportant,
						iconMapper: BC.IconClassMap,
						iconOnly: true,
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.FORINTERNAL,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.forInternal.TOOLTIP,
						metadata: metadata.forInternal,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.FORDEALER,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.forDealer.TOOLTIP,
						metadata: metadata.forDealer,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.FORCUSTOMER,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.forCustomer.TOOLTIP,
						metadata: metadata.forCustomer,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.KEYWORD,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.keyword.TOOLTIP,
						metadata: metadata.keyword,
						cellTooltip: true,
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.USED,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.used.TOOLTIP,
						metadata: metadata.used,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.CREATEDAT,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.createdAt.TOOLTIP,
						metadata: metadata.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.CREATEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.createdByUserName.TOOLTIP,
						metadata: metadata.createdByUserName
					}),

					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.changedAt.TOOLTIP,
						metadata: metadata.changedAt,
						cellTooltip: true,
					}),
					getCol({
						text: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.CHANGEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.textblock.TextBlockBrowseGrid.column.changedByUserName.TOOLTIP,
						metadata: metadata.changedByUserName,
						cellTooltip: true,
					})
				];
			}
		}
	]
});