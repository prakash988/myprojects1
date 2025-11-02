/**
 * PrizeList Widget
 *
 * @author priyanka.khatawate
 * @since 27-05-2019
 */

Ext.define('SDSC.community.widgets.prize.PrizeListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscPrizeListWidget',

	requires: [
		'BC.Button',
		'BC.field.KeyValueCombo',
		'BC.grid.Grid',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Boolean',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.prize.PrizeItemOTOModel'
	],

	uses: [
		'BC.component.DialogWindow',
		'BC.field.FileUploadField',
		'BC.form.FormPanel'
	],


	controller: 'sdscPrizeListWidgetController',
	viewModel: 'sdscPrizeListWidgetViewModel',

	getPrizeModificationDialog: function () {
		if (!this.prizeModificationDialog || this.prizeModificationDialog.isDestroyed) {
			this.prizeModificationDialog = this.add({
				xtype: 'sdscPrizeModificationDialog',
				listeners: {
					recordposition: 'onPrizeModificationCreated'
				}
			});
		}
		return this.prizeModificationDialog;
	},
	getPrizeImportDialog: function () {
		if (!this.prizeImportDialog || this.prizeImportDialog.isDestroyed) {
			this.prizeImportDialog = this.add({
				xtype: 'bcDialogWindow',
				width: 500,
				title: SDSC.i18n.text.GEWINNE_IMPORT,
				viewModel: {
					data: {
						document: null
					}
				},
				items: [{
					xtype: 'bcFormPanel',
					flex: 1,
					buttons: [
						BC.Button.createButtonImport({
							ui: 'action round',
							margin: '0 10 0 0',
							disabled: true,
							bind: {
								disabled: '{!document}'
							},
							handler: function () {
								this.lookupController().onPrizeImport();
							}
						}),
						BC.Button.createButtonCancel({
							ui: 'grey round',
							handler: function () {
								this.up('bcDialogWindow').destroy();
							}
						})
					],
					items: [{
						xtype: 'bcFileUploadField',
						bind: {
							value: '{document}'
						}
					}]
				}
				]
			});
		}
		return this.prizeImportDialog;


	},
	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{prizeListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.prize.PrizeListWidget | Ext.Container} widget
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
							bind: {
								permissionLevel: '{prizeListExportPermissionLevel}'
							},
							handler: function () {
								var grid = widget.down('bcGrid');
								grid.doExport();
							}
						}, {
							text: SDSC.i18n.text.GEWINNE_IMPORT,
							cls: 'pop-up-menu-button icon-left',
							iconCls: 'x-far fa-file-import',
							bind: {
								permissionLevel: '{prizeImportPermissionLevel}'
							},
							handler: function () {
								var dlg = widget.getPrizeImportDialog();
								dlg.show();
							}
						}]
					});
				}
				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],

	title: SDSC.i18n.text.GEWINNUBERSICHT_ALLER_TEILNEHMER,
	listeners: {
		refresh: 'onRefresh'
	},
	layout: {
		type: 'vbox'
	},
	items: [{
		xtype: 'component',
		cls: 'default-margin-tlr',
		html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE,
		padding: '8 5'
	}, {
		xtype: 'container',
		layout: {
			type: 'hbox'
		},
		cls: 'default-margin-lrb',
		items: [{
			xtype: 'bcKeyValueCombo',
			labelAlign: 'left',
			labelWidth: 50,
			forceSelection: true,
			addEmptyValue: true,
			value: '',
			store: {
				type: 'bcYearStore',
				minYear: new Date(2017),
				maxYear: new Date().getFullYear() + 1,
				addEmptyValue: true,
				emptyValueText: SDSC.i18n.text.ALLE_JAHRE,
				emptyValueField: BC.modelGen.KeyValueOTOModel.metadata.text.name
			},
			editable: false,
			width: 160,
			bind: {
				value: '{year}'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			cls: 'default-button-margin-left',
			width: 150,
			labelWidth: 50,
			forceSelection: true,
			addEmptyValue: true,
			editable: false,
			bind: {
				store: '{activeFilterStore}',
				value: '{active}'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			cls: 'default-button-margin-left',
			width: 250,
			labelWidth: 50,
			queryParam: 'searchPattern',
			placeholder: SDSC.i18n.text.VERKAUFER_AUSWAHLEN,
			forceSelection: true,
			minChars: 2,
			bind: {
				store: '{salesmanStore}',
				selection: '{salesmanSelection}'
			}
		}, {
			flex: 1
		}, {
			xtype: 'button',
			text: SDSC.i18n.text.FILTER_ANWENDEN,
			handler: 'onExecuteFilter',
			ui: 'action round small'
		}, {
			xtype: 'button',
			text: SDSC.i18n.text.FILTER_ZURUCKSETZEN,
			handler: 'onResetFilter',
			ui: 'action round small',
			cls: 'default-button-margin-left'
		}]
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
			//infinite: false,
			columnMenu: null,
			bind: {
				store: '{prizeListStore}',
				selection: '{selectedRecord}'
			},
			itemConfig: {
				viewModel: true
			},
			columns: function () {
				var metaData = SDSC.modelGen.prize.PrizeItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.JAHR,
						dataIndex: metaData.prizeAvailableYear.name,
						width: 60
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEW_AM,
						tooltip: SDSC.i18n.text.GEWONNEN_AM,
						dataIndex: metaData.wonAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.GEWONNEN_VON,
						dataIndex: metaData.wonByUserName.name,
						flex: { grow: 2 }
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ABG_AM,
						tooltip: SDSC.i18n.text.ABGELEHNT_AM,
						dataIndex: metaData.refusedAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.ABGELEHNT_VON,
						dataIndex: metaData.refusedByUserName.name,
						flex: { grow: 2 }
					},
					{
						xtype: 'booleancolumn',
						text: SDSC.i18n.text.PREIS_AKTIV,
						trueText: SDSC.i18n.text.KEY103,
						falseText: SDSC.i18n.text.KEY192,
						dataIndex: metaData.active.name,
						width: 90
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.DAT_GWZW,
						tooltip: SDSC.i18n.text.DATUM_GEWINNZUWEISUNG,
						dataIndex: metaData.prizeAvailableAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.BEZEICHNUNG,
						tooltip: SDSC.i18n.text.GEWINNBEZEICHNUNG,
						dataIndex: metaData.prizeName.name,
						width: 130
					},
					{
						text: SDSC.i18n.text.ANZAHL,
						tooltip: SDSC.i18n.text.ANZAHL_ANGENOMMEN,
						dataIndex: metaData.count.name,
						width: 70
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.EINZ_WERT,
						tooltip: SDSC.i18n.text.EINZELWERT__BRUTTO_,
						dataIndex: metaData.price.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 100
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.GES_WERT,
						tooltip: SDSC.i18n.text.GESAMTWERT__BRUTTO_,
						dataIndex: metaData.totalPrice.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 100
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ABL_FRIST,
						tooltip: SDSC.i18n.text.ABLEHNUNGSFRIST,
						dataIndex: metaData.refusalDeadline.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly + '  ' + BC.utils.ComponentConstants.dateFormat.timeWithoutSeconds,
						width: 140
					},
					{
						text: SDSC.i18n.text.BEGRUNDUNG_DER_BEARBEITUNG,
						dataIndex: metaData.description.name,
						width: 230
					},
					{
						text: SDSC.i18n.text.DOKUMENTE,
						dataIndex: metaData.documentAttached.name,
						width: 120,
						align: 'center',
						cell: {
							tools: [{
								type: 'file',
								handler: 'onGridCellMenuTap',
								bind: {
									hidden: '{!record.documentAttached}'
								}
							}]
						},
						renderer: function () {
							return '';
						}
					},
					{
						text: SDSC.i18n.text.GEWINN_BEARBEITEN,
						width: 160,
						align: 'center',
						cell: {
							tools: [{
								type: 'edit',
								handler: 'onEdit'
							}]
						},
						bind: {
							permissionLevel: '{prizeModificationPermissionLevel}'
						}
					}
				]
			}()
		}
	]
});
