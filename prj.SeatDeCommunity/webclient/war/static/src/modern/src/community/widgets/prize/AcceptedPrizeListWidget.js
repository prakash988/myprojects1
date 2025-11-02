/**
 * AcceptedPrizeList Widget
 *
 * @author  priyanka.khatawate
 * @since 14-05-2019
 */
Ext.define('SDSC.community.widgets.prize.AcceptedPrizeListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscAcceptedPrizeListWidget',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.KeyValueCombo',
		'BC.field.PrimitiveValueCombobox',
		'BC.grid.Grid',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.store.PrimitiveValueStore',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'BC.utils.ResourceUtils',
		'Ext.grid.column.Boolean',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.prize.AcceptedPrizeItemOTOModel'
	],


	controller: 'sdscAcceptedPrizeListWidgetController',
	viewModel: 'sdscAcceptedPrizeListWidgetViewModel',

	onDialogShow: function () {
		Ext.create({
			xtype: 'bcDialogWindow',
			width: 500,
			bind: {
				permissionLevel: '{profitTaxationReportGenerationPermissionLevel}'
			},
			title: SDSC.i18n.text.AUFSTELLUNG_GEWINNE_HERUNTERLADEN,
			viewModel: {
				data: {
					year: null
				}
			},
			buttons: [
				BC.Button.createButtonReport({
					ui: 'action round',
					margin: '0 10 0 0',
					disabled: true,
					bind: {
						disabled: '{!year}'
					},
					handler: function () {
						var year = this.lookupViewModel().get('year');
						BC.utils.ResourceUtils.generateAndDownloadDocument({
							refreshType: 'wait',
							isModern: true,
							requestConfig: {
								url: 'prize/generateProfitTaxationReport.json',
								params: { year: year }
							}
						}, true);
						this.up('bcDialogWindow').destroy();
					}
				}),
				BC.Button.createButtonCancel({
					ui: 'grey round',
					handler: function () {
						this.up('bcDialogWindow').destroy();
					}
				})
			],
			items: [
				{
					xtype: 'bcPrimitiveValueCombobox',
					minChars: 3,
					margin: 18,
					bind: {
						value: '{year}'
					},
					store: {
						type: 'bcPrimitiveValueStore',
						url: 'prize/readAvailableProfitTaxationYearList.json'
					}
				}
			]
		}).show();

	},
	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				behavior: '{widgetMenuButtonBehavior}'
			},
			/**
			 * @param {SDSC.community.widgets.prize.AcceptedPrizeListWidget | Ext.Container} widget
			 * @param {Ext.Tool} tool
			 */
			handler: function (widget, tool) {
				if (!tool.toolMenu) {
					tool.toolMenu = widget.add({
						xtype: 'menu',
						items: [
							{
								text: SDSC.i18n.text.DATENEXPORT,
								bind: {
									permissionLevel: '{acceptedPrizeListExportPermissionLevel}'
								},
								cls: 'pop-up-menu-button',
								iconCls: 'x-far fa-file-excel',
								handler: function () {
									var grid = widget.down('bcGrid');
									grid.doExport();
								}
							},
							{
								text: SDSC.i18n.text.AUFSTELLUNG_GEWINNE_HERUNTERLADEN,
								bind: {
									permissionLevel: '{profitTaxationReportGenerationPermissionLevel}'
								},
								handler: function () {
									widget.onDialogShow()
								}
							}
						]
					});
				}

				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],

	title: SDSC.i18n.text.ANGENOMMENE_GEWINNE,
	layout: {
		type: 'vbox'
	},
	listeners: {
		refresh: 'onRefresh'
	},
	flex: { grow: 1 },
	items: [
		{
			xtype: 'component',
			bind: {
				html: '{infoTextHtml}'
			},
			listeners: {
				click: {
					element: 'element',
					delegate: 'span',
					fn: function () {
						this.up().component.onDialogShow();
					}
				}
			},
			padding: '5 20'
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'component',
			cls: 'default-margin-tlr',
			html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE
		},
		{
			xtype: 'bcKeyValueCombo',
			cls: 'default-margin-lrb',
			reference: 'filterYear',
			labelAlign: 'left',
			labelWidth: 50,
			forceSelection: true,
			addEmptyValue: true,
			value: '',
			listeners: {
				change: 'onExecuteFilter'
			},
			store: {
				type: 'bcYearStore',
				minYear: new Date(2017),
				maxYear: new Date().getFullYear() + 1
			},
			editable: false,
			width: 160,
			bind: {
				value: '{year}'
			}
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
			selectable: {
				rows: false
			},
			flex: { grow: 1 },
			minHeight: 100,
			columnMenu: null,
			bind: {
				store: '{acceptedPrizeListStore}',
				selection: '{selectedRecord}'
			},
			columns: function () {
				var metaData = SDSC.modelGen.prize.AcceptedPrizeItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.JAHR,
						tooltip: SDSC.i18n.text.JAHR,
						dataIndex: metaData.prizeAvailableYear.name,
						width: 60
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
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEW_AM,
						tooltip: SDSC.i18n.text.GEWONNEN_AM,
						dataIndex: metaData.wonAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.BEZEICHNUNG,
						tooltip: SDSC.i18n.text.GEWINNBEZEICHNUNG,
						dataIndex: metaData.prizeName.name,
						flex: { grow: 1 }
					},
					{
						text: SDSC.i18n.text.ANZAHL,
						tooltip: SDSC.i18n.text.ANZAHL_ANGENOMMEN,
						dataIndex: metaData.count.name,
						align: 'right',
						width: 70
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.EINZ_WERT,
						tooltip: SDSC.i18n.text.EINZELWERT__BRUTTO_,
						dataIndex: metaData.price.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.GES_WERT,
						tooltip: SDSC.i18n.text.GESAMTWERT__BRUTTO_,
						dataIndex: metaData.totalPrice.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ANG_AM,
						tooltip: SDSC.i18n.text.ANGENOMMEN_AM,
						dataIndex: metaData.acceptedAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.ANG_VON,
						tooltip: SDSC.i18n.text.ANGENOMMEN_DURCH,
						dataIndex: metaData.acceptedByUserName.name,
						flex: { grow: 1 }
					},
					{
						xtype: 'booleancolumn',
						text: SDSC.i18n.text.PV_SEAT,
						tooltip: SDSC.i18n.text.PAUSCHALVERSTEUERUNG_DURCH_SEAT,
						dataIndex: metaData.taxPaidBySeat.name,
						trueText: BC.i18n.text.common.item.falseText.TEXT = 'Ja',
						falseText: BC.i18n.text.common.item.falseText.TEXT = 'Nein',
						width: 80
					}
				]
			}()
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'component',
			padding: '5 20',
			bind: {
				html: '{paidBySeatInfoTextHtml}'
			}
		}]
});
