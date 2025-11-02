/**
 * Retail-Forecasting - Übersicht tab
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingUebersichtTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmRetailForecastingUebersichtTab',

	requires: [
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.i18n',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.NumberUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.Column',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.component.tree.TreePanel',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel',
		'HDSM.modelGen.retailforecast.ForecastItemOTOModel',
		'HDSM.view.retailforecasting.RetailForecastingUebersichtTabController',
		'HDSM.view.retailforecasting.RetailForecastingUebersichtTabViewModel'
	],

	controller: 'hdsmRetailForecastingUebersichtTabController',
	viewModel: {
		type: 'hdsmRetailForecastingUebersichtTabViewModel'
	},

	title: HDSM.i18n.text.FORECASTING_UEBERSICHT,

	defaultButtons: null,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonRefresh({
			handler: 'onRefreshButtonClick',
			modeBehavior: null,
			bind: {
				disabled: '{filterAnwendenDisabled}'
			}
		}),
		BC.component.Button.createButtonClose({ handler: 'onClose' })
	],

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'filterData',
		bodyStyle: 'background: white',
		layout: 'hbox',
		defaults: {
			labelStyle: 'vertical-align: middle;',
			editable: false,
		},
		items: [{
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: HDSM.i18n.text.JAHR,
			reference: 'yearCombo',
			metadata: HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year,
			labelWidth: 40,
			width: 130,
			margin: '0 20 0 0',
			bind: {
				store: '{yearStore}'
			},
			listeners: {
				select: 'onYearChange'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			fieldLabel: HDSM.i18n.text.MONAT_STICHTAG,
			metadata: HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idRFStichtag,
			autoLoadOnValue: true,
			queryCaching: false,
			margin: '0 20 0 0',
			width: 340,
			disabled: true,
			bind: {
				store: '{monatStichtagStore}',
				disabled: '{!filterData.' + HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year.name + '}'
			}
		},
			HDSM.component.Button.createButtonSave({
				text: BC.i18n.text.common.btn.applyFilter.LABEL,
				iconCls: 'icon-applyfilter',
				modeBehavior: null,
				handler: 'onRefresh',
				bind: {
					disabled: '{filterAnwendenDisabled}'
				}
			}),
			HDSM.component.Button.createButton({
				text: 'Export',
				margin: '0 0 0 20',
				iconCls: 'icon-button-report',
				modeBehavior: null,
				handler: 'onExportClick',
				bind: {
					disabled: '{filterAnwendenDisabled}'
				}
			})]
	}, {
		xtype: 'hdsmTreePanel',
		rootVisible: false,
		rowLines: true,
		columnLines: true,
		enableColumnMove: false,
		enableColumnHide: false,
		enableColumnResize: false,
		// there was a layout problem in case of scrolling (SEAPR-2341 and HMDSMS-600)
		leadingBufferZone: 200, // default 20
		trailingBufferZone: 200, // default 10
		bind: {
			store: '{uebersichtStore}'
		},
		cls: 'hdm-grid-rowHeight',
		flex: 1,
		viewConfig: {
			getRowClass: function (rec) {
				const data = rec.getData();
				switch (data.forecastWertNodeTyp) {
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.GESAMT.name:
						return 'root-level-row';
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.REGION.name:
						return 'region-level-row';
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name:
						return 'district-level-row';
					case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name:
						return 'haendler-level-row';
					default:
						if (data.index % 2 === 0) {
							return '';
						} else {
							return 'even-line';
						}
				}
			}
		},
		columns: function () {
			const itemOTO = HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata,
				nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
				getCol = function (config) {
					config.sortable = false;
					config.style = 'text-align: center; background:#f6f3f2;';
					config.cls = 'hdsm-forecastingColumn';
					config.width = config.width || 77;
					config.height = 80;
					return BC.utils.ClassicGridUtils.getColumnByType(config);
				},
				vergleichRenderer = function (format) {
					return function (value, metadata, record) {
						/** @type HDSM.retailforecast.ForecastItemOTO */
						const data = record.getData();

						switch (metadata.column.dataIndex) {
							case itemOTO.zielErreichungDistriktZiel.name:
							case itemOTO.diffDistriktZiel.name:
								if (!Ext.isEmpty(data.zielErreichungDistriktZiel) && data.zielErreichungDistriktZiel < 100) {
									metadata.tdCls = 'forecasting-red-cell';
								}
								break;
							case itemOTO.zielErreichung.name:
							case itemOTO.diffHaendlerZiel.name:
								if (!Ext.isEmpty(data.zielErreichung) && data.zielErreichung < 100) {
									metadata.tdCls = 'forecasting-red-cell';
								}
								break;
							case itemOTO.zielErreichung80Perc.name:
							case itemOTO.diffHaendlerZiel80Perc.name:
								if (!Ext.isEmpty(data.zielErreichung80Perc) && data.zielErreichung80Perc < 100) {
									metadata.tdCls = 'forecasting-red-cell';
								}
								// if (!format) {
								// 	format = BC.utils.ComponentConstants.numberFormat.decimal;
								// }
								break;
							default:
								break;
						}
						return BC.utils.CommonUtils.numberFormat(value, format);
					}
				};

			return {
				defaults: {
					style: 'background:#f6f3f2;',
					cls: 'hdsm-forecastingColumn'
				},
				items: [{
					xtype: 'treecolumn',
					sortable: false,
					locked: true,
					width: 280,
					dataIndex: itemOTO.name.name,
					renderer: 'treeColumnRender'
				}, {
					sortable: false,
					locked: true,
					width: 25,
					dataIndex: itemOTO.name.name,
					renderer: 'onIconColumnRender',
					listeners: {
						click: 'onIconColumnClick'
					}
				}, {
					text: HDSM.i18n.text.ZIELE,
					columns: [
						getCol({
							text: HDSM.i18n.text.DISTRIKT + '<br>' + HDSM.i18n.text.ZIEL,
							metadata: itemOTO.distriktZiel,
							width: 60,
							align: 'center'
						}),
						getCol({
							text: HDSM.i18n.text.HANDLER + '<br>' + HDSM.i18n.text.ZIEL,
							metadata: itemOTO.haendlerZiel,
							width: 60,
							align: 'center'
						})
					]
				}, /* DYNAMIC MODEL COLUMNS HERE */ {
					text: 'Gesamt',
					columns: [
						getCol({
							text: 'TOTAL<br>FC aktuell',
							metadata: itemOTO.total
						}),
						getCol({
							text: 'Anteil<br>Kanäle %<br>FC aktuell',
							metadata: itemOTO.anteilKanale,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						})
					]
				}, {
					text: 'Vergleich FC vorig',
					columns: [
						getCol({
							text: 'TOTAL<br>FC vorig',
							metadata: itemOTO.totalFCVorig
						}),
						getCol({
							text: 'Anteil<br>Kanäle %<br>FC vorig',
							metadata: itemOTO.anteilKanaleFCVorig,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						}),
						getCol({
							text: 'Veränderung<br>FC vorig vs.<br>FC aktuell',
							metadata: itemOTO.veraenderungFCVorigVsFCAktuell
						})
					]
				}, {
					text: 'Vgl. zu Distriktziel',
					columns: [
						getCol({
							text: 'Ziel<br>Erreichung<br>%',
							metadata: itemOTO.zielErreichungDistriktZiel,
							renderer: vergleichRenderer(BC.utils.NumberUtils.formats.DECIMAL_PERCENT)
						}),
						getCol({
							text: 'Diff.<br>Distrikt Ziel',
							metadata: itemOTO.diffDistriktZiel,
							renderer: vergleichRenderer()
						})
					]
				}, {
					text: 'Vgl. zu Händlerziel',
					columns: [
						getCol({
							text: 'Ziel<br>Erreichung<br>%',
							metadata: itemOTO.zielErreichung,
							renderer: vergleichRenderer(BC.utils.NumberUtils.formats.DECIMAL_PERCENT)
						}),
						getCol({
							text: 'Diff.<br>Händler Ziel',
							metadata: itemOTO.diffHaendlerZiel,
							renderer: vergleichRenderer()
						})
					]
				}, {
					text: 'Vgl. zu Händlerziel 80%',
					columns: [
						getCol({
							text: 'Ziel<br>Erreichung<br>%',
							metadata: itemOTO.zielErreichung80Perc,
							renderer: vergleichRenderer(BC.utils.NumberUtils.formats.DECIMAL_PERCENT)
						}),
						getCol({
							text: 'Diff.<br>Händler Ziel',
							metadata: itemOTO.diffHaendlerZiel80Perc,
							renderer: vergleichRenderer()
						})
					]
				}]
			};
		}
	}]
});