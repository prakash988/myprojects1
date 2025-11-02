/**
 *  planer browse tab view
 *
 * @author vladislav.kostka
 * @since 29.01.2019
 */

Ext.define('HDSM.view.lwplaner.browse.AsfPlanerBrowseTab', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTab',
	alias: 'widget.hdsmAsfPlanerBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.utils.ClassicGridUtils',
		'HDSM.IconClassMap',
		'HDSM.i18n',
		'HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewItemOTOModel',
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTabController',
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTabViewModel',
		'HDSM.view.lwplaner.detail.AsfPlanerDetailTab'
	],

	uses: [
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTabController',
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTabViewModel',
	],

	controller: 'hdsmLwPlanerBrowseTabController',

	listeners: {
		render: 'onRender',
	},

	viewModel: {
		type: 'hdsmLwPlanerBrowseTabViewModel'
	},

	title: HDSM.i18n.text.LWPLANER_BROWSE_LWPLANERBROWSETABVIEWMODEL_TITLE_ASF_HANDLER,

	config: {
		detailTabConfig: { xtype: 'hdsmAsfPlanerDetailTab' },
		planerType: 'asf'
	},

	bbar: [
		'->',
		{
			width: 150,
			iconCls: 'icon-button-report',
			reference: 'reportJahresButton',
			menu: [],
			bind: {
				behavior: '{reportButtonBehavior}',
				text: '{reportJahresButtonLabel}',
			}
		},
		{
			//width: 135,
			iconCls: 'icon-button-report',
			reference: 'reportButton',
			menu: [],
			bind: {
				behavior: '{reportButtonBehavior}',
				text: '{reportButtonLabel}',
			}
		},
		{
			xtype: 'tbseparator',
			bind: {
				// hide separator if report button is not visible
				behavior: '{reportButtonBehavior}'
			}
		},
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

	planerGridColumns: function () {
		const parentCols = this.callParent();
		const metaData = HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewItemOTOModel.metadata;
		const getCol = BC.utils.ClassicGridUtils.getColumnByType;
		const lwCols = [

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
				metadata: metaData.isNeuwagenHaendler,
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
				text: HDSM.i18n.text.text.lw.field.LABEL2,
				tooltip: HDSM.i18n.text.text.lw.field.LABEL5,
				metadata: metaData.isLwMessung,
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
				text: HDSM.i18n.text.text.lw.field.LABEL,
				tooltip: HDSM.i18n.text.text.lw.field.LABEL4,
				metadata: metaData.jvzEinstufungLw
			}),
			getCol({
				text: HDSM.i18n.text.JVZ_POOLING,
				tooltip: HDSM.i18n.text.JVZ_POOLING,
				metadata: metaData.jvzPooling
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.LABEL6,
				tooltip: HDSM.i18n.text.text.lw.field.LABEL7,
				metadata: metaData.lwMindestens
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.LABEL1,
				tooltip: HDSM.i18n.text.text.lw.field.LABEL3,
				metadata: metaData.lwMindestensVorjahr
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.label.GEWERTET,
				tooltip: HDSM.i18n.text.text.lw.field.label.ANZAHL_AKTUELL_GEWERTETER_FZG_ORDERS,
				metadata: metaData.gewertet
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.label.GEW_OHNE_KARENZ,
				tooltip: HDSM.i18n.text.text.lw.field.label.ANZAHL_AKTUELL_GEWERTETER_FZG_ORDERS_OHNE_BERUECKSICHTIGUNG_VON_KARRENZZEITEN,
				metadata: metaData.gewertetOhneKarenz
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.label.ANZAHL_ROT,
				tooltip: HDSM.i18n.text.text.lw.field.label.ANZAHL_MODELLGRUPPEN_BEI_DENEN_RICHTLINIE_AKTUELL_NICHT_ERFUELLT_IST,
				metadata: metaData.anzahlRot
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.label.ANZAHL_GRAU,
				tooltip: HDSM.i18n.text.text.lw.field.label.ANZAHL_MODELLGRUPPEN_BEI_DENEN_RICHTLINIE_AKTUELL_NUR_DURCH_KARENZ_ERFUELLT_IST,
				metadata: metaData.anzahlGrau
			}),
			getCol({
				text: HDSM.i18n.text.text.lw.field.LABEL8,
				tooltip: HDSM.i18n.text.text.lw.field.label.ERFUELLUNG_DER_RICHTLINIE_AKTUELL_JA_NEIN,
				metadata: metaData.isLwOk,
				iconMapper: HDSM.IconClassMap,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: HDSM.IconClassMap,
					addEmptyValue: true
				}
			})
		];

		return parentCols.concat(lwCols);
	},
});
