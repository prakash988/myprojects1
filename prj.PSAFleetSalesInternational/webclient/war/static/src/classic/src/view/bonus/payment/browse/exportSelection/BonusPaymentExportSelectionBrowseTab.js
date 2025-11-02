/**
 * Bonus Payment Export Selection Browse Tab
 *
 * @author bretislav.kindl
 * @since 05.04.2022
 */
Ext.define('PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsBonusPaymentExportSelectionBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusPaymentExportSelectionItemOTOModel',
		'PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel',
		'PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTabController',
		'PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTabViewModel'
	],


	viewModel: { type: 'psafsBonusPaymentExportSelectionBrowseTabViewModel' },
	controller: /*  */ 'psafsBonusPaymentExportSelectionBrowseTabController',

	title: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.TITLE,

	/**
	 * @event datachanged
	 */

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonDownload({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.button.CREATE_ESSOR_FILE,
						handler: 'onCreateEssorFile',
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel.metadata.bonusPaymentExportGenerationPermissionLevel.name + '}'
						}
					})
				],
				prependButtons: true
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel.metadata.bonusPaymentExportSelectionExportListPermissionLevel.name
			},
			columns: function () {
				const m = PSAFS.modelGen.bonus.BonusPaymentExportSelectionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.MARKETNAME,
						metadata: m.mandant,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSRECIPIENTTYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSRECIPIENTTYPE,
						metadata: m.bonusRecipientType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.RECIPIENTCODE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.RECIPIENTCODE,
						metadata: m.recipientCode,
						cellTooltip: true,
						renderer: 'recipientIdRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.RECIPIENTNAME,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.RECIPIENTNAME,
						metadata: m.recipientName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.PROTOCOLCODE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.PROTOCOLCODE,
						metadata: m.protocolCode,
						renderer: 'protocolIdRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.PROTOCOLTYPENAME,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.PROTOCOLTYPENAME,
						metadata: m.protocolTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.PROTOCOLLEVEL,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.PROTOCOLLEVEL,
						metadata: m.protocolLevel,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.PROMOCODE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.PROMOCODE,
						metadata: m.promoCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.CARMODELCODE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.CARMODELCODE,
						metadata: m.carModelCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.CARMODELNAME,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.CARMODELNAME,
						metadata: m.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.VIN,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.VIN,
						metadata: m.vin,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.ORDERNUMBER,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.ORDERNUMBER,
						metadata: m.orderNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSCODE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSCODE,
						metadata: m.bonusCode,
						renderer: 'bonusIdRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSNAME,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSNAME,
						metadata: m.bonusName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSTYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSTYPE,
						metadata: m.bonusType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSPAYMENTTYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSPAYMENTTYPE,
						metadata: m.bonusLevel,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSCALCULATIONBASEAMOUNT,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSCALCULATIONBASEAMOUNT,
						metadata: m.bonusPaymentType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSCALCULATIONTYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSCALCULATIONTYPE,
						metadata: m.bonusCalculationType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.CARCOUNT,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.CARCOUNT,
						metadata: m.carCount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSCALCULATIONBASEAMOUNT1,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSCALCULATIONBASEAMOUNT1,
						metadata: m.bonusCalculationBaseAmount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSCALCULATIONBASEPERCENTAGE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSCALCULATIONBASEPERCENTAGE,
						metadata: m.bonusCalculationBasePercentage,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.ISBONUSPAID1,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.ISBONUSPAID1,
						metadata: m.isBonusPaid,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.BONUSPAYMENTSCHEDULETYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.BONUSPAYMENTSCHEDULETYPE,
						metadata: m.bonusPaymentScheduleType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.SALESTYPE,
						tooltip: PSAFS.i18n.text.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab.field.label.tooltip.SALESTYPE,
						metadata: m.salesType,
						cellTooltip: true
					})
				]
			}  //columns end
		}  // browseGrid end
	]
});