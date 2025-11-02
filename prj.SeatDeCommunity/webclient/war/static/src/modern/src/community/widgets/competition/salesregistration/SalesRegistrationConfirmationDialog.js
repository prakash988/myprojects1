/**
 * SalesRegistrationConfirmationDialog - fragment of SalesRegistrationDialog
 *
 * @author petr.darbujan
 * @since 19.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationConfirmationDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSalesRegistrationConfirmationDialog',

	requires: [
		'BC.i18n',
		'BC.utils.ComponentConstants',
		'Ext.field.Display',
		'Ext.util.Format',
		'SDSC.i18n'
	],


	title: SDSC.i18n.text.FAHRZEUGAUSWAHL_BESTATIGEN,

	buttons: [
		{
			xtype: 'button',
			text: BC.i18n.text.common.btn.save.LABEL,
			handler: 'onSalesRegistrationConfirmation',
			ui: 'action round',
			margin: '0 8',
			bind: {
				disabled: '{!saveButtonEnabled}'
			}
		},
		{
			xtype: 'button',
			text: BC.i18n.text.common.btn.cancel.LABEL,
			ui: 'action round grey',
			handler: function (button) {
				button.up('bcDialogWindow').destroy();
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
			html: SDSC.i18n.text.SIND_SIE_SICHER__DAS_FOLGENDE_FAHRZEUG_FUR_SICH_IM_VERKAUFER_CLUB_VEREINNAHMEN_MOCHTEN_
		},
		{
			label: SDSC.i18n.text.N_G,
			bind: '{selectedSaleItem.carType.text}'
		},
		{
			label: SDSC.i18n.text.KOMMISSIONS_NR_,
			bind: '{selectedSaleItem.commissionNumber}'
		},

		{
			label: SDSC.i18n.text.KOMMISSIONS_JAHR_,
			bind: '{selectedSaleItem.commissionYear}'
		},
		{
			label: SDSC.i18n.text.KUNDE,
			bind: '{selectedSaleItem.customerName}'
		},
		{
			label: SDSC.i18n.text.KUNDEN__KATEGORIE,
			bind: '{selectedSaleItem.customerCategory}'
		},
		{
			label: SDSC.i18n.text.FAHRGESTELL_NR_,
			bind: '{selectedSaleItem.vinNumber}'
		},
		{
			label: SDSC.i18n.text.MODELL,
			bind: '{selectedSaleItem.carModelCode}'
		},
		{
			label: SDSC.i18n.text.AUFTRAGSDATUM,
			bind: '{selectedSaleItem.sellingDate}',
			renderer: function (value) {
				return Ext.Date.format(value, BC.utils.ComponentConstants.dateFormat.dateOnly);
			}
		},
		{
			label: SDSC.i18n.text.UPE__NETTO_,
			bind: '{selectedSaleItem.upe}',
			renderer: function(value){
				return Ext.util.Format.number(value, BC.utils.ComponentConstants.numberFormat.decimalEuro);
			}
		}
	]
});
