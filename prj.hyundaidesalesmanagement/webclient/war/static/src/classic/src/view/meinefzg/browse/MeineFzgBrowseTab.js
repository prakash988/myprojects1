/**
 * Meine Fzg browse tab view
 *
 * @author Ladislav Solana
 * @since 05-Dec-19
 */

Ext.define('HDSM.view.meinefzg.browse.MeineFzgBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmMeineFzgBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.EnumMetadata',
		'HDSM.IconClassMap',
		'HDSM.component.form.StringCombo',
		'HDSM.i18n',
		'HDSM.modelGen.meinefzg.MeineFzgBrowseItemOTOModel',
		'HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel'
	],

	uses: [
		'HDSM.view.meinefzg.browse.MeineFzgBrowseTabController',
		'HDSM.view.meinefzg.browse.MeineFzgBrowseTabViewModel'
	],

	viewModel: { type: 'hdsmMeineFzgBrowseTabViewModel' },
	controller: 'hdsmMeineFzgBrowseTabController',

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: HDSM.i18n.text.MEINE_FHZ,

	bbar: [
		'->'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{meineFzgGridStore}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel.metadata.meineFzgListExportPermissionLevel.name,
				requestConfig: { method: 'POST' }
			},
			flex: 1,
			columns: function () {
				const metaData = HDSM.modelGen.meinefzg.MeineFzgBrowseItemOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;
				const getStringComboFilter = (storeName) => {
					return {
						xtype: 'hdsmStringCombo',
						operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
						bind: {
							store: `{${storeName}}`
						},
						listConfig: {
							minWidth: 240
						}
					}
				};
				return [
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.REGION,
						tooltip: HDSM.i18n.text.REGION_DES_AKTUELLEN_HAENDLERS,
						metadata: metaData.region,
						filter: getStringComboFilter('regionStore')
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.DISTRIKT,
						tooltip: HDSM.i18n.text.DISTRIKT_DES_AKTUELLEN_HAENDLERS,
						metadata: metaData.distrikt,
						filter: getStringComboFilter('districtStore')
					}),
					getCol({
						text: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_HAUPT_HDL_NR_,
						tooltip: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_HAUPT_HDL_NR_,
						metadata: metaData.hauptHaendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.lw.field.label.HAUPT_HDL_NAME,
						tooltip: HDSM.i18n.text.AKT_HAUPT_HDL_NAME_IM_AKTUELLEN_JAHR,
						metadata: metaData.hauptHaendlerName
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_NR,
						tooltip: HDSM.i18n.text.AKT_HDL_NR_DES_STANDORTS,
						metadata: metaData.haendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_NAME,
						tooltip: HDSM.i18n.text.AKT_HDL_NAME_DES_STANDORTS,
						metadata: metaData.haendlerName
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
						text: HDSM.i18n.text.FGN,
						tooltip: HDSM.i18n.text.FAHRGESTELLNUMMER,
						metadata: metaData.fgn
					}),
					getCol({
						text: HDSM.i18n.text.BESTELL_NR,
						tooltip: HDSM.i18n.text.BESTELLNUMMER,
						metadata: metaData.bestellungNummer
					}),
					getCol({
						text: HDSM.i18n.text.MODELLGRUPPE,
						tooltip: HDSM.i18n.text.MODELLGRUPPE,
						metadata: metaData.modellGruppeName,
						filter: getStringComboFilter('modellgruppeStore')
					}),
					getCol({
						text: HDSM.i18n.text.MODELL,
						tooltip: HDSM.i18n.text.MODELL,
						metadata: metaData.modellName,
						filter: getStringComboFilter('modellStore')
					}),
					getCol({
						text: HDSM.i18n.text.MODELLBEZEICHNUNG,
						tooltip: HDSM.i18n.text.MODELLBEZEICHNUNG,
						metadata: metaData.modellBezeichnung
					}),
					getCol({
						text: HDSM.i18n.text.MODELLCODE,
						tooltip: HDSM.i18n.text.MODELLCODE,
						metadata: metaData.modellCode
					}),
					getCol({
						text: HDSM.i18n.text.FSC_CODE,
						tooltip: HDSM.i18n.text.FSC_CODE,
						metadata: metaData.fscCode
					}),
					getCol({
						text: HDSM.i18n.text.MODELLJAHR,
						tooltip: HDSM.i18n.text.MODELLJAHR,
						metadata: metaData.modellJahr
					}),
					getCol({
						text: HDSM.i18n.text.AUSSTATTUNGSVARIANTE,
						tooltip: HDSM.i18n.text.AUSSTATTUNGSVARIANTE,
						metadata: metaData.ausstattungVariante
					}),
					getCol({
						text: HDSM.i18n.text.FARBE_AUSSEN,
						tooltip: HDSM.i18n.text.FARBE_AUSSEN,
						metadata: metaData.farbeAussen
					}),
					getCol({
						text: HDSM.i18n.text.FARBE_INNEN,
						tooltip: HDSM.i18n.text.FARBE_INNEN,
						metadata: metaData.farbeInnen
					}),
					getCol({
						text: HDSM.i18n.text.KRAFSTOFFART,
						tooltip: HDSM.i18n.text.KRAFSTOFFART,
						metadata: metaData.kraftstoffart
					}),
					getCol({
						text: HDSM.i18n.text.MOTORISIERUNG,
						tooltip: HDSM.i18n.text.MOTORISIERUNG,
						metadata: metaData.motorisierung
					}),
					getCol({
						text: HDSM.i18n.text.GETRIEBE,
						tooltip: HDSM.i18n.text.GETRIEBE,
						metadata: metaData.getriebe
					}),
					getCol({
						text: HDSM.i18n.text.AUSSTATTUNG,
						tooltip: HDSM.i18n.text.AUSSTATTUNG,
						metadata: metaData.ausstattung
					}),
					getCol({
						text: HDSM.i18n.text.AUFTRAGSART,
						tooltip: HDSM.i18n.text.AUFTRAGSART,
						metadata: metaData.auftragsart,
						filter: getStringComboFilter('auftragsartStore')
					}),
					getCol({
						text: HDSM.i18n.text.PHASE_BESTELLUNG,
						tooltip: HDSM.i18n.text.PHASE_BESTELLUNG,
						metadata: metaData.phaseBestellung,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: HDSM.EnumMetadata.meinefzg.MeineFzgBestellungPhase.systemName
						}
					}),
					getCol({
						text: HDSM.i18n.text.STATUS_BESTELLUNG,
						tooltip: HDSM.i18n.text.STATUS_BESTELLUNG,
						metadata: metaData.statusBestellung,
						filter: getStringComboFilter('statusBestellungStore')
					}),
					getCol({
						text: HDSM.i18n.text.STATUS_VOM,
						tooltip: HDSM.i18n.text.STATUS_VOM,
						metadata: metaData.statusDatumVon
					}),
					getCol({
						text: HDSM.i18n.text.BESTELLT_AM,
						tooltip: HDSM.i18n.text.BESTELLT_AM,
						metadata: metaData.bestellungDatum
					}),
					getCol({
						text: HDSM.i18n.text.BESTELL_HDL_NR,
						tooltip: HDSM.i18n.text.HDL_NR_DES_BESTELL_HAENDLERS,
						metadata: metaData.haendlerNummerAlsBestellung
					}),
					getCol({
						text: HDSM.i18n.text.BESTELL_HDL_NAME,
						tooltip: HDSM.i18n.text.HDL_NAME_DES_BESTELL_HAENDLERS,
						metadata: metaData.haendlerNameAlsBestellung
					}),
					getCol({
						text: HDSM.i18n.text.ALLOKATION_AM,
						tooltip: HDSM.i18n.text.ALLOKATION_AM,
						metadata: metaData.allokationDatum
					}),
					getCol({
						text: HDSM.i18n.text.WUNSCHLIEFERDATUM,
						tooltip: HDSM.i18n.text.WUNSCHLIEFERDATUM_TOOLTIP,
						metadata: metaData.wunschLieferDatum
					}),
					getCol({
						text: HDSM.i18n.text.BEST_STORNIERT,
						tooltip: HDSM.i18n.text.BEST_STORNIERT,
						metadata: metaData.bestellungStorniert,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.BEST_STORNO_AM,
						tooltip: HDSM.i18n.text.BEST_STORNO_AM,
						metadata: metaData.bestellungStornoDatum
					}),
					getCol({
						text: HDSM.i18n.text.PRODUZIERT_AM,
						tooltip: HDSM.i18n.text.PRODUZIERT_AM,
						metadata: metaData.productionDatum
					}),
					getCol({
						text: HDSM.i18n.text.ANKUNFT_IMP_AM,
						tooltip: HDSM.i18n.text.ANKUNFT_IMPORTEUR_AM,
						metadata: metaData.ankunftImporteurDatum
					}),
					getCol({
						text: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_LIEFERDATUM,
						tooltip: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_LIEFERDATUM,
						metadata: metaData.ankunftHaendlerDatum
					}),
					getCol({
						text: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_FAKTURA_DATUM,
						tooltip: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_FAKTURA_DATUM,
						metadata: metaData.fakturaDatum
					}),
					getCol({
						text: HDSM.i18n.text.STANDTAGE,
						tooltip: HDSM.i18n.text.STANDTAGE_GEMESSEN_AB_FAKTUR,
						metadata: metaData.standtageSeitFaktura
					}),
					getCol({
						text: HDSM.i18n.text.STANDTAGE_KLASSE,
						tooltip: HDSM.i18n.text.KLASSIFIZIERUNG_NACH_STANDTAGEN,
						metadata: metaData.standtageKlasseSeitFaktura,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: HDSM.EnumMetadata.meinefzg.MeineFzgTagenInterval.systemName
						}
					}),
					getCol({
						text: HDSM.i18n.text.FAKTUR_HDL_NR,
						tooltip: HDSM.i18n.text.HDL_NR_DES_FAKTURA_HAENDLERS,
						metadata: metaData.haendlerNummerAlsFaktura
					}),
					getCol({
						text: HDSM.i18n.text.FAKTUR_HDL_NAME,
						tooltip: HDSM.i18n.text.HDL_NAME_DES_FAKTURA_HAENDLERS,
						metadata: metaData.haendlerNameAlsFaktura
					}),
					getCol({
						text: HDSM.i18n.text.RECHNUNGS_NR,
						tooltip: HDSM.i18n.text.RECHNUNGS_NR,
						metadata: metaData.rechnungNummer
					}),
					getCol({
						text: HDSM.i18n.text.UPE,
						tooltip: HDSM.i18n.text.UNVERBINDLICHE_PREISEMPFEHLUNG,
						metadata: metaData.upe
					}),
					getCol({
						text: HDSM.i18n.text.HEP,
						tooltip: HDSM.i18n.text.HAENDLEREINSTANDSPREIS,
						metadata: metaData.hep
					}),
					getCol({
						text: HDSM.i18n.text.FAKT_STORNIERT_RUECKNAHME,
						tooltip: HDSM.i18n.text.FAKT_STORNIERT_ODER_RUECKGENOMMEN,
						metadata: metaData.fakturaStorniertOderRuecknahme,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.FAKT_STORO_AM,
						tooltip: HDSM.i18n.text.FAKT_STORO_AM,
						metadata: metaData.fakturaStornoDatum
					}),
					getCol({
						text: HDSM.i18n.text.RUECKNAHME_AM,
						tooltip: HDSM.i18n.text.RUECKNAHME_AM,
						metadata: metaData.kfzRuecknahmeDatum
					}),
					getCol({
						text: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_KAUFVERTRAGSDATUM,
						tooltip: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_KAUFVERTRAGSDATUM,
						metadata: metaData.kundenvertragDatum
					}),
					getCol({
						text: HDSM.i18n.text.KD_VERTRAG_ERFASST_AM,
						tooltip: HDSM.i18n.text.KUNDEN_VERTRAGSDATUM_ERFASST_AM,
						metadata: metaData.kundenvertragErfassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_KAUFVERTRAGSART,
						tooltip: HDSM.i18n.text.MEINEFZG_BROWSE_MEINEFZGBROWSETAB_COLUMN_KAUFVERTRAGSART,
						metadata: metaData.kundenvertragArt,
						filter: getStringComboFilter('kundenVertragsartStore')
					}),
					getCol({
						text: HDSM.i18n.text.ZULASSUNGSDATUM,
						tooltip: HDSM.i18n.text.ZULASSUNGSDATUM,
						metadata: metaData.zulassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.ZULASSUNG_ERFASST_AM,
						tooltip: HDSM.i18n.text.ZULASSUNG_ERFASST_AM,
						metadata: metaData.zulassungErfassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.ZULASSUNG_HDL_NR,
						tooltip: HDSM.i18n.text.HDL_NR_ZULASSUNGS_HAENDLERS,
						metadata: metaData.haendlerNummerAlsZulassung
					}),
					getCol({
						text: HDSM.i18n.text.ZULASSUNG_HDL_NAME,
						tooltip: HDSM.i18n.text.HDL_NAME_ZULASSUNGS_HAENDLERS,
						metadata: metaData.haendlerNameAlsZulassung
					}),
					getCol({
						text: HDSM.i18n.text.VERKAUFSTYP_CODE,
						tooltip: HDSM.i18n.text.CODE_DES_VERKAUFSTYPS_DER_ERSTZULASSUNG,
						metadata: metaData.verkaufstypCode,
						filter: getStringComboFilter('verkaufsTypCodeStore')
					}),
					getCol({
						text: HDSM.i18n.text.VERKAUFSTYP,
						tooltip: HDSM.i18n.text.VERKAUFSTYP_DER_ERSTZULASSUNG,
						metadata: metaData.verkaufstypName,
						filter: getStringComboFilter('verkaufsTypStore')
					}),
					getCol({
						text: HDSM.i18n.text.KENNZEICHEN,
						tooltip: HDSM.i18n.text.KENNZEICHEN,
						metadata: metaData.kfzKennzeichen
					}),
					getCol({
						text: HDSM.i18n.text.VERKAEUFER_ID,
						tooltip: HDSM.i18n.text.VERKAEUFER_ID,
						metadata: metaData.verkaeuferId,
						format: BC.utils.ComponentConstants.numberFormat.none
					}),
					getCol({
						text: HDSM.i18n.text.VERKAEUFERNAME,
						tooltip: HDSM.i18n.text.VERKAEUFERNAME,
						metadata: metaData.verkaeuferName
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDENNAME,
						tooltip: HDSM.i18n.text.ENDKUNDENNAME,
						metadata: metaData.endkundeName
					}),
					getCol({
						text: HDSM.i18n.text.GK_NR,
						tooltip: HDSM.i18n.text.GROSSKUNDENNUMMER,
						metadata: metaData.grosskundeNummer
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_ZULASUNG_AM,
						tooltip: HDSM.i18n.text.ENDKUNDEN_ZULASUNG_AM,
						metadata: metaData.endkundeZulassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_ZUL_ERFASST_AM,
						tooltip: HDSM.i18n.text.ENDKUNDEN_ZULASSUNG_ERFASST_AM,
						metadata: metaData.endkundeZulassungErfassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP_CODE,
						tooltip: HDSM.i18n.text.CODE_DES_ENDKUNDEN_VERKAUFSTYPS,
						metadata: metaData.endkundeVerkaufstypCode,
						filter: getStringComboFilter('endKundenVerkaufsTypCodeStore')
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP,
						tooltip: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP,
						metadata: metaData.endkundeVerkaufstypName,
						filter: getStringComboFilter('endKundenVerkaufsTypStore')
					}),
					getCol({
						text: HDSM.i18n.text.AFTER_HDL_ZULASSUNG,
						tooltip: HDSM.i18n.text.AFTER_HDL_ZULASSUNG_TOOLTIP,
						metadata: metaData.alterSeitHaendlerZulassung
					}),
					getCol({
						text: HDSM.i18n.text.ALTERSKLASSE,
						tooltip: HDSM.i18n.text.ALTERSKLASSE_TOOLTIP,
						metadata: metaData.alterKlasseSeitHaendlerZulassung,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: HDSM.EnumMetadata.meinefzg.MeineFzgTagenInterval.systemName
						}
					}),
					getCol({
						text: HDSM.i18n.text.STANDTAGE_AB_HDL_ANKUNFT,
						tooltip: HDSM.i18n.text.STANDTAGE_GEMESSEN_AB_ANKUNFT_HAENDLER,
						metadata: metaData.standtageSeitHaendlerAnkunft
					})

					,
					getCol({
						text: HDSM.i18n.text.GEPLANTES_EZ_EKV_DATUM_FAHRZEUG,
						tooltip: HDSM.i18n.text.GEPLANTES_EZ_EKV_DATUM_FAHRZEUG,
						metadata: metaData.plannedRegDateVin
					}),
					getCol({
						text: HDSM.i18n.text.GEPLANTER_EZ_EKV_TYP_FAHRZEUG,
						tooltip: HDSM.i18n.text.GEPLANTER_EZ_EKV_TYP_FAHRZEUG,
						metadata: metaData.plannedRegTypeVin
					}),
					getCol({
						text: HDSM.i18n.text.LIEFERUNG_SCHNELLSTMOGLICH_FAHRZEUG,
						tooltip: HDSM.i18n.text.LIEFERUNG_SCHNELLSTMOGLICH_FAHRZEUG,
						metadata: metaData.plannedRegAsapFlagVin
					}),
					getCol({
						text: HDSM.i18n.text.GEPLANTES_EZ_EKV_DATUM_BESTELLUNG,
						tooltip: HDSM.i18n.text.GEPLANTES_EZ_EKV_DATUM_BESTELLUNG,
						metadata: metaData.plannedRegDateOrder
					}),
					getCol({
						text: HDSM.i18n.text.GEPLANTER_EZ_EKV_TYP_BESTELLUNG,
						tooltip: HDSM.i18n.text.GEPLANTER_EZ_EKV_TYP_BESTELLUNG,
						metadata: metaData.plannedRegTypeOrder
					}),
					getCol({
						text: HDSM.i18n.text.LIEFERUNG_SCHNELLSTMOGLICH_BESTELLUNG,
						tooltip: HDSM.i18n.text.LIEFERUNG_SCHNELLSTMOGLICH_BESTELLUNG,
						metadata: metaData.plannedRegAsapFlagOrder
					}),
					getCol({
						text: HDSM.i18n.text.WUNSCHLIEFERDATUM1,
						tooltip: HDSM.i18n.text.WUNSCHLIEFERDATUM1,
						metadata: metaData.requestedDeliveryDate
					}),
					getCol({
						text: HDSM.i18n.text.FAHRZEUGSTANDORT_HMD,
						tooltip: HDSM.i18n.text.FAHRZEUGSTANDORT_HMD,
						metadata: metaData.vehicleLocationDescription
					}),
					getCol({
						text: HDSM.i18n.text.FAHRZEUGSTATUS_1_CODE,
						tooltip: HDSM.i18n.text.FAHRZEUGSTATUS_1_CODE,
						metadata: metaData.primaryStatus
					}),
					getCol({
						text: HDSM.i18n.text.FAHRZEUGSTATUS_1,
						tooltip: HDSM.i18n.text.FAHRZEUGSTATUS_1,
						metadata: metaData.primaryStatusDescription
					}),
					getCol({
						text: HDSM.i18n.text.FAHRZEUGSTATUS_2_CODE,
						tooltip: HDSM.i18n.text.FAHRZEUGSTATUS_2_CODE,
						metadata: metaData.secondaryStatus
					}),
					getCol({
						text: HDSM.i18n.text.FAHRZEUGSTATUS_2,
						tooltip: HDSM.i18n.text.FAHRZEUGSTATUS_2,
						metadata: metaData.secondaryStatusDescription
					}),
					getCol({
						text: HDSM.i18n.text.VORAUSSICHTLICHES_ANKUNFTSDATUM_IM_PDI,
						tooltip: HDSM.i18n.text.VORAUSSICHTLICHES_ANKUNFTSDATUM_IM_PDI,
						metadata: metaData.etaDate
					}),
					getCol({
						text: HDSM.i18n.text.PRODUKTIONSSTATUS,
						tooltip: HDSM.i18n.text.PRODUKTIONSSTATUS,
						metadata: metaData.productionStatus
					}),
					getCol({
						text: HDSM.i18n.text.FARBE_AUSSEN_CODE,
						tooltip: HDSM.i18n.text.FARBE_AUSSEN_CODE,
						metadata: metaData.extColorCode
					}),
					getCol({
						text: HDSM.i18n.text.FARBE_INNEN_CODE,
						tooltip: HDSM.i18n.text.FARBE_INNEN_CODE,
						metadata: metaData.intColorCode
					})
				]
			}
		}
	]
});
