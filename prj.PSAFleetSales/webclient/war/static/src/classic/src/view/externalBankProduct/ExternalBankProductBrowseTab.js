/**
 * ExternalBankProduct BrowseTab
 *
 * @author User
 * @since 27-06-2019
 */
Ext.define('PSAFS.view.externalBankProduct.ExternalBankProductBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsExternalBankProductBrowseTab',
	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.ExternalBankProductItemOTOModel',
		'PSAFS.view.externalBankProduct.ExternalBankProductBrowseTabController',
		'PSAFS.view.externalBankProduct.ExternalBankProductBrowseTabViewModel'
	],
	title: PSAFS.i18n.text.PSA_BANK_PRODUKTE,
	viewModel: { type: 'psafsExternalBankProductBrowseTabViewModel' },
	controller: 'psafsExternalBankBrowseTabController',
	items: [{
		xtype: 'bcBrowseGridPanel',
		gridConfig: 'DEFAULT',
		bind: {
			store: '{gridStore}',
			selection: '{selectedRec}'
		},
		columns: function () {
			var metadata = PSAFS.modelGen.system.ExternalBankProductItemOTOModel.metadata;
			var getCol = BC.utils.ClassicGridUtils.getColumnByType;
			return [
				getCol({
					text: PSAFS.i18n.text.BANK_PRODUCT_NUMBER_ANFRAGE_NR_,
					tooltip: PSAFS.i18n.text.BANK_PRODUCT_NUMBER_ANFRAGE_NR_,
					metadata: metadata.bankProductNumber,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.BANK_PRODUCT_CODE_CODE_AKTION,
					tooltip: PSAFS.i18n.text.BANK_PRODUCT_CODE_CODE_AKTION,
					metadata: metadata.bankProductCode,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.BANK_PRODUCT_NAME_BESCHREIBUNG,
					tooltip: PSAFS.i18n.text.BANK_PRODUCT_NAME_BESCHREIBUNG,
					metadata: metadata.bankProductName,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.CAMPAIGN_KAMPAGNE,
					tooltip: PSAFS.i18n.text.CAMPAIGN_KAMPAGNE,
					metadata: metadata.campaignName,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.DEALER_NUMBER_HDL__NR_,
					tooltip: PSAFS.i18n.text.DEALER_NUMBER_HDL__NR_,
					metadata: metadata.dealerNumber,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.CUSTOMER_CONTRACT_USAGE_TYPE_VWT,
					tooltip: PSAFS.i18n.text.CUSTOMER_CONTRACT_USAGE_TYPE_VWT,
					metadata: metadata.customerContractUsageTypes,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.VIN_FAHRGESTELLNUMMER,
					tooltip: PSAFS.i18n.text.VIN_FAHRGESTELLNUMMER,
					metadata: metadata.vin,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.REQUEST_DATE_DATE,
					tooltip: PSAFS.i18n.text.REQUEST_DATE_DATE,
					metadata: metadata.requestDate,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.AMOUNT_VERTRIEBSANTEIL,
					tooltip: PSAFS.i18n.text.AMOUNT_VERTRIEBSANTEIL,
					metadata: metadata.amount,
					format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.INVOICE_DATE_ABRECHNUNGSDATUM,
					tooltip: PSAFS.i18n.text.INVOICE_DATE_ABRECHNUNGSDATUM,
					metadata: metadata.invoiceDate,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.DELETED_GELOSCHT,
					tooltip: PSAFS.i18n.text.DELETED_GELOSCHT,
					metadata: metadata.deleted,
					renderer: function (value) {
						return (value === true || value === "true") ? BC.i18n.text.common.item.trueText.TEXT : '';
					},
					cellTooltip: true
				})
			]
		}
	}]
});
