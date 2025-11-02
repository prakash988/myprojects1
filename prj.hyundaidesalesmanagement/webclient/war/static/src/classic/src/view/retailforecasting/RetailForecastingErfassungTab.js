/**
 * Retail-Forecasting - Erfassung tab
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingErfassungTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmRetailForecastingErfassungTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.form.TimeField',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.selection.CellModel',
		'Ext.toolbar.Fill',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.component.tree.TreePanel',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel',
		'HDSM.view.retailforecasting.RetailForecastingErfassungTabController',
		'HDSM.view.retailforecasting.RetailForecastingErfassungTabViewModel'
	],

	controller: 'hdsmRetailForecastingErfassungTabController',
	viewModel: {
		type: 'hdsmRetailForecastingErfassungTabViewModel'
	},

	title: HDSM.i18n.text.FORECASTING_ERFASSUNG,

	defaultButtons: null,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	bbar: [
		'->',
		HDSM.component.Button.createButton({
			handler: 'onAbgabeDLV',
			text: HDSM.i18n.text.ABGABE_DLV,
			modeBehavior: null,
			bind: {
				behavior: '{forecastAbgabeDLVBehavior}'
			}
		}),
		HDSM.component.Button.createButton({
			handler: 'onZuruckDLV',
			text: HDSM.i18n.text.ZURUCK_DLV,
			modeBehavior: null,
			bind: {
				behavior: '{forecastZurueckDLVBehavior}'
			}
		}), {
			text: HDSM.i18n.text.ABGABE_RL,
			reference: 'abgabeRLButton',
			modeBehavior: null,
			width: 170,
			menu: [{
				text: HDSM.i18n.text.FUER_AKTUELLEN_DISTRIKT,
				handler: 'onAbgabeRLDistrikt'
			}, {
				text: HDSM.i18n.text.FUER_GESAMTE_REGION,
				handler: 'onAbgabeRLRegion'
			}],
			bind: {
				behavior: '{forecastAbgabeRLBehavior}',
			}
		},
		HDSM.component.Button.createButton({
			handler: 'onZuruckRL',
			text: HDSM.i18n.text.ZURUCK_RL,
			modeBehavior: null,
			bind: {
				behavior: '{forecastZurueckRLBehavior}'
			}
		}),
		HDSM.component.Button.createButton({
			handler: 'onFcAbschliessenConfirmShow',
			text: HDSM.i18n.text.FC_ABSCHLIESSEN,
			modeBehavior: null,
			bind: {
				behavior: '{forecastAbschliessenBehavior}'
			}
		}),
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: null,
			bind: {
				behavior: '{forecastBearbeitenBehavior}',
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			modeBehavior: null,
			bind: {
				behavior: '{buttonSaveDisabledBehavior}'
			}
		}),
		BC.component.Button.createButtonCancel({ handler: 'onCancel' }),
		BC.component.Button.createButtonRefresh({
			handler: 'onRefreshButtonClick',
			modeBehavior: null,
			bind: {
				behavior: '{forecastRefreshBehavior}'
			}
		}),
		BC.component.Button.createButtonClose({ handler: 'onClose' })
	],

	listeners: {
		render: 'onRender'
	},

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'filterData',
		bodyStyle: 'background: white',
		layout: {
			type: 'hbox',
			align: 'middle'
		},
		defaults: {
			labelStyle: 'vertical-align: middle;',
			editable: false,
		},
		items: [{
			xtype: 'bcPrimitiveValueCombobox',
			fieldLabel: HDSM.i18n.text.JAHR,
			metadata: HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly,
			labelWidth: 40,
			width: 130,
			margin: '0 20 0 0',
			bind: {
				store: '{yearStore}'
			},
			listeners: {
				change: 'onYearChange'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			fieldLabel: HDSM.i18n.text.MONAT_STICHTAG,
			metadata: HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idRFStichtag,
			autoLoadOnValue: true,
			margin: '0 20 0 0',
			width: 340,
			queryCaching: false,
			modeBehavior: null,
			disabled: true,
			bind: {
				store: '{monatStichtagStore}',
				disabled: '{monatStichtagDisabled}'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			fieldLabel: HDSM.i18n.text.DISTRIKT,
			metadata: HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idDistrikt,
			autoLoadOnValue: true,
			margin: '0 20 0 0',
			labelWidth: 60,
			width: 140,
			queryCaching: false,
			disabled: true,
			modeBehavior: null,
			bind: {
				store: '{districtStore}',
				disabled: '{distriktDisabled}'
			}
		},
			HDSM.component.Button.createButtonSave({
				text: BC.i18n.text.common.btn.applyFilter.LABEL,
				iconCls: 'icon-applyfilter',
				margin: '0 20 0 0',
				modeBehavior: null,
				disabled: true,
				handler: 'onRefresh',
				bind: {
					disabled: '{filterAnwendenBtnDisabled}'
				}
			}),
			HDSM.component.Button.createButton({
				text: 'Export',
				margin: '0 20 0 0',
				iconCls: 'icon-button-report',
				modeBehavior: null,
				handler: 'onExportClick',
				bind: {
					disabled: '{filterAnwendenBtnDisabled}'
				}
			}),
			HDSM.component.Button.createButton({
				text: 'Neuer Forecast',
				margin: '0 20 0 0',
				modeBehavior: null,
				handler: 'onNeuerForecast',
				bind: {
					behavior: '{forecastNewBehavior}'
				}
			}),
			{
				xtype: 'bcDisplayField',
				defaultBindProperty: null,
				labelWidth: 0,
				fieldLabel: null,
				cls: 'header-menu-detail',
				width: 500,
				bind: {
					hidden: '{!status}',
					value: BC.i18n.text.common.btn.status.LABEL + ' {status}' //value and label are not aligned if done normal way
				}
			}]
	}, {
		xtype: 'container',
		style: 'overflow: hidden;',
		bind: {
			height: '{gesamtContainerHeight}' // to hide horizontal scrollbar
		},
		items: [{
			xtype: 'hdsmTreePanel',
			reference: 'gesamtTreePanel',
			rootVisible: false,
			rowLines: true,
			columnLines: true,
			enableColumnMove: false,
			enableColumnHide: false,
			enableColumnResize: false,
			bind: {
				store: '{gesamtStore}',
				margin: '{margin}'
			},
			listeners: {
				resize: 'onGesamtResize' // to hide horizontal scrollbar
			},
			maxWidth: 2458,
			margin: '0 17 0 0',
			cls: 'hdm-grid-rowHeight',
			viewConfig: {
				getRowClass: function (rec) {
					const data = rec.getData();

					if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name) {
						return 'distrikt-line';
					}
					if (data.index % 2 === 0) {
						return '';
					} else {
						return 'even-line';
					}
				}
			},
			columns: function () {
				return HDSM.view.retailforecasting.RetailForecastingErfassungTab.getColumns();
			}
		}]
	}, {
		xtype: 'hdsmTreePanel',
		reference: 'erfassungTreePanel',
		rootVisible: false,
		rowLines: true,
		columnLines: true,
		enableColumnMove: false,
		enableColumnHide: false,
		enableColumnResize: false,
		flex: 1,
		hideHeaders: true,
		bind: {
			store: '{erfassungStore}'
		},
		maxWidth: 2458,
		style: 'border-top: 3px solid #646464;',
		cls: 'hdm-grid-rowHeight forecasting-editor bc-cell-editing',
		listeners: {
			afterlayout: function (grid) {
				setTimeout(function () {
					let margin = grid.getScrollable().getScrollbarSize().width ? 17 : 0;
					grid.lookupViewModel().set('margin', `0 ${margin} 0 0`);
				}, 50);
			}
		},
		selModel: {
			type: 'cellmodel',
			listeners: {
				select: 'onSelect',
				beforeselect: 'onBeforeSelect'
			}
		},
		// there was a layout problem in case of scrolling (SEAPR-2341)
		leadingBufferZone: 100, // default 20
		trailingBufferZone: 100, // default 10
		normalGridConfig: {
			plugins: {
				ptype: 'bcCellEditingPlugin',
				clicksToEdit: 1,
				listeners: {
					beforeedit: 'onBeforeHrEdit',
					edit: 'onHrEdit'
				}
			}
		},
		normalViewConfig: {
			scrollable: {
				y: true,
				x: true,
				listeners: {
					scroll: function (scroller, x) {
						scroller.component.lookupController().lookupReference('gesamtTreePanel').scrollTo(x);
					}
				}
			},
		},
		viewConfig: {
			getRowClass: function (rec) {
				/** @type HDSM.retailforecast.ForecastItemOTO */
				const data = rec.getData();

				if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name) {
					return 'dealer-line';
				}
				if (data.index % 2 === 0) {
					return '';
				} else {
					return 'even-line';
				}
			}
		},
		columns: function () {
			return HDSM.view.retailforecasting.RetailForecastingErfassungTab.getColumns();
		}
	}],
	lazyItems: [{
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'fcAbschliessenConfirm',
		title: HDSM.i18n.text.FC_ABSCHLIESSEN,
		constrain: true,
		modal: true,
		form: {
			items: [{
				xtype: 'bcDisplayField',
				width: 450,
				isTextNoWrap: false,
				value: HDSM.i18n.text.CLOSE_FORECAST_MESSAGE,
			},
			],
			buttons: [
				'->',
				BC.component.Button.createButtonOk({ handler: 'onFcAbschliessenConfirmOK', ui: 'rfButton' }),
				BC.component.Button.createButtonCancel({ handler: 'onFcAbschliessenConfirmClose', ui: 'rfButton' })
			]
		}
	}, {
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'fcAbschliessen',
		title: HDSM.i18n.text.NEW_FORECAST_TITLE,
		constrain: true,
		modal: true,
		validateOnShow: true,
		form: {
			items: [
				{
					xtype: 'bcDateField',
					fieldLabel: HDSM.i18n.text.DATUM_STICHTAG,
					clearOnSubmit: false,
					hideEmptyLabel: true,
					format: 'd.m.Y',
					dataType: 'Date',
					name: 'datumGeplant',
					bind: {
						value: '{fcAbschliessen.datumGeplant}',
					},

					allowBlank: false,
				},
				{
					xtype: 'bcTimeField',
					fieldLabel: HDSM.i18n.text.UHRZEIT_STICHTAG,
					clearOnSubmit: false,
					hideEmptyLabel: true,
					format: 'H:i',
					dataType: 'Date',
					name: 'timeGeplant',
					bind: {
						value: '{fcAbschliessen.timeGeplant}',
					},
					allowBlank: false,
				},
			],
			buttons: [
				'->',
				BC.component.Button.createButtonSave({ handler: 'onFcAbschliessenDialogSave', ui: 'rfButton', formBind: true }),
				BC.component.Button.createButtonCancel({ handler: 'onFcAbschliessenDialogCancel', ui: 'rfButton' }),
			]
		}
	}, {
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'abgebenDLVDialog',
		title: HDSM.i18n.text.FORECAST_ABGEBEN,
		constrain: true,
		modal: true,
		form: {
			items: [
				{
					xtype: 'bcDisplayField',
					width: 450,
					isTextNoWrap: false,
					value: '',
					bind: {
						value: '{abgabeDistriktText}'
					}
				}
			],
			buttons: [
				'->',
				HDSM.component.Button.createButton({
					text: HDSM.i18n.text.ABGEBEN,
					modeBehavior: null,
					handler: 'onAbgebenDLVDialogSave'
				}),
				HDSM.component.Button.createButtonCancel({
					modeBehavior: null,
					handler: 'onAbgebenDLVDialogCancel'
				})
			]
		}
	}, {
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'abgebenRLRegionDialog',
		title: HDSM.i18n.text.FORECAST_ABGEBEN,
		constrain: true,
		modal: true,
		form: {
			items: [
				{
					xtype: 'bcDisplayField',
					width: 450,
					isTextNoWrap: false,
					value: '',
					bind: {
						value: '{abgabeRegionText}'
					}
				}
			],
			buttons: [
				'->',
				HDSM.component.Button.createButton({
					text: HDSM.i18n.text.ABGEBEN,
					modeBehavior: null,
					handler: 'onAbgebenRLRegionDialogSave'
				}),
				HDSM.component.Button.createButtonCancel({
					modeBehavior: null,
					handler: 'onAbgebenRLRegionDialogCancel'
				})
			]
		}
	}, {
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'abgebenRLDistrictDialog',
		title: HDSM.i18n.text.FORECAST_ABGEBEN,
		constrain: true,
		modal: true,
		form: {
			items: [
				{
					xtype: 'bcDisplayField',
					width: 450,
					isTextNoWrap: false,
					value: '',
					bind: {
						value: '{abgabeDistriktText}'
					}
				}
			],
			buttons: [
				'->',
				HDSM.component.Button.createButton({
					text: HDSM.i18n.text.ABGEBEN,
					modeBehavior: null,
					handler: 'onAbgebenRLDistriktDialogSave'
				}),
				HDSM.component.Button.createButtonCancel({
					modeBehavior: null,
					handler: 'onAbgebenRLDistriktDialogCancel'
				})
			]
		}
	}]
});

HDSM.view.retailforecasting.RetailForecastingErfassungTab.getColumns = function () {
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
		zieleRenderer = function (value, metadata, record) {
			/** @type HDSM.retailforecast.ForecastItemOTO */
			const data = record.getData();

			if (data.forecastWertNodeTyp !== nodeTypes.DISTRIKT.name && data.forecastWertNodeTyp !== nodeTypes.HAENDLER.name) {
				metadata.tdCls = 'forecasting-inactive-cell';
			}
			return value;
		},
		vergleichRenderer = function (format) {
			return function (value, metadata, record) {
				/** @type HDSM.retailforecast.ForecastItemOTO */
				const data = record.getData();

				if (data.forecastWertNodeTyp === nodeTypes.DISTRIKT.name || data.forecastWertNodeTyp === nodeTypes.HAENDLER.name) {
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
				} else {
					metadata.tdCls = 'forecasting-inactive-cell';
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
			text: BC.i18n.text.common.grid.col.bezeichnung.TITLE,
			sortable: false,
			locked: true,
			width: 280,
			dataIndex: itemOTO.name.name,
			renderer: 'limitZielRender'
		}, {
			text: HDSM.i18n.text.ZIELE,
			columns: [
				getCol({
					text: HDSM.i18n.text.DISTRIKT + '<br>' + HDSM.i18n.text.ZIEL,
					metadata: itemOTO.distriktZiel,
					width: 60,
					align: 'center',
					renderer: zieleRenderer
				}),
				getCol({
					text: HDSM.i18n.text.HANDLER + '<br>' + HDSM.i18n.text.ZIEL,
					metadata: itemOTO.haendlerZiel,
					width: 60,
					align: 'center',
					renderer: zieleRenderer
				}),
				getCol({
					text: HDSM.i18n.text.HANDLER + '<br>' + HDSM.i18n.text.IST,
					metadata: itemOTO.haendlerIst,
					width: 60,
					align: 'center',
					renderer: zieleRenderer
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
};
