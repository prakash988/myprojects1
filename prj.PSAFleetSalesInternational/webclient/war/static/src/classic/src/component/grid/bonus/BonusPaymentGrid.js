/**
 * Bonus Payment Grid
 *
 * @author bretislav.kindl
 * @since 23.03.2022
 */
Ext.define('PSAFS.component.grid.bonus.BonusPaymentGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsBonusPaymentGrid',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.utils.ClassicGridUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.bonus.BonusPaymentGridController',
		'PSAFS.component.grid.bonus.BonusPaymentViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusPaymentItemOTOModel',
		'PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel'
	],

	viewModel: { type: 'psafsBonusPaymentViewModel' },
	controller: /*  */ 'psafsBonusPaymentGridController',

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.button.ESSOR_EXPORT,
				handler: 'onEssorExport',
				bind: {
					permissionLevel: '{' + PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentExportSelectionPreparationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.button.MARK_AS_PAID,
				handler: 'onMarkAsPaid',
				bind: {
					permissionLevel: '{' + PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentMarkingAsPaidPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.button.MARK_AS_UNPAID,
				handler: 'onMarkAsUnpaid',
				bind: {
					permissionLevel: '{' + PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentMarkingAsUnpaidPermissionLevel.name + '}'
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
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentExportListPermissionLevel.name
	},
	flex: 1,

	columns: function () {
		const m = PSAFS.modelGen.bonus.BonusPaymentItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.MARKETNAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.MARKETNAME,
				metadata: m.marketName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.MANDANT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.MANDANT,
				metadata: m.mandant,
				filter:{
					listConfig: {
						minWidth: 140
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSRECIPIENTTYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSRECIPIENTTYPE,
				metadata: m.bonusRecipientType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.RECIPIENTCODE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.RECIPIENTCODE,
				metadata: m.recipientCode,
				cellTooltip: true,
				renderer: 'recipientIdRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.RECIPIENTNAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.RECIPIENTNAME,
				metadata: m.recipientName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.PROTOCOLCODE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.PROTOCOLCODE,
				metadata: m.protocolCode,
				renderer: 'protocolIdRenderer',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.PROTOCOLTYPENAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.PROTOCOLTYPENAME,
				metadata: m.protocolTypeName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.PROTOCOLLEVEL,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.PROTOCOLLEVEL,
				metadata: m.protocolLevel,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.PROMOCODE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.PROMOCODE,
				metadata: m.promoCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.CARMODELCODE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.CARMODELCODE,
				metadata: m.carModelCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.CARMODELNAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.CARMODELNAME,
				metadata: m.carModelName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.VIN,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.VIN,
				metadata: m.vin,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.ORDERNUMBER,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.ORDERNUMBER,
				metadata: m.orderNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.DEALERNUMBER,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.DEALERNUMBER,
				metadata: m.dealerNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.DISCOUNT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.DISCOUNT,
				metadata: m.discount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSCODE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSCODE,
				metadata: m.bonusCode,
				renderer: 'bonusIdRenderer',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSNAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSNAME,
				metadata: m.bonusName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSTYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSTYPE,
				metadata: m.bonusType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.REFERENCEDATETYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.REFERENCEDATETYPE,
				metadata: m.referenceDateType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSVALIDSINCE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSVALIDSINCE,
				metadata: m.bonusValidSince,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSVALIDUNTIL,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSVALIDUNTIL,
				metadata: m.bonusValidUntil,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSPAYMENTTYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSPAYMENTTYPE,
				metadata: m.bonusLevel,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSCALCULATIONBASEAMOUNT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSCALCULATIONBASEAMOUNT,
				metadata: m.bonusPaymentType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSCALCULATIONTYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSCALCULATIONTYPE,
				metadata: m.bonusCalculationType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.CARCOUNT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.CARCOUNT,
				metadata: m.carCount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSCALCULATIONBASEAMOUNT1,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSCALCULATIONBASEAMOUNT1,
				metadata: m.bonusCalculationBaseAmount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSCALCULATIONBASEPERCENTAGE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSCALCULATIONBASEPERCENTAGE,
				metadata: m.bonusCalculationBasePercentage,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSAMOUNT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSAMOUNT,
				metadata: m.bonusAmount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.BONUSPAYMENTSCHEDULETYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.BONUSPAYMENTSCHEDULETYPE,
				metadata: m.bonusPaymentScheduleType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.ORDERDATE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.ORDERDATE,
				metadata: m.orderDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.DELIVERYDATE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.DELIVERYDATE,
				metadata: m.deliveryDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.REGISTRATIONDATE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.REGISTRATIONDATE,
				metadata: m.registrationDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.SALESTYPE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.SALESTYPE,
				metadata: m.salesType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.ISSALECANCELLED,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.ISSALECANCELLED,
				metadata: m.isSaleCancelled,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.SALECANCELLATIONDATE,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.SALECANCELLATIONDATE,
				metadata: m.saleCancellationDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.ISBONUSPAID,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.ISBONUSPAID,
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
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.ISEXPORTED,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.ISEXPORTED,
				metadata: m.isExported,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.EXPORTEDAT,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.EXPORTEDAT,
				metadata: m.exportedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.EXPORTEDBYUSERNAME,
				tooltip: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGrid.field.label.tooltip.EXPORTEDBYUSERNAME,
				metadata: m.exportedByUserName,
				cellTooltip: true
			})
		]
	}
});