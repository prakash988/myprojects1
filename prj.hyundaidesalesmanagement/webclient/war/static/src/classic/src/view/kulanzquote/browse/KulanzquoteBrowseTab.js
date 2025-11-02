/**
 * Kulanzquote browse tab view
 */
Ext.define('HDSM.view.kulanzquote.browse.KulanzquoteBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmKulanzquoteBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.IconClassMap',
		'HDSM.i18n',
		'HDSM.view.kulanzquote.browse.KulanzquoteBrowseTabController',
		'HDSM.view.kulanzquote.browse.KulanzquoteBrowseTabViewModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'HDSM.modelGen.anfrage.KulanzquoteBrowseViewItemOTOModel',
		'HDSM.view.haendler.detail.HaendlerDetailTab'
	],

	controller: 'hdsmKulanzquoteBrowseTabController',
	viewModel: {
		type: 'hdsmKulanzquoteBrowseTabViewModel'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$KulanzquoteBrowseTab-title||Kulanzquote##"),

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
			reference: 'kulanzquoteGrid',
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
				const metaData = HDSM.modelGen.anfrage.KulanzquoteBrowseViewItemOTOModel.metadata;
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
								return this.getRawValue();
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
					}),

					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$KulanzquoteBrowseTab-column||AnzahlKulanz##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$KulanzquoteBrowseTab-column||AnzahlKulanz##"),
						metadata: metaData.anzahlKulanz
					}),
					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$KulanzquoteBrowseTab-column||Quote (in %)##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$KulanzquoteBrowseTab-column||Quote (in %)##"),
						metadata: metaData.quote
					})
				]
			}
		}
	]
});
