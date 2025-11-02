/**
 * Haendler browse tab view
 *
 * @author jakub.moravec
 * @since 20.07.2020
 */
Ext.define('HDSM.view.haendler.browse.HaendlerBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmHaendlerBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.IconClassMap',
		'HDSM.i18n',
		'HDSM.modelGen.haendler.HaendlerBrowseViewItemOTOModel',
		'HDSM.view.haendler.browse.HaendlerBrowseTabController',
		'HDSM.view.haendler.browse.HaendlerBrowseTabViewModel',
		'HDSM.view.haendler.detail.HaendlerDetailTab'
	],

	controller: 'hdsmHaendlerBrowseTabController',
	viewModel: {
		type: 'hdsmHaendlerBrowseTabViewModel'
	},

	title: HDSM.i18n.text.HANDLER,

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	config: {
		detailTabConfig: { xtype: 'hdsmHaendlerDetailTab' }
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
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail',
			},
			columns: function () {
				const metaData = HDSM.modelGen.haendler.HaendlerBrowseViewItemOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [

					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HDL_AKTIV,
						tooltip: HDSM.i18n.text.HAENDLER_AKTIV_JA_NEIN,
						metadata: metaData.active,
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
						metadata: metaData.neuwagenHaendler,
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
						metadata: metaData.salesEroffnung
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.SALES_KUENDIGUNG_ZUM,
						tooltip: HDSM.i18n.text.text.lw.field.label.SALES_KUENDIGUNG_ZUM,
						metadata: metaData.salesKuendigung
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.REGION,
						tooltip: HDSM.i18n.text.text.lw.field.label.REGION,
						metadata: metaData.region
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.DISTRIKT,
						tooltip: HDSM.i18n.text.text.lw.field.label.DISTRIKT,
						metadata: metaData.distrikt
					}),
					getCol({
						text: HDSM.i18n.text.DLV,
						tooltip: HDSM.i18n.text.text.lw.field.label.DISTRIKT_LEITER,
						metadata: metaData.distriktLeiter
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
						text: HDSM.i18n.text.POOLING_HAUPT_HDL_NUMMER,
						tooltip: HDSM.i18n.text.POOLING_HAUPT_HDL_NUMMER,
						metadata: metaData.hauptPoolingHaendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.POOLING_HAUPT_HDL_NAME,
						tooltip: HDSM.i18n.text.POOLING_HAUPT_HDL_NAME,
						metadata: metaData.hauptPoolingHaendlerName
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
					})
				]
			}
		}
	]
});
