/**
 * SalesRegistrationFindDialog
 *
 * @author petr.darbujan
 * @since 26.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationSearchDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSalesRegistrationSearchDialog',

	requires: [
		'BC.field.KeyValueCombo',
		'BC.field.NumberField',
		'BC.field.TextField',
		'BC.i18n',
		'BC.store.YearStore',
		'Ext.field.Radio',
		'Ext.form.Panel',
		'Ext.layout.HBox',
		'Ext.field.InputMask',  //already used
		'SDSC.i18n'
	],

	controller: /*  */ 'sdscSalesRegistrationSearchDialogController',
	viewModel: { type: 'sdscSalesRegistrationSearchDialogViewModel' },

	title: SDSC.i18n.text.SUCHEN_NACH,

	buttons: [
		{
			xtype: 'button',
			text: SDSC.i18n.text.SUCHE,
			handler: 'onSave',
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

	items: [
		{
			xtype: 'formpanel',
			items: [
				{
					bind: {
						html: '{infoMsg}'
					}
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					margin: 10,
					items: [
						{
							xtype: 'radiofield',
							name: 'SaleRegistrationType',
							value: SDSC.EnumMetadata.sale.SaleRegistrationSearchType.constants.COMMISSION_NUMBER.name,
							labelCls: 'x-label-el align-radio-label-middle',
							width: 250,
							bodyAlign: 'start',
							boxLabel: SDSC.i18n.text.KOMMISSIONS_NUMMER__JAHR,
							listeners: {
								change: 'onSaleRegistrationTypeCommissionNumberChange'
							}
						},
						{
							xtype: 'bcNumberField',
							reference: 'commissionNumber',
							name: 'commissionNumber',
							required: true,
							disabled: true,
							minValue: 100000,
							maxValue: 999999,
							margin: '0 10',
							width: 120
						},
						{
							xtype: 'bcKeyValueCombo',
							reference: 'commissionYear',
							name: 'commissionYear',
							forceSelection: true,
							required: true,
							store: {
								type: 'bcYearStore',
								minYear: new Date().getFullYear() - 10,
								maxYear: new Date().getFullYear()
							},
							editable: false,
							disabled: true,
							width: 120
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					margin: 10,
					items: [
						{
							xtype: 'radiofield',
							name: 'SaleRegistrationType',
							value: SDSC.EnumMetadata.sale.SaleRegistrationSearchType.constants.VIN.name,
							labelCls: 'x-label-el align-radio-label-middle',
							boxLabel: SDSC.i18n.text.FAHRGESTELLNUMMER,
							bodyAlign: 'start',
							width: 250,
							listeners: {
								change: 'onSaleRegistrationTypeCommissionYearChange'
							}
						},
						{
							xtype: 'bcTextField',
							reference: 'vin',
							name: 'vin',
							required: true,
							disabled: true,
							inputMask: '*****************',
							margin: '0 10',
							width: 250
						}
					]
				}
			]
		}
	]
});
