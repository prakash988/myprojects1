/**
 * SalesRegistrationRecapitulationDialog
 *
 * @author petr.darbujan
 * @since 21.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationRecapitulationDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSalesRegistrationRecapitulationDialog',

	requires: [
		'BC.utils.ComponentConstants',
		'Ext.field.Display',
		'Ext.util.Format',
		'SDSC.i18n'
	],

	viewModel: {
		data: {
			/** @type {SDSC.sales.SaleRegistrationInfoOTO} */
			saleRegistration: null
		}
	},

	title: SDSC.i18n.text.FAHRZEUG_MIT_KORREKTER_VERKAUFERNUMMER_GEWERTET,

	listeners: {
		show: function (sender) {
			sender.getParent().hide();
		}
	},

	buttons: [
		{
			xtype: 'button',
			text: 'OK',
			ui: 'action round grey',
			handler: function (button) {
				var dialog = button.up('sdscSalesRegistrationRecapitulationDialog');
				dialog.getParent().destroy();
			}
		}
	],

	padding: 10,
	width: 560,

	defaults: {
		xtype: 'displayfield',
		bodyAlign: 'start',
		labelAlign: 'left',
		labelWidth: 200,
		defaultBindProperty: 'value'
	},
	items: [
		{
			xtype: 'component',
			html: SDSC.i18n.text.FOLGENDES_FAHRZEUG_HABEN_SIE_FUR_SICH_IM_VERKAUFERCLUB_REGISTRIERT_
		},
		{
			label: SDSC.i18n.text.N_G,
			bind: '{saleRegistration.carType.text}'
		},
		{
			label: SDSC.i18n.text.KOMMISSIONS_NR_,
			bind: '{saleRegistration.commissionNumber}'
		},

		{
			label: SDSC.i18n.text.KOMMISSIONS_JAHR_,
			bind: '{saleRegistration.commissionYear}'
		},
		{
			label: SDSC.i18n.text.KUNDE,
			bind: '{saleRegistration.customerName}'
		},
		{
			label: SDSC.i18n.text.KUNDEN__KATEGORIE,
			bind: '{saleRegistration.customerCategory}'
		},
		{
			label: SDSC.i18n.text.FAHRGESTELL_NR_,
			bind: '{saleRegistration.vinNumber}'
		},
		{
			label: SDSC.i18n.text.MODELL,
			bind: '{saleRegistration.carModelCode}'
		},
		{
			label: SDSC.i18n.text.AUFTRAGSDATUM,
			bind: '{saleRegistration.sellingDate}',
			renderer: function (value) {
				return Ext.Date.format(value, BC.utils.ComponentConstants.dateFormat.dateOnly);
			}
		},
		{
			label: SDSC.i18n.text.AK_DATUM,
			bind: '{selectedSaleItem.sellingDate}',
			renderer: function (value) {
				return Ext.Date.format(value, BC.utils.ComponentConstants.dateFormat.dateOnly);
			}
		},
		{
			label: SDSC.i18n.text.UPE__NETTO_,
			bind: '{selectedSaleItem.upe}',
			renderer: function (value) {
				return Ext.util.Format.number(value, BC.utils.ComponentConstants.numberFormat.decimalEuro);
			}
		},
		{
			xtype: 'component',
			html: SDSC.i18n.text.SUPER__FUR_DIESES_FAHRZEUG_WURDE_VON_IHRER_DISPO_DIE_VERKAUFERNUMMER_KORREKT_HINTERLEGT_
		},
		{
			xtype: 'component',
			html: SDSC.i18n.text.UNSER_TIPP__WAHLEN_SIE_IHR_FAHRZEUG_DEMNACHTS_EINFACH_UBER_DIE_LISTE_AUS_
		}
	]
});
