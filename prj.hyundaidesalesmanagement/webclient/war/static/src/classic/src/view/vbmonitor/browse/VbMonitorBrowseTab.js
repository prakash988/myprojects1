/**
 * Vb Monitor browse tab view
 *
 * @author vladislav.kostka
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.browse.VbMonitorBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmVbMonitorBrowseTab',

	requires: [
		'BC.utils.ClassicGridUtils',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.EnumMetadata',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.i18n',
		'HDSM.IconClassMap',
		'HDSM.view.vbmonitor.browse.VbMonitorBrowseTabController',
		'HDSM.view.vbmonitor.browse.VbMonitorBrowseTabViewModel',
		'HDSM.modelGen.vbmonitor.VbMonitorBrowseItemOTOModel',
		'HDSM.modelGen.vbmonitor.VbMonitorBrowseOTOModel',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailTab'
	],

	controller: 'hdsmVbMonitorBrowseTabController',
	viewModel: {
		type: 'hdsmVbMonitorBrowseTabViewModel'
	},

	title: HDSM.i18n.text.VOLUMENBONUS,

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	config: {
		detailTabConfig: { xtype: 'hdsmVbMonitorDetailTab' }
	},

	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
			handler: 'onOpenDetail',
			disabled: true,
			modeBehavior: undefined,
			bind: {
				disabled: '{!currentRecord}'
			}
		}),
		'-'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{currentRecord}',
				gridConfig: '{gridConfigCode}',
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.vbmonitor.VbMonitorBrowseOTOModel.metadata.vbMonitorListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail',
			},
			columns: function () {
				const metaData = HDSM.modelGen.vbmonitor.VbMonitorBrowseItemOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [

					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_AKTIV,
						tooltip: HDSM.i18n.text.HAENDLER_AKTIV_JA_NEIN,
						metadata: metaData.aktiv,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),

					getCol({
						text: HDSM.i18n.text.text.lw.field.label.NW,
						tooltip: HDSM.i18n.text.NEUWAGEN_HAENDLER_JA_NEIN,
						metadata: metaData.istNeuwagenHaendler,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.SALES_EROEFFNUNG_ZUM,
						tooltip: HDSM.i18n.text.text.lw.field.label.SALES_EROEFFNUNG_ZUM,
						metadata: metaData.salesEroeffnungDatum
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.SALES_KUENDIGUNG_ZUM,
						tooltip: HDSM.i18n.text.text.lw.field.label.SALES_KUENDIGUNG_ZUM,
						metadata: metaData.salesKuendigungDatum
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.REGION,
						tooltip: HDSM.i18n.text.text.lw.field.label.REGION,
						metadata: metaData.regionName
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.DISTRIKT,
						tooltip: HDSM.i18n.text.text.lw.field.label.DISTRIKT,
						metadata: metaData.distriktCode
					}),
					getCol({
						text: HDSM.i18n.text.DLV,
						tooltip: HDSM.i18n.text.text.lw.field.label.DISTRIKT_LEITER,
						metadata: metaData.distriktLeiterName
					}),
					getCol({
						text: HDSM.i18n.text.VB_MESSUNG,
						tooltip: HDSM.i18n.text.ERFOLGT_AKTUELL_EINE_VOLUMENBONUS_MESSUNG___JA_NEIN_,
						metadata: metaData.istVbMessung,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_ART,
						tooltip: HDSM.i18n.text.text.lw.field.label.HAENDLERART,
						metadata: metaData.haendlerArt,
						filter: {
							xtype: 'bcKeyValueCombo',
							//operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name,
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							bind: {
								store: '{dealersStore}'
							},
							listConfig: {
								minWidth: 240
							},
							listeners: {
								select: (combo) => {
									// select event is called only when item is selected
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.EQUALS.name;
								},
								change: (combo) => {
									// change event is called on text change and before item is selected (select event)
									// Hence in case when item is selected, the select event handler will override combo.operator
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name;
								}
							},
							getSubmitValue: function () {
								const rawValue = this.getRawValue();
								return rawValue;
							}
						}
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_NR,
						tooltip: HDSM.i18n.text.HAENDLERNUMMER,
						metadata: metaData.haendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_NAME,
						tooltip: HDSM.i18n.text.text.lw.field.label.HAENDLERNAME,
						metadata: metaData.haendlerName
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_ORT,
						tooltip: HDSM.i18n.text.text.lw.field.label.ORT_DES_HAENDLERS,
						metadata: metaData.haendlerOrt
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HAUPT_HDL_NR,
						tooltip: HDSM.i18n.text.text.lw.field.label.HAENDLERNUMMER_DES_HAUPTHAENDLERS,
						metadata: metaData.hauptHaendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HAUPT_HDL_NAME,
						tooltip: HDSM.i18n.text.text.lw.field.label.NAME_DES_HAUPTHAENDLERS,
						metadata: metaData.hauptHaendlerName
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.JVZ,
						tooltip: HDSM.i18n.text.text.lw.field.label.JVZ_AKTUELL,
						metadata: metaData.jvz
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.JVZ_VORJAHR,
						tooltip: HDSM.i18n.text.text.lw.field.label.JVZ_VORJAHR,
						metadata: metaData.jvzVorjahr
					}),
					getCol({
						text: HDSM.i18n.text.JVZ_EINSTUFUNG_VB,
						tooltip: HDSM.i18n.text.FUR_VOLUMENBONUS_EINSTUFUNG_GENUTZTES_ABWEICHENDES_JVZ,
						metadata: metaData.jvzEinstufungVb
					}),
					getCol({
						text: HDSM.i18n.text.IST_IN_EH,
						tooltip: HDSM.i18n.text.TATSACHLICHES_JVZ_HEUTE,
						metadata: metaData.anzahlZulassungenImAktJahr
					}),
					getCol({
						text: HDSM.i18n.text.EIGHTY__ZIELERREICHUNG,
						tooltip: HDSM.i18n.text.EIGHTY___ZIELERREICHUNG_ERFULLT_BISHER,
						metadata: metaData.ist80ProzentZielerreich,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.LW_HALTUNG,
						tooltip: HDSM.i18n.text.ZIEL_LAGERWAGENHALTUNG_ERFULLT_BISHER,
						metadata: metaData.istLwHaltung,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.HGSI_VORJAHR,
						tooltip: HDSM.i18n.text.HGSI_ZIEL_DES_VORJAHRE_ERREICHT,
						metadata: metaData.istHgsiVorjahr,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					})
				]
			}
		}
	]
});
