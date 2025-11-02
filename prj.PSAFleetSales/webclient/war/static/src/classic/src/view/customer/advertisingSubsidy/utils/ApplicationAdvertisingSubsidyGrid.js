/**
 *
 * @author adam.dressler
 * @since 03.04.2019
 */
Ext.define('PSAFS.view.customer.advertisingSubsidy.utils.ApplicationAdvertisingSubsidyGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsApplicationAdvertisingSubsidyGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.LocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.Action',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyBrowseViewOTOModel',
		'PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyItemOTOModel',
		'PSAFS.view.customer.carbonus.utils.CarBonusPaymentDialog'
	],

	lazyItems: [{ xtype: 'psafsCarBonusPaymentDialog', lazyConfigName: 'carBonusPaymentDialog' }],

	exportConfig: {
		permissionFieldName: PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyBrowseViewOTOModel.metadata.carBonusApplicationAdvertisingSubsidyListExportPermissionLevel
	},

	columns: function () {
		var metaData = PSAFS.modelGen.car.CarBonusApplicationAdvertisingSubsidyItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		var infoColumn = getCol({
			xtype: 'actioncolumn',
			text: PSAFS.i18n.keys.car.field.label.INFO,
			metadata: metaData.morePayments,
			tooltip: PSAFS.i18n.keys.car.field.tooltip.INFO,
			cellTooltip: true,
			items: [{
				getClass: function (v, meta, rec) {
					if (rec.get('morePayments')) {
						return 'x-fa fa-info-circle center-content icon-blue';
					}
				},
				handler: function (grid, rowIndex) {
					var carBonusApplicationId = grid.getStore().getAt(rowIndex).get('carBonusApplicationId'),
						morePayments = grid.getStore().getAt(rowIndex).get('morePayments');

					if (morePayments) {
						var dlg = grid.up('psafsApplicationAdvertisingSubsidyGrid').getCarBonusPaymentDialog();
						dlg.data = {
							carBonusApplicationId: carBonusApplicationId,
							paymentType: PSAFS.EnumMetadata.car.CarBonusApplicationPaymentType.constants.ADVERTISING_SUBSIDY.name
						};
						dlg.show();
					}
				}
			}]
		});

		delete infoColumn.filter;

		return [
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.BUSINESSCUSTOMERNUMBER,
				tooltip: PSAFS.i18n.text.subsidy.field.label.BUSINESSCUSTOMERNUMBER,
				metadata: metaData.businessCustomerNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.APPLICATIONNUMBER,
				tooltip: PSAFS.i18n.text.subsidy.field.label.APPLICATIONNUMBER,
				metadata: metaData.applicationNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.DEALERNUMBERFORCUSTOMER,
				tooltip: PSAFS.i18n.text.subsidy.field.label.DEALERNUMBERFORCUSTOMER,
				metadata: metaData.dealerNumberForCustomer,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.APPLICATIONCREATEDAT,
				tooltip: PSAFS.i18n.text.subsidy.field.label.APPLICATIONCREATEDAT,
				metadata: metaData.applicationCreatedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.APPLICATIONCREATEDBYUSERNAME,
				tooltip: PSAFS.i18n.text.subsidy.field.label.APPLICATIONCREATEDBYUSERNAME,
				metadata: metaData.applicationCreatedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.CUSTOMERCONTRACTTYPENAME,
				tooltip: PSAFS.i18n.text.subsidy.field.label.CUSTOMERCONTRACTTYPENAME,
				metadata: metaData.customerContractTypeName,
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name,
					bind: {
						store: '{contractTypeNameStore}'
					},
					listConfig: {
						minWidth: 240
					},
					getSubmitValue: function () {
						var rawValue = this.getRawValue();
						return rawValue;
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.DISCOUNT,
				tooltip: PSAFS.i18n.text.subsidy.field.label.DISCOUNT,
				metadata: metaData.discount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.BONUS,
				tooltip: PSAFS.i18n.text.subsidy.field.label.BONUS,
				metadata: metaData.bonus,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALVIN,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALVIN,
				metadata: metaData.externalVin,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALLICENCEPLATE,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALLICENCEPLATE,
				metadata: metaData.externalLicencePlate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALSALESCONTRACTDATE,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALSALESCONTRACTDATE,
				metadata: metaData.externalSalesContractDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALSALESCONTRACTNUMBER,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALSALESCONTRACTNUMBER,
				metadata: metaData.externalSalesContractNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALREGISTRATIONDATE,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALREGISTRATIONDATE,
				metadata: metaData.externalRegistrationDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALCUSTOMERNAME,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALCUSTOMERNAME,
				metadata: metaData.externalCustomerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.EXTERNALCARLINENAME,
				tooltip: PSAFS.i18n.text.subsidy.field.label.EXTERNALCARLINENAME,
				metadata: metaData.externalCarLineName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.APPLICATIONADVERTISINGSUBSIDYSTATE,
				tooltip: PSAFS.i18n.text.car.field.label.APPLICATIONADVERTISINGSUBSIDYSTATE,
				metadata: metaData.applicationAdvertisingSubsidyState,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.AMOUNT,
				tooltip: PSAFS.i18n.text.subsidy.field.label.AMOUNT,
				metadata: metaData.amount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.PAYMENTDATE,
				tooltip: PSAFS.i18n.text.subsidy.field.label.PAYMENTDATE,
				metadata: metaData.paymentDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.subsidy.field.label.PAYMENTNUMBER,
				tooltip: PSAFS.i18n.text.subsidy.field.label.PAYMENTNUMBER,
				metadata: metaData.paymentNumber,
				cellTooltip: true
			}),
			infoColumn
		]
	}
});
