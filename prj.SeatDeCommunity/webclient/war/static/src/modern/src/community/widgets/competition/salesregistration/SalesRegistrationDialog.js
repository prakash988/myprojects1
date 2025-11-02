/**
 * SalesRegistrationDialog
 *
 * @author petr.darbujan
 * @since 18.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSalesRegistrationDialog',

	requires: [
		'BC.EnumMetadata',
		'BC.field.KeyValueCombo',
		'BC.field.NumberField',
		'BC.field.TextField',
		'BC.grid.Grid',
		'BC.i18n',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'EXT.i18n.Localizator',
		'Ext.Toast',
		'Ext.field.Display',
		'Ext.field.Radio',
		'Ext.form.Panel',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.sales.AvailableSaleItemTOModel',
		'SDSC.utils.gridUtils'
	],

	controller: /*  */ 'sdscSalesRegistrationDialogController',
	viewModel: { type: 'sdscSalesRegistrationDialogViewModel' },

	title: SDSC.i18n.text.VERKAUF_ERFASSEN,

	listeners: {
		painted: 'onDialogInit'
	},

	buttons: [
		{
			xtype: 'button',
			text: BC.i18n.text.common.btn.save.LABEL,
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

	width: 910,
	height: 620,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	items: [
		{
			xtype: 'formpanel',
			items: [{
				xtype: 'radiofield',
				name: 'saleRegistrationType',
				value: SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_SALESMAN_CAR.name,
				labelCls: 'align-radio-label-middle',
				style: 'color: red',
				bodyAlign: 'start',
				checked: true,
				width: '100%',
				margin: 10,
				listeners: {
					change: 'onSaleRegistrationTypNadinChange'
				},
				bind: {
					boxLabel: '{salesmanNadinRadioLabel}'
				}
			}, {
				xtype: 'radiofield',
				name: 'saleRegistrationType',
				value: SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_DEALER_CAR.name,
				labelCls: 'x-label-el align-radio-label-middle',
				bodyAlign: 'start',
				width: '100%',
				margin: '20 10 20 10',
				flex: 1,
				listeners: {
					change: 'onSaleRegistrationTypeNadinDealerChange'
				},
				bind: {
					boxLabel: '{dealerNadinRadioLabel}'
				}
			}, {
				xtype: 'radiofield',
				name: 'saleRegistrationType',
				value: SDSC.EnumMetadata.sale.SaleRegistrationType.constants.MANUAL.name,
				labelCls: 'x-label-el align-radio-label-middle',
				width: '100%',
				margin: 10,
				bodyAlign: 'start',
				boxLabel: SDSC.i18n.text.BESTELLUNG_IST_DEM_VERKAUFERCLUBNOCH_NICHT_BEKANNT__GEBEN_SIEBITTEKOMMISSIONS_NR__UND_JAHR_DER_KOMMISSIONIERUNG_ODER__BR__ALTERNATIV_DIE_FAHRZEUG_IDENTIFIZIERUNGSNUMMER_AN_,
				listeners: {
					change: 'onSaleRegistrationTypeCommissionNumberChange'
				}
			}, {
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				margin: '30 10 10 10',
				bind: {
					hidden: '{manualSelectionHidden}'
				},
				items: [{
					xtype: 'bcNumberField',
					reference: 'commissionNumber',
					name: 'commissionNumber',
					placeholder: SDSC.i18n.text.KOM_NR_,
					minValue: 100000,
					maxValue: 999999,
					required: true,
					disabled: true,
					margin: '0 20',
					width: 120,
					listeners: {
						change: 'onCommissionChange'
					}
				}, {
					xtype: 'bcKeyValueCombo',
					reference: 'commissionYear',
					name: 'commissionYear',
					placeholder: SDSC.i18n.text.JAHR,
					forceSelection: true,
					required: true,
					clearable: true,
					editable: false,
					disabled: true,
					store: {
						type: 'bcYearStore',
						minYear: new Date().getFullYear() - 10,
						maxYear: new Date().getFullYear()
					},
					width: 120,
					listeners: {
						change: 'onCommissionChange'
					}
				}, {
					xtype: 'displayfield',
					bodyAlign: 'center',
					margin: '0 30 0 30',
					value: SDSC.i18n.text.ODER
				}, {
					xtype: 'bcTextField',
					reference: 'vin',
					vin: 'vin',
					placeholder: SDSC.i18n.text.FAHRZEUG_IDENTIFIZIERUNGSNUMMER__VIN_,
					inputMask: '*****************',
					required: true,
					disabled: true,
					width: 320,
					listeners: {
						change: 'onVinChange'
					}
				}
				]
			}]
		}, {
			html: SDSC.i18n.text.FAHRZEUG_AUSWAHLEN_UND_MIT__SPEICHERN__BESTATIGEN,
			margin: '0 10 10 10',
			bind: {
				hidden: '{!manualSelectionHidden}'
			},
		},
		{
			xtype: 'bcGrid',
			ui: 'seasc-grid',
			columnMenu: null,
			flex: 1,
			listeners: {
				select: 'onGridRowSelect',
				itemDelete: 'onItemDelete'
			},
			bind: {
				store: '{activeSaleListStore}',
				hidden: '{!manualSelectionHidden}'
			},
			columns: [
				{
					text: SDSC.i18n.text.KOM__NR_,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.commissionNumber.name,
					width: 80
				},
				{
					text: SDSC.i18n.text.KOM__JHR_,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.commissionYear.name,
					width: 80
				},
				{
					text: SDSC.i18n.text.KUNDE,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.customerName.name,
					flex: 1
				},
				{
					text: SDSC.i18n.text.KUNDENK_,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.customerCategory.name,
					width: 100
				},
				{
					text: SDSC.i18n.text.FGN,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.vin.name,
					width: 120
				},
				{
					text: SDSC.i18n.text.MODELL,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.carModelCode.name,
					width: 80
				},
				{
					text: SDSC.i18n.text.community.widgets.competition.salesregistration.SalesRegistrationDialog.column.CARBRAND,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.carBrand.name,
					width: 80,
					renderer: 'keyValueRenderer'
				},
				{
					xtype: 'datecolumn',
					text: SDSC.i18n.text.AUFTRAGSD_,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.sellingDate.name,
					format: BC.utils.ComponentConstants.dateFormat.dateOnly,
					width: 100
				},
				{
					xtype: 'numbercolumn',
					text: SDSC.i18n.text.UPE,
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.upe.name,
					format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
					width: 120
				},

				SDSC.utils.gridUtils.getNavigationCellIcon({
					dataIndex: SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.availableSaleDeletionPermissionLevel.name,
					iconClsBindDescriptor: 'x-fal fa-trash base-font-size',
					isPressed: 'false',
					gridEvent: 'itemDelete'
				})
			]
		}
	],

	/**
	 * @private
	 */
	salesRegistrationConfirmationDialog: null,

	getSalesRegistrationConfirmationDialog: function () {
		if (!this.salesRegistrationConfirmationDialog || this.salesRegistrationConfirmationDialog.isDestroyed) {
			this.salesRegistrationConfirmationDialog = this.add(this.lazyItems[0]);
		}
		return this.salesRegistrationConfirmationDialog;
	},
	lazyItems: [
		{
			xtype: 'sdscSalesRegistrationConfirmationDialog',
			lazyConfigName: 'salesRegistrationConfirmationDialog'
		}
	],

	/**
	 *
	 * @param {SDSC.sales.SaleRegistrationInfoOTO} saleRegistration
	 */
	showSalesRegistrationRecapitulationDialog: function (saleRegistration) {
		var dialog = this.add({
			xtype: 'sdscSalesRegistrationRecapitulationDialog',
			viewModel: {
				data: {
					saleRegistration: saleRegistration
				}
			}
		});
		dialog.show();
	}

});
