/**
 * Bluelink Aktivierungsrate Tab
 *
 * @author mariia.myhulia
 * @since 11.07.2023
 */
Ext.define('HDSM.view.bluelinkaktivierungsrate.BluelinkAktivierungsrate', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmBluelinkAktivierungsrate',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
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
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateBasicInfoOTOModel',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateItemOTOModel',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkAktivierungsrateController',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkAktivierungsrateViewModel',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTab'
	],

	controller: 'hdsmBluelinkAktivierungsrateController',
	viewModel: {
		type: 'hdsmBluelinkAktivierungsrateViewModel'
	},

	title: HDSM.i18n.text.common.menu.label.BLUELINK_AKTIVIERUNGSRATE,


	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	// bbar: [
	// 	'->',
	// 	BC.component.Button.createButtonRefresh({
	// 		handler: 'onRefreshButtonClick',
	// 		modeBehavior: null,
	// 		bind: {
	// 			disabled: '{filterAnwendenDisabled}'
	// 		}
	// 	}),
	// 	BC.component.Button.createButtonClose({ handler: 'onClose' })
	// ],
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
		}, {
			xtype: 'bcLocalizedEnumCombo',
			enumName: HDSM.EnumMetadata.bluelinkaktivierungsrate.ShowDelivered.systemName,
			defaultBindProperty: 'selection',
			margin: '0 15 0 15',
			editable: false,
			allowBlank: false,
			width: '250px',
			bind: {
				value: '{showDelivered}'
			},
			listeners: {
				change: 'onShowDeliveredComboChange'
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
				/** @type {HDSM.bluelinkaktivierungsrate.BluelinkAktivierungsrateItemOTO} */
				const data = rec.getData();
				switch (data.nodeTyp) {
					case HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsrateNodeTyp.constants.GESAMT.name:
						return 'root-level-row';
					case HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsrateNodeTyp.constants.REGION.name:
						return 'region-level-row';
					case HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsrateNodeTyp.constants.DISTRIKT.name:
						return 'district-level-row';
					case HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsrateNodeTyp.constants.HAENDLER.name:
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
			const itemOTO = HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateItemOTOModel.metadata,
				columnTypes = HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsrateColumnTyp.constants,
				getCol = function (config) {
					config.sortable = false;
					config.style = 'text-align: center; background:#f6f3f2;';
					config.cls = 'hdsm-forecastingColumn';
					config.width = config.width || 77;
					config.height = 80;
					config.align = config.align || 'center';
					return BC.utils.ClassicGridUtils.getColumnByType(config);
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
					text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.AKTIVIERUNGEN_IM_FAHRZEUG,
					sortable: false,
					columns: [
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.ZULASSUNGEN,
							metadata: itemOTO.stuf1ZullassungCount,
							width: 160,
							colType: columnTypes.STUFE1_ZULASSUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.AKTIVIERUNGEN,
							metadata: itemOTO.stuf1AktivierungCount,
							width: 100,
							colType: columnTypes.STUFE1_AKTIVIERUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.NICHT_AKTIVIERT,
							metadata: itemOTO.stuf1NichtAktivierungCount,
							width: 100,
							colType: columnTypes.STUFE1_NICHT_AKTIVIERUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.QUOTE,
							metadata: itemOTO.stuf1Quote,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						})
					]
				}, {
					text: HDSM.i18n.text.view.bluelinkaktivierungsrate.BluelinkAktivierungsrate.AKTIVIERUNGEN_IN_DER_APP,
					sortable: false,
					columns: [
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.ZULASSUNGEN,
							metadata: itemOTO.stuf2ZullassungCount,
							width: 160,
							colType: columnTypes.STUFE2_ZULASSUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.AKTIVIERUNGEN,
							metadata: itemOTO.stuf2AktivierungCount,
							width: 100,
							colType: columnTypes.STUFE2_AKTIVIERUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.NICHT_AKTIVIERT,
							metadata: itemOTO.stuf2NichtAktivierungCount,
							width: 100,
							colType: columnTypes.STUFE2_NICHT_AKTIVIERUNG.name,
							renderer: 'dataColumnRenderer'
						}),
						getCol({
							text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkAktivierungsrate.grid.column.QUOTE,
							metadata: itemOTO.stuf2Quote,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						})
					]
				}]
			};
		}
	}]
});
