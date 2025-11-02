/**
 * PenetrationsRate Tab
 */
Ext.define('HDSM.view.penetrationsrate.PenetrationsRateTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmPenetrationsRate',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.tree.Column',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.component.tree.TreePanel',
		'HDSM.i18n',
		'HDSM.view.penetrationsrate.PenetrationsRateController',
		'HDSM.view.penetrationsrate.PenetrationsRateViewModel'
	],

	uses: [
		'HDSM.modelGen.penetrationsRate.PenetrationsRateItemOTOModel'
	],


	controller: 'hdsmPenetrationsRateController',
	viewModel: {
		type: 'hdsmPenetrationsRateViewModel'
	},

	title: HDSM.i18n.text.COMMON_MENU_TOOLTIP_PENETRATIONS_RATE_LEASING_FINANZIERUNG,


	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'filterData',
		bodyStyle: 'background: white',
		layout: 'hbox',
		defaults: {
			labelStyle: 'vertical-align: middle;',
			editable: false,
		},
		items: [
			{
				xtype: 'bcComboBox',
				defaultBindProperty: 'selection',
				displayField: 'text',
				valueField: 'value',
				queryMode: 'local',
				forceSelection: false,
				editable: false,
				queryCaching: false,
				bind: {
					store: '{selectedDateStore}',
					value: '{selectedDate}'
				},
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
			})
		]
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
				/** @type {HDSM.penetrationsRate.PenetrationsRateItemOTO} */
				const data = rec.getData();
				switch (data.nodeTyp) {
					case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateNodeTyp.constants.GESAMT.name:
						return 'root-level-row';
					case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateNodeTyp.constants.REGION.name:
						return 'region-level-row';
					case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateNodeTyp.constants.DISTRIKT.name:
						return 'district-level-row';
					case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateNodeTyp.constants.HAENDLER.name:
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
			const itemOTO = HDSM.modelGen.penetrationsRate.PenetrationsRateItemOTOModel.metadata,
				columnTypes = HDSM.EnumMetadata.penetrationsRate.PenetrationsRateColumnTyp.constants,
				getCol = function (config) {
					config.sortable = false;
					config.style = 'text-align: center; background:#f6f3f2;';
					config.cls = 'hdsm-forecastingColumn';
					config.width = config.width || 170;
					config.height = 80;
					config.align = config.align || 'center';
					return BC.utils.ClassicGridUtils.getColumnByType(config);
				};

			return {
				defaults: {
					style: 'background:#f6f3f2;',
					cls: 'hdsm-forecastingColumn'
				},
				items: [
					{
						xtype: 'treecolumn',
						sortable: false,
						locked: true,
						width: 300,
						dataIndex: itemOTO.name.name,
						renderer: 'treeColumnRender'
					},
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_ENDKUNDEN_AUSLIEFERUNGEN,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_ENDKUNDEN_AUSLIEFERUNGEN,
						metadata: itemOTO.endKundenAuslieferungenCount,
						width: 170,
						colType: columnTypes.GESAMT.name,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_FINANCE,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_FINANCE,
						metadata: itemOTO.financeCount,
						width: 250,
						colType: columnTypes.FINANCE.name,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_LEASING,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_LEASING,
						metadata: itemOTO.leasingCount,
						width: 250,
						colType: columnTypes.LEASING.name,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_ANDERE_BARGESCHAFT,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_ANDERE_BARGESCHAFT,
						metadata: itemOTO.andereCount,
						colType: columnTypes.ANDERE.name,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_PENETRATIONSRATE,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_PENETRATIONSRATE,
						metadata: itemOTO.penetrationsRate,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
					})
				]
			};
		}
	}]
});
