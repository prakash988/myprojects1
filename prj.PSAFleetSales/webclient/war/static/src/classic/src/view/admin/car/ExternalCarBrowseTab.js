/**
 *
 * @author adam.dressler
 * @since 03.06.2019
 */
Ext.define('PSAFS.view.admin.car.ExternalCarBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsExternalCarBrowseTab',

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.ExternalCarItemOTOModel',
		'PSAFS.view.admin.car.ExternalCarBrowseTabController',
		'PSAFS.view.admin.car.ExternalCarBrowseTabViewModel'
	],

	controller: 'psafsExternalCarBrowseTabController',
	viewModel: {type: 'psafsExternalCarBrowseTabViewModel'},

	title: PSAFS.i18n.text.admin.car.dialog.CAR_DIALOG,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

    items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{externalCarGridStore}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: { requestConfig: { method: 'POST' } },
			flex: 1,
			columns: function () {
				var metaData = PSAFS.modelGen.car.ExternalCarItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.keys.car.field.label.APPLICATIONNUMBER,
						tooltip: PSAFS.i18n.text.car.field.tooltip.APPLICATIONNUMBER,
						metadata: metaData.applicationNumber
					}),
					getCol({
						text: PSAFS.i18n.keys.car.field.label.APPLICATIONSTATE,
						tooltip: PSAFS.i18n.keys.car.field.tooltip.APPLICATIONSTATE,
						metadata: metaData.applicationState
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						tooltip: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						metadata: metaData.customerContractTypeName,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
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
						text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						tooltip: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						metadata: metaData.businessCustomerNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.KUNDE,
						tooltip: PSAFS.i18n.text.KUNDE,
						metadata: metaData.customerName
					}),
					getCol({
						text: PSAFS.i18n.keys.car.field.label.ORDERNUMBER,
						tooltip: PSAFS.i18n.keys.car.field.tooltip.ORDERNUMBER,
						metadata: metaData.orderNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.ORDERDATE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.ORDERDATE,
						metadata: metaData.orderDate
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.PRODUCTIONORDERNUMBER1,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.PRODUCTIONORDERNUMBER1,
						metadata: metaData.productionOrderNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.SALESCONTRACTNUMBER,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.SALESCONTRACTNUMBER,
						metadata: metaData.salesContractNumber
					}),
					getCol({
						text: PSAFS.i18n.keys.car.field.label.SALESCONTRACTDATUM,
						tooltip: PSAFS.i18n.keys.car.field.tooltip.SALESCONTRACTDATUM,
						metadata: metaData.salesContractDate
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.REGISTRATIONDATE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.REGISTRATIONDATE,
						metadata: metaData.registrationDate
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.VIN,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.VIN,
						metadata: metaData.vin
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARLINECODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARLINECODE,
						metadata: metaData.carLineCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARLINENAME,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARLINENAME,
						metadata: metaData.carLineName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARBODYCODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARBODYCODE,
						metadata: metaData.carBodyCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARDESIGNCODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARDESIGNCODE,
						metadata: metaData.carDesignCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARENGINETYPE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARENGINETYPE,
						metadata: metaData.carEngineType
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARGEARTYPE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARGEARTYPE,
						metadata: metaData.carGearType
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARCOUNTRYCODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARCOUNTRYCODE,
						metadata: metaData.carCountryCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARCUSTOMERSEGMENT,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARCUSTOMERSEGMENT,
						metadata: metaData.carCustomerSegment
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARMODELYEAR,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARMODELYEAR,
						metadata: metaData.carModelYear
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARMODELYEARVERSION,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARMODELYEARVERSION,
						metadata: metaData.carModelYearVersion
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARMODELVERSION,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARMODELVERSION,
						metadata: metaData.carModelVersion
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CAREXTERNALEQUIPMENT,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CAREXTERNALEQUIPMENT,
						metadata: metaData.carExternalEquipment
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CAREXTERNALEQUIPMENTNAME,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CAREXTERNALEQUIPMENTNAME,
						metadata: metaData.carExternalEquipmentName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.PRODUCTIONORDERNUMBER,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.PRODUCTIONORDERNUMBER,
						metadata: metaData.carExternalColourCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CAREXTERNALCOLOURNAME,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CAREXTERNALCOLOURNAME,
						metadata: metaData.carExternalColourName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARINTERNALEQUIPMENT,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARINTERNALEQUIPMENT,
						metadata: metaData.carInternalEquipment
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARINTERNALEQUIPMENTNAME,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARINTERNALEQUIPMENTNAME,
						metadata: metaData.carInternalEquipmentName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARINTERNALCOLOURCODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARINTERNALCOLOURCODE,
						metadata: metaData.carInternalColourCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARINTERNALCOLOURNAME,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARINTERNALCOLOURNAME,
						metadata: metaData.carInternalColourName
					}),
					getCol({
						text: PSAFS.i18n.text.ENERGIE__AO_,
						tooltip: PSAFS.i18n.text.ENERGIE__AO_,
						metadata: metaData.carFuelCode
					}),
					getCol({
						text: PSAFS.i18n.text.TAX__AO_,
						tooltip: PSAFS.i18n.text.TAX__AO_,
						metadata: metaData.carTaxCode
					}),
					getCol({
						text: PSAFS.i18n.text.KATEGORIE__AO_,
						tooltip: PSAFS.i18n.text.KATEGORIE__AO_,
						metadata: metaData.carUtilizationCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.LCDVCODE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.LCDVCODE,
						metadata: metaData.lcdvCode
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CARLICENCEPLATE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CARLICENCEPLATE,
						metadata: metaData.carLicencePlate
					}),
					getCol({
						text: BC.i18n.Localizator.createKey('PSAFS.i18n', '$$admin.car.field.label.CUSTOMERCONTRACTUSAGETYPE||Verwendungstyp#'),
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERCONTRACTUSAGETYPE,
						metadata: metaData.customerContractUsageType
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERCARETYPE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERCARETYPE,
						metadata: metaData.customerCareType
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERSALUTATIONTYPE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERSALUTATIONTYPE,
						metadata: metaData.customerSalutationType
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERNAME1,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERNAME1,
						metadata: metaData.customerName1
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERNAME2,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERNAME2,
						metadata: metaData.customerName2
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERSTREETANDNUMBER,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERSTREETANDNUMBER,
						metadata: metaData.customerStreetAndNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERSTREETANDNUMBER2,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERSTREETANDNUMBER2,
						metadata: metaData.customerStreetAndNumber2
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERCITY,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERCITY,
						metadata: metaData.customerCity
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERZIP,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERZIP,
						metadata: metaData.customerZip
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERREGION,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERREGION,
						metadata: metaData.customerRegion
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERCOUNTRY,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERCOUNTRY,
						metadata: metaData.customerCountry
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERPHONE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERPHONE,
						metadata: metaData.customerPhone
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.CUSTOMERBIRTHDAY,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.CUSTOMERBIRTHDAY,
						metadata: metaData.customerBirthday
					}),
					getCol({
						text: PSAFS.i18n.keys.dealer.field.label.DEALERNUMBER,
						tooltip: PSAFS.i18n.keys.car.field.tooltip.DEALERNUMBER,
						metadata: metaData.dealerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.DEALERSUBSIDIARYNUMBER,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.DEALERSUBSIDIARYNUMBER,
						metadata: metaData.dealerSubsidiaryNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.SALESMANNUMBER,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.SALESMANNUMBER,
						metadata: metaData.salesmanNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.car.field.label.EXPORTDATE,
						tooltip: PSAFS.i18n.text.admin.car.field.tooltip.EXPORTDATE,
						metadata: metaData.exportDate
					})
				]
			}  //columns end
		}
	]
});
