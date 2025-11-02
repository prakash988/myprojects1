Ext.define('HDSM.view.kundenauftragsbank.Kundenauftragsbank', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmKundenauftragsbank',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.Column',
		'HDSM.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.component.tree.TreePanel',
		'HDSM.i18n',
		'HDSM.view.kundenauftragsbank.KundenauftragsbankController',
		'HDSM.view.kundenauftragsbank.KundenauftragsbankViewModel',
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankItemOTOModel'
	],

	controller: 'hdsmKundenauftragsbankController',
	viewModel: {
		type: 'hdsmKundenauftragsbankViewModel'
	},

	title: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK,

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
		items: [
			{
				xtype: 'bcDateField',
				format: 'd.m.Y',
				editable: true,
				reference: 'dateField',
				allowBlank: false,
				margin: '0 24 0 0',
				bind: {
					minValue: '{filterData.minDate}',
					maxValue: '{filterData.maxDate}',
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
			}),

			{
				xtype: 'bcCheckBox',
				margin: '0 0 0 20',
				labelStyle: 'padding-top: 8px',
				defaultBindProperty: null,
				fieldLabel: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_MIT_WERK,
				labelWidth: 80,
				bind: {
					value: '{setWerkFilter}'
				},
				listeners: {
					change: 'onSetWerkFilter'
				}
			}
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
				/** @type {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO} */
				const data = rec.getData();
				switch (data.nodeTyp) {
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.GESAMT.name:
						return 'root-level-row';
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.REGION.name:
						return 'region-level-row';
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.DISTRIKT.name:
						return 'district-level-row';
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.HAENDLER.name:
						return 'haendler-level-row';
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.MODEL.name:
					case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.GROUP_MODEL.name:
						switch (data.modellSetWerk) {
							case HDSM.EnumMetadata.kundenauftragsbank.ModellSetWerk.constants.HMC.name:
								return 'hmc-level-row';
							case HDSM.EnumMetadata.kundenauftragsbank.ModellSetWerk.constants.HMMC.name:
								return 'hmmc-level-row';
							case HDSM.EnumMetadata.kundenauftragsbank.ModellSetWerk.constants.HAOS.name:
								return 'haos-level-row';
							default:
								if (data.modellSetWerk)
									return 'other-level-row';
							// if modellSetWerk == null, fall down to parent switch (branch default) for even/odd color
						}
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
			const itemOTO = HDSM.modelGen.kundenauftragsbank.KundenauftragsbankItemOTOModel.metadata,
				columnTypes = HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankColumnTyp.constants,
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
				items: [
					{
						xtype: 'treecolumn',
						sortable: false,
						locked: true,
						width: 280,
						dataIndex: itemOTO.name.name,
						renderer: 'treeColumnRender'
					},
					{
						sortable: false,
						locked: true,
						width: 25,
						dataIndex: itemOTO.name.name,
						renderer: 'onIconColumnRender',
						listeners: {
							click: 'onIconColumnClick'
						}
					},

					{
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_NW___NEUWAGEN,
						sortable: false,
						columns: [
							getCol({
								text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_IM_HANDLERBESTAND_BR__FAKTURIERT_UND_BESTATIGT_,
								metadata: itemOTO.nwImHaendlerbestandFakturiertBestaetigt,
								colType: columnTypes.NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT.name,
								width: 160,
								renderer: 'dataColumnRenderer'
							}),
							getCol({
								text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_IM_HANDLERBESTAND_BR__FAKTURIERT__LIEFERUNG_AUSSTEHEND_,
								metadata: itemOTO.nwImHaendlerbestandFakturiert,
								colType: columnTypes.NW_IM_HAENDLERBESTAND_FAKTURIERT.name,
								width: 200,
								renderer: 'dataColumnRenderer'
							}),
							getCol({
								text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_IM_PDI,
								metadata: itemOTO.nwImHmdLager,
								colType: columnTypes.NW_IM_HMD_LAGER.name,
								renderer: 'dataColumnRenderer'
							}),
							getCol({
								text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_IN_BR_TRANSIT,
								metadata: itemOTO.nwImTransit,
								colType: columnTypes.NW_IM_TRANSIT.name,
								renderer: 'dataColumnRenderer'
							}),
							getCol({
								text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_IN_BR_PRODUKTION,
								metadata: itemOTO.nwInProduction,
								colType: columnTypes.NW_IN_PRODUKTION.name,
								renderer: 'dataColumnRenderer'
							}),
						]
					},


					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_GRID_COLUMN_KUNDENAUFTRAGSBESTAND,
						metadata: itemOTO.kundenauftragsbestand,
						colType: columnTypes.KUNDENAUFTRAGSBESTAND.name,
						width: 150,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_COLUMN_VFW_IM_BR_HANDLERBESTAND,
						metadata: itemOTO.vfwImHaendlerbestand,
						colType: columnTypes.VFW_IM_HAENDLERBESTAND.name,
						width: 120,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_GRID_COLUMN_KUNDENAUFTRAGSBANK_BR_TOTAL,
						metadata: itemOTO.kundenauftragsbankTotal,
						colType: columnTypes.KUNDENAUFTRAGSBANK_TOTAL.name,
						width: 130,
						renderer: 'dataColumnRenderer'
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_GRID_COLUMN_KUNDENAUFTRAGSREICHWEITE,
						metadata: itemOTO.kundenauftragsreichweite,
						width: 170
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_GRID_COLUMN_Ø_ENDKUNDENZULASSUNGSZIEL,
						metadata: itemOTO.endkundenzulassungsziel,
						width: 180,
						bind: {
							hidden: '{filterData.viewLastColumnsPermissionLevel === "HIDDEN"}'
						}
					})
				]
			};
		}
	}]
});
