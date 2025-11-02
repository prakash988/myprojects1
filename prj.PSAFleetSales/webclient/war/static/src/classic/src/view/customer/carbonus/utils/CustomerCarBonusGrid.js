/**
 * Customer car bonus sub tab
 *
 * @author adam.dressler
 * @since 14.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsCustomerCarBonusGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.LocalizedEnumCombo',
		'BC.i18n.Localizator',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ResourceUtils',
		'Ext.grid.column.Action',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel',
		'PSAFS.modelGen.car.CarBonusApplicationItemOTOModel',
		'PSAFS.view.customer.carbonus.utils.CarBonusPaymentDialog'
	],

	flex: 1,

	exportConfig: {
		permissionFieldName: PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel.metadata.carBonusApplicationListExportPermissionLevel.name,
		requestConfig: {
			method: 'POST'
		}
	},

	lazyItems: [{ xtype: 'psafsCarBonusPaymentDialog', lazyConfigName: 'carBonusPaymentDialog' }],

	columns: function () {
		var metaData = PSAFS.modelGen.car.CarBonusApplicationItemOTOModel.metadata,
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
						var dlg = grid.up('psafsCustomerCarBonusGrid').getCarBonusPaymentDialog();

						dlg.data = {
							carBonusApplicationId: carBonusApplicationId,
							paymentType: PSAFS.EnumMetadata.car.CarBonusApplicationPaymentType.constants.CUSTOMER_CONTRACT.name
						};

						dlg.show();
					}
				}
			}]
		});

		delete infoColumn.filter;

		return [
			{
				xtype: 'actioncolumn',
				sortable: false,
				menuDisabled: true,
				hideable: false,
				text: ' ',
				tooltip: null,
				filter: null,
				//metadata: metaData.carBonusApplicationId,
				cellTooltip: PSAFS.i18n.text.car.field.label.CARBONUSAPPLICATIONREPORT,
				width: 50,
				style: 'width:100%; text-align: center !important',
				hidden: true,
				bind: {
					hidden: '{pdfColumnHidden}'
				},
				items: [{
					iconCls: 'x-fa fa-file-pdf-o center-content icon-red',
					handler: function (grid, rowIndex) {
						var carBonusApplicationId = grid.getStore().getAt(rowIndex).get('carBonusApplicationId');

						if (carBonusApplicationId) {
							return BC.utils.ResourceUtils.generateAndDownloadDocument({
								refreshType: 'wait',
								context: { mandantContext: this.lookupViewModel().get('mandantContext') },
								requestConfig: {
									url: 'car/generateCarBonusApplicationReport.json',
									params: {
										carBonusApplicationId: carBonusApplicationId,
										mandantContext: this.lookupViewModel().get('mandantContext')
									}
								}
							}, true);
						}
					}
				}]
			},
			getCol({
				text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
				tooltip: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
				metadata: metaData.businessCustomerNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
				tooltip: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
				metadata: metaData.customerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
				tooltip: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
				metadata: metaData.responsibleSalesAreaKamUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.B2B_USER,
				tooltip: PSAFS.i18n.text.common.field.label.B2B_USER,
				metadata: metaData.responsibleSalesAreaB2bUserName,
				cellTooltip: true
			}),

			getCol({
				text: PSAFS.i18n.keys.dealer.field.label.DEALERNAME,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.DEALERNAME,
				metadata: metaData.dealerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.dealer.field.label.DEALERNUMBER,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.DEALERNUMBER,
				metadata: metaData.dealerNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.APPLICATIONNUMBER,
				tooltip: PSAFS.i18n.text.car.field.tooltip.APPLICATIONNUMBER,
				metadata: metaData.applicationNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.APPLICATIONCREATEDATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.APPLICATIONCREATEDATE,
				metadata: metaData.applicationCreatedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.APPLICATIONCREATEDBY,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.APPLICATIONCREATEDBY,
				metadata: metaData.applicationCreatedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
				tooltip: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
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
				text: PSAFS.i18n.keys.car.field.label.SALESCONTRACTDATUM,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.SALESCONTRACTDATUM,
				metadata: metaData.salesContractDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.labal.CURRENTSALESCONTRACTDATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.CURRENTSALESCONTRACTDATE,
				metadata: metaData.currentSalesContractDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.CARMODELNAME,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.CARMODELNAME,
				metadata: metaData.carModelName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.ORDERNUMBER,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.ORDERNUMBER,
				metadata: metaData.orderNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.DISCOUNT,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.DISCOUNT,
				metadata: metaData.discount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.BONUS,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.BONUS,
				metadata: metaData.bonus,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EMPLOYEECERTIFICATENR,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EMPLOYEECERTIFICATENR,
				metadata: metaData.employeeCertificateNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.BANKPRODUCTNUMBER,
				tooltip: PSAFS.i18n.text.car.field.label.BANKPRODUCTNUMBER,
				metadata: metaData.bankProductNumber,
				cellTooltip: true,
				filter: {
					listConfig: {
						minWidth: 180
					}
				}
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALVIN,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALVIN,
				metadata: metaData.externalVin,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALLICENCEPLATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALLICENCEPLATE,
				metadata: metaData.externalLicencePlate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALSALESCONTRACTDATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALSALESCONTRACTDATE,
				metadata: metaData.externalSalesContractDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALSALESCONTRACTNR,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALSALESCONTRACTNR,
				metadata: metaData.externalSalesContractNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALREGISTRATIONDATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALREGISTRATIONDATE,
				metadata: metaData.externalRegistrationDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALCUSTOMERNAME,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALCUSTOMERNAME,
				metadata: metaData.externalCustomerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALCARLINE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALCARLINE,
				metadata: metaData.externalCarLineName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALCARVERSION,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALCARVERSION,
				metadata: metaData.externalCarVersion,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.carBonusApplication.column.EXTERNALCARFUELCODE_TEXT,
				tooltip: PSAFS.i18n.text.car.carBonusApplication.column.EXTERNALCARFUELCODE_TOOLTIP,
				metadata: metaData.externalCarFuelCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.carBonusApplication.column.FINANCINGPROVIDERNAME_TEXT,
				tooltip: PSAFS.i18n.text.car.carBonusApplication.column.FINANCINGPROVIDERNAME_TOOLTIP,
				metadata: metaData.financingProviderName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.EXTERNALCUSTOMERCONTRACTUSAGETYPE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.EXTERNALCUSTOMERCONTRACTUSAGETYPE,
				metadata: metaData.externalCustomerContractUsageType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.APPLICATIONSTATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.APPLICATIONSTATE,
				metadata: metaData.applicationState,
				cellTooltip: true,
				filter: {
					listConfig: {
						minWidth: 180
					}
				}
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.APPLICATIONSTATECHANGEBY,
				tooltip: PSAFS.i18n.text.car.field.label.APPLICATIONSTATECHANGEBY,
				metadata: metaData.applicationStateChangedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.APPLICATIONSTATECHANGEAT,
				tooltip: PSAFS.i18n.text.car.field.label.APPLICATIONSTATECHANGEAT,
				metadata: metaData.applicationStateChangedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.APPLICATIONEXPORTEDAT,
				tooltip: PSAFS.i18n.text.car.field.label.APPLICATIONEXPORTEDAT,
				metadata: metaData.applicationExportedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.APPLICATIONFAULTS,
				tooltip: PSAFS.i18n.text.car.field.label.APPLICATIONFAULTS,
				metadata: metaData.applicationFaults,
				cellTooltip: true,
				filter: {
					listConfig: {
						minWidth: 180
					}
				}
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.CHARGEDBACK,
				tooltip: PSAFS.i18n.text.car.field.label.CHARGEDBACK,
				metadata: metaData.chargedBack,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				}
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.AMOUNT,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.AMOUNT,
				metadata: metaData.amount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.PAYMENTDATE,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.PAYMENTDATE,
				metadata: metaData.paymentDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.car.field.label.PAYMENTNUMBER,
				tooltip: PSAFS.i18n.keys.car.field.tooltip.PAYMENTNUMBER,
				metadata: metaData.paymentNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.TOTALVEHICLECOUNT,
				tooltip: PSAFS.i18n.text.car.field.label.TOTALVEHICLECOUNT,
				metadata: metaData.totalVehicleCount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.car.field.label.ESTIMATEVEHICLECOUNT,
				tooltip: PSAFS.i18n.text.customer.profile.field.label.ESTIMATEVEHICLECOUNT,
				metadata: metaData.estimatedTotalVehicleCount,
				cellTooltip: true
			}),
			infoColumn
		]
	}
});
