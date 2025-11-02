/**
 * CompetitionSaleRegistrationListWidget
 *
 * @author Sreeraj Rajappan
 * @since 23-01-2019
 */
Ext.define('SDSC.community.widgets.competition.SalesmanSaleRegistrationListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscSalesmanSaleRegistrationListWidget',

	requires: [
		'BC.field.KeyValueCombo',
		'BC.field.LocalizedEnumCombo',
		'BC.grid.Grid',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.layout.HBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.sales.SaleRegistrationItemOTOModel'
	],

	viewModel: { type: 'sdscSalesmanSaleRegistrationListWidgetViewModel' },
	controller: 'sdscSalesmanSaleRegistrationListWidgetController',

	listeners: {
		refresh: 'onRefresh'
	},

	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{saleRegistrationListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.competition.SalesmanSaleRegistrationListWidget | Ext.Container} widget
			 * @param {Ext.Tool} tool
			 */
			handler: function (widget, tool) {
				if (!tool.toolMenu) {
					tool.toolMenu = widget.add({
						xtype: 'menu',
						items: [{
							text: SDSC.i18n.text.DATENEXPORT,
							cls: 'pop-up-menu-button',
							iconCls: 'x-far fa-file-excel',
							handler: function () {
								var grid = widget.down('bcGrid');
								grid.doExport();
							}
						}]
					});
				}
				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],

	title: SDSC.i18n.text.VERKAUFE_MELDEN1,

	flex: { grow: 1 },

	items: [
		{
			xtype: 'component',
			html: SDSC.i18n.text.VERKAUFE_AUS_INAKTIVEN_BENUTZERKONTEN_WERDEN_NICHT_ANGEZEIGT_,
			padding: '5 20',
			hidden: true,
			bind: {
				permissionLevel: '{uerAccountGroupExistenceNotificationViewingPermissionLevel}'
			},
		},
		{
			xtype: 'component',
			cls: 'section-separator',
			hidden: true,
			bind: {
				permissionLevel: '{uerAccountGroupExistenceNotificationViewingPermissionLevel}'
			},
		},
		{
			xtype: 'container',
			cls: 'default-margin-tlr',
			layout: {
				type: 'hbox'
			},
			items: [
				{
					flex: { grow: 1 }
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.FAHRZEUG_SUCHEN,
					handler: function (button) {
						var dialog = button.up('sdscSalesmanSaleRegistrationListWidget').getSalesRegistrationSearchDialog();

						dialog.show();
					},
					bind: {
						permissionLevel: '{saleRegistrationSearchingPermissionLevel}'
					},
					hidden: true,
					cls: 'default-button-margin-left',
					ui: 'action round large'
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.WEITEREN_VERKAUF_MELDEN,
					handler: function (button) {
						var dialog = button.up('sdscSalesmanSaleRegistrationListWidget').getSalesRegistrationDialog();
						dialog.show();
					},
					bind: {
						permissionLevel: '{saleRegistrationCreationPermissionLevel}'
					},
					hidden: true,
					cls: 'default-button-margin-left',
					ui: 'action round large'
				}
			]
		},
		{
			xtype: 'component',
			html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE,
			bind: {
				hidden: '{isSalesRatingFiltersHidden}'
			},
			padding: '8 20'
		},
		{
			xtype: 'container',
			layout: {
				type: 'hbox'
			},
			hidden: false,
			cls: 'default-margin-lrb',
			bind: {
				hidden: '{isSalesRatingFiltersHidden}'
			},
			items: [
				{
					xtype: 'bcKeyValueCombo',
					reference: 'filterYear',
					labelAlign: 'left',
					labelWidth: 50,
					forceSelection: true,
					addEmptyValue: true,
					value: '',
					store: {
						type: 'bcYearStore',
						minYear: new Date().getFullYear() - 10,
						maxYear: new Date().getFullYear(),
						addEmptyValue: true,
						emptyValueText: SDSC.i18n.text.ALLE_JAHRE,
						emptyValueField: BC.modelGen.KeyValueOTOModel.metadata.text.name
					},
					editable: false,
					width: 160,
					bind: {
						value: '{year}'
					}
				},
				{
					xtype: 'bcLocalizedEnumCombo',
					reference: 'salesRatingFilterTypeCombo',
					valueField: BC.modelGen.KeyValueOTOModel.metadata.id.name,
					displayField: BC.modelGen.KeyValueOTOModel.metadata.text.name,
					enumName: SDSC.EnumMetadata.sale.SaleRegistrationFilterType.systemName,
					autoLoadOnValue: true,
					cls: 'default-button-margin-left',
					labelAlign: 'left',
					labelWidth: 140,
					width: 360,
					forceSelection: true,
					bind: {
						value: '{saleRegistrationFilterType}'
					}
				},
				{
					flex: 1
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.FILTER_ANWENDEN,
					handler: 'onExecuteFilter',
					ui: 'action round small'
				},
				{
					xtype: 'button',
					text: SDSC.i18n.text.FILTER_ZURUCKSETZEN,
					handler: 'onResetFilter',
					ui: 'action round small',
					cls: 'default-button-margin-left'
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			ui: 'seasc-grid',
			cls: 'competition-ranking-grid',
			listeners: {
				refresh: 'refreshRows',
				columnsort: 'refreshRows',
				updatedata: 'refreshRows',
				// childtap: 'onSaleRegistrationItemClick',
			},


			selectable: {
				rows: false
			},

			flex: 1,
			minHeight: 100,
			columnMenu: null,
			bind: {
				store: '{saleRegistrationListStore}',
				selection: '{selectedRecord}',
				requestConfig: '{requestConfig}'
			},

			columns: function () {
				var metaData = SDSC.modelGen.sales.SaleRegistrationItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.N_G,
						dataIndex: metaData.carType.name,
						width: 60,
						renderer: 'keyValueRenderer'
					},
					{
						text: SDSC.i18n.text.KOM__NR_,
						dataIndex: metaData.commissionNumber.name,
						width: 85
					},
					{
						text: SDSC.i18n.text.KOM__JHR_,
						dataIndex: metaData.commissionYear.name,
						width: 92
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEMELDET,
						dataIndex: metaData.registrationDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.KUNDE,
						dataIndex: metaData.customerName.name,
						flex: 1
					},
					{
						text: SDSC.i18n.text.KUNDENK,
						dataIndex: metaData.customerCategory.name,
						width: 100
					},
					{
						text: SDSC.i18n.text.FGN,
						dataIndex: metaData.vin.name,
						flex: 2
					},
					{
						text: SDSC.i18n.text.MODELL,
						dataIndex: metaData.carModelCode.name,
						width: 80
					},
					{
						text: SDSC.i18n.text.community.widgets.competition.SalesmanSaleRegistrationListWidget.column.CARBRAND,
						dataIndex: metaData.carBrand.name,
						width: 80,
						renderer: 'keyValueRenderer'
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.AUFTRAGSD,
						dataIndex: metaData.sellingDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.AK_DATUM_,
						dataIndex: metaData.saleReportingDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.UPE,
						dataIndex: metaData.upe.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						width: 50,
						align: 'center',
						hidden: true,
						bind: {
							hidden: '{isActionColumnHidden}'
						},
						cell: {
							tools: [
								{
									type: 'ellipsis-h',
									handler: 'onGridCellMenuTap'
								}
							]
						}
					}
				]
			}()
		}
	],

	/**
	 * @param {SDSC.sales.SaleRegistrationListContextDataOTO}newData
	 */
	updateWidgetContextData: function (newData) {
		if (newData) {
			var vm = this.getViewModel();
			vm.set('saleRegistrationId', newData.saleRegistrationId || null);
			vm.set('year', newData.year || null);
			vm.set('saleRegistrationFilterType', newData.saleRegistrationFilterType.id || SDSC.EnumMetadata.sale.SaleRegistrationFilterType.constants.ALL_SALES.name);
		}
	},

	/**
	 * @private
	 */
	salesRegistrationDialog: null,

	getSalesRegistrationDialog: function () {
		if (!this.salesRegistrationDialog || this.salesRegistrationDialog.isDestroyed) {
			this.salesRegistrationDialog = this.add(this.lazyItems['salesRegistrationDialog']);
		}
		return this.salesRegistrationDialog;
	},

	/**
	 * @private
	 */
	salesRegistrationFindDialog: null,

	getSalesRegistrationSearchDialog: function () {
		if (!this.salesRegistrationSearchDialog || this.salesRegistrationSearchDialog.isDestroyed) {
			this.salesRegistrationSearchDialog = this.add(this.lazyItems['salesRegistrationFindDialog']);
		}
		return this.salesRegistrationSearchDialog;
	},

	lazyItems: {
		salesRegistrationDialog: {
			xtype: 'sdscSalesRegistrationDialog',
			listeners: {
				salesregistrationcreated: 'onSalesRegistrationCreated'
			}
		},
		salesRegistrationFindDialog: {
			xtype: 'sdscSalesRegistrationSearchDialog',
			listeners: {
				recordposition: 'onSalesRegistrationCreated'
			}
		}
	}
});
