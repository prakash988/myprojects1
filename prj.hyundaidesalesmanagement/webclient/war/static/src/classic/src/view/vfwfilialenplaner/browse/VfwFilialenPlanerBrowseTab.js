/**
 *  planer browse tab view
 *
 * @author vladislav.kostka
 * @since 29.01.2019
 */

Ext.define('HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTab', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTab',
	alias: 'widget.hdsmVfwFilialenPlanerBrowseTab',

	requires: [
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailTab',
		'HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTabController',
		'BC.utils.ClassicGridUtils',
		'BC.EnumMetadata',
		'HDSM.i18n',
		'BC.component.form.BooleanCombo',
		'HDSM.IconClassMap',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo'
	],

	uses: [
		'HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewItemOTOModel',
		'HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTabController',
		'HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTabViewModel'
	],

	controller: 'hdsmVfwFilialenPlanerBrowseTabController',
	viewModel:  'hdsmVfwFilialenPlanerBrowseTabViewModel',

	listeners: {
		render: 'onRender',
	},



	title: HDSM.i18n.text.VORFUHRWAGEN_FILIALEN_HANDLER ,

	config: {
		detailTabConfig: { xtype: 'hdsmVfwFilialenPlanerDetailTab' }
	},

	planerGridColumns: function () {

		const parentCols = this.callParent();
		const metaData = HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewItemOTOModel.metadata;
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
				text: HDSM.i18n.text.VFW_FILIALEN_MESSUNG,
				tooltip: HDSM.i18n.text.ERFOLGT_AKTUELL_EINE_VFW_FILIALEN_MESSUNG___JA_NEIN_,
				metadata: metaData.istVfwMessung,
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
				metadata: metaData.haendlerArtBezeichnung,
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
			}),
			getCol({
				text: HDSM.i18n.text.JVZ_EINSTUFUNG_VFW2,
				tooltip: HDSM.i18n.text.FUR_VORFUHRWAGENPLANER_EINSTUFUNG_GENUTZTES_ABWEICHENDES_JVZ,
				metadata: metaData.jvzEinstufungVfw
			}),
			getCol({
				text: HDSM.i18n.text.JVZ_POOLING,
				tooltip: HDSM.i18n.text.JVZ_POOLING,
				metadata: metaData.jvzPooling
			}),
			getCol({
				text:  HDSM.i18n.text.VFW_MIND_,
				tooltip: HDSM.i18n.text.MINDESTANZAHL_VORFUHRWAGEN,
				metadata: metaData.vfwMindestens
			}),
			getCol({
				text:  HDSM.i18n.text.VFW_MIND__VORJAHR,
				tooltip:  HDSM.i18n.text.MINDESTANZAHL_VORFUHRWAGEN_VORJAHR,
				metadata: metaData.vfwMindestensVorjahr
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
				text: HDSM.i18n.text.VFW_OK_,
				tooltip: HDSM.i18n.text.text.lw.field.label.ERFUELLUNG_DER_RICHTLINIE_AKTUELL_JA_NEIN,
				metadata: metaData.istVfwOk,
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
