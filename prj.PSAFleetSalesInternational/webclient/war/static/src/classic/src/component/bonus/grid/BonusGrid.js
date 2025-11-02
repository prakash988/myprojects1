/**
 * Bonus Grid
 *
 * @author bretislav.kindl
 * @since 28.07.2021
 */
Ext.define('PSAFS.component.bonus.grid.BonusGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsBonusGrid',

	requires: [
		'BC.component.Button',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.bonus.grid.BonusGridController',
		'PSAFS.component.bonus.grid.BonusGridViewModel',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusBrowseViewOTOModel',
		'PSAFS.modelGen.bonus.BonusItemOTOModel',
		'PSAFS.view.bonus.browse.BonusBrowseNewDialog'
	],

	viewModel: { type: 'psafsBonusGridViewModel' },
	controller: /*  */ 'psafsBonusGridController',

	lazyItems: [{ xtype: 'psafsBonusBrowseNewDialog', lazyConfigName: 'bonusNewDialog' }],

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.button.NEW_BONUS,
				handler: 'onNewBonus',
				bind: {
					permissionLevel: '{bonusCreationPermissionLevel}'
				}
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onBtnDetail',
				highlight: true,
				disabled: true,
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true
	},

	gridConfig: 'later',
	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	flex: 1,

	listeners: {
		itemdblclick: 'onBtnDetail'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.bonus.BonusBrowseViewOTOModel.metadata.bonusExportListPermissionLevel.name
	},

	columns: function () {
		const m = PSAFS.modelGen.bonus.BonusItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [

			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.MARKETNAME,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.MARKETNAME_TOOLTIP,
				metadata: m.marketName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.MANDANT,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.MANDANT_TOOLTIP,
				metadata: m.mandant,
				filter:{
					listConfig: {
						minWidth: 140
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSCODE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSCODE,
				metadata: m.bonusCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSPERIMETER,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSPERIMETER_TOOLTIP,
				metadata: m.bonusPerimeter,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSRECIPIENTTYPE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSRECIPIENTTYPE_TOOLTIP,
				metadata: m.bonusRecipientType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.RECIPIENTCODES,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.RECIPIENTCODES_TOOLTIP,
				metadata: m.recipientCodes,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.RECIPIENTNAMES,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.RECIPIENTNAMES_TOOLTIP,
				metadata: m.recipientNames,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSNAME,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSNAME_TOOLTIP,
				metadata: m.bonusName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSSHORTNAME,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSSHORTNAME_TOOLTIP,
				metadata: m.bonusShortName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSTYPE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSTYPE_TOOLTIP,
				metadata: m.bonusType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSCALCULATIONTYPE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSCALCULATIONTYPE_TOOLTIP,
				metadata: m.bonusCalculationType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.OWNERUSERNAME,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.OWNERUSERNAME_TOOLTIP,
				metadata: m.ownerUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.REFERENCEDATETYPE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.REFERENCEDATETYPE_TOOLTIP,
				metadata: m.referenceDateType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.VALIDSINCE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.VALIDSINCE_TOOLTIP,
				metadata: m.validSince,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.VALIDUNTIL,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.VALIDUNTIL_TOOLTIP,
				metadata: m.validUntil,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSSTATE,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.BONUSSTATE_TOOLTIP,
				metadata: m.bonusState,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.CARCOUNT,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.CARCOUNT_TOOLTIP,
				metadata: m.carCount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.TOTALAMOUNT,
				tooltip: PSAFS.i18n.text.component.bonus.grid.BonusGrid.column.TOTALAMOUNT_TOOLTIP,
				metadata: m.totalAmount,
				cellTooltip: true
			}),
			PSAFS.component.grid.ColumnFactory.createdDateColumn(m.createdAt),
			PSAFS.component.grid.ColumnFactory.createdByUserColumn(m.createdByUserName),
			PSAFS.component.grid.ColumnFactory.changedDateColumn(m.changedAt),
			PSAFS.component.grid.ColumnFactory.changedByUserColumn(m.changedByUserName),
		]
	}
});