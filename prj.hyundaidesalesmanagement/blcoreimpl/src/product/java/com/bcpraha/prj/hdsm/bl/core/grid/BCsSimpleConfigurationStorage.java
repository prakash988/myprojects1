package com.bcpraha.prj.hdsm.bl.core.grid;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.BCiGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageAnlassGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBenutzerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnFbcVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnHaendlerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKulanzquoteGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKundenauftragsbankFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnLwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnReportArchivGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVbMonitorGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwFillialenPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;

/**
 * <p>
 * Title: {@link BCsSimpleConfigurationStorage}
 * </p>
 * <p>
 * Description: Simple static configuration storage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: $
 * @date 7.2.2013 9:47:01
 */
public class BCsSimpleConfigurationStorage {

	// Minimal date and time width to ensure that also time is fully visible. User can use a higher width. Typically when the column title is long.
	private static final int STANDARD_DATE_AND_TIME_WIDTH = 135;

	private static final Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> STORAGE =
			Collections.unmodifiableMap(putAll(

					Stream.of(
							// Default configurations for view types go here:
							entry(BCnBenutzerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultUserConfiguration),
							entry(BCnHaendlerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultHaendlerGridConfiguration),
							entry(BCnLwPlanerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultLwPlanerGridConfiguration),
							entry(BCnVfwPlanerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultVfwPlanerGridConfiguration),
							entry(
									BCnVfwFillialenPlanerGridViewType.class,
									BCsSimpleConfigurationStorage::createDefaultVfwFillialenPlanerGridConfiguration),
							entry(BCnFbcVfwPlanerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultFbcPlanerGridConfiguration),
							entry(BCnVbMonitorGridViewType.class, BCsSimpleConfigurationStorage::createDefaultVbMonitorGridConfiguration),
							entry(BCnReportArchivGridViewType.class, BCsSimpleConfigurationStorage::createDefaultReportArchivGridConfiguration),
							entry(BCnMeineFzgGridViewType.class, BCsSimpleConfigurationStorage::createDefaultMeineFzgGridConfiguration),
							entry(BCnAnfrageGridViewType.class, BCsSimpleConfigurationStorage::createDefaultAnfrageGridConfiguration)
					).collect(
							HashMap::new,
							(aResult, aEntry) -> Stream.of(aEntry.getKey().getEnumConstants()).forEach(e -> aResult.put(e, aEntry.getValue())),
							BCsSimpleConfigurationStorage::putAll),

					Stream.<Map.Entry<BCiGridViewType, Supplier<BCiGridConfigurationOTO>>>of(

							// Specific configurations for particular view type constants go here:
							// entry(BCnXxxViewType.SOMETHING, BCsSimpleConfigurationStorage::createXxxConfiguration)
							entry(
									BCnKundenauftragsbankFahrzeugeGridViewType.DEFAULT,
									BCsSimpleConfigurationStorage::createDefaultKundenauftragsbankFahrzeugeGridConfiguration),
							entry(
									BCnKundenauftragsbankFahrzeugeGridViewType.DEALER,
									BCsSimpleConfigurationStorage::createDealerKundenauftragsbankFahrzeugeGridConfiguration),
							entry(BCnAnfrageAnlassGridViewType.DEFAULT, BCsSimpleConfigurationStorage::createDefaultAnfrageAnlassGridConfiguration),
							entry(BCnKulanzquoteGridViewType.DEFAULT,BCsSimpleConfigurationStorage::createDefaultKulanzquoteGridConfiguration)
					).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))));

	/**
	 * @return the new storage
	 */
	public static Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> getStorage() {
		return STORAGE;
	}

	private static <K extends BCiGridViewType> Map.Entry<Class<K>, Supplier<BCiGridConfigurationOTO>> entry(
			Class<K> aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);
	}

	private static Map.Entry<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> entry(
			BCiGridViewType aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);
	}

	private static <K, V, T extends Map<K, V>> T putAll(T aM1, T aM2) {
		aM1.putAll(aM2);
		return aM1;
	}

	private static BCigdGridConfigFieldOTO getField(String aName, Boolean aSelected, Integer aWidth) {
		BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
		field.setName(aName);
		field.setIsSelected(aSelected);
		field.setWidth(aWidth);
		return field;
	}

	private static BCiGridConfigurationOTO createDefaultUserConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("User default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.NACHNAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_AKTIV, true, 80 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.NACHNAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.VORNAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.EMAIL, true, 160 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_IDENT, true, 95 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.GEAENDERT_AM, false, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.CHANGED_BY_USER_NAME, false, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.ANGELEGT_AM, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 130 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG, true, 130 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LIST, true, 80 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.FUNKTION_BEZEICHNUNG, false, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.FUNKTION_CODE, false, 70 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.LETZTER_LOGIN, true, 95 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.BENUTZER_ROLLEN, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_ROLLEN, true, 100 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_ERSTELLUNG_DATUM, false, 95 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_AENDERUNG_DATUM, false, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.REGION_LIST, true, 80 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.PHONE, false, 100 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.ID_BENUTZER, false, 100 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDealerKundenauftragsbankFahrzeugeGridConfiguration() {

		return createKundenauftragsbankFahrzeugeGridConfiguration(true);
	}

	private static BCiGridConfigurationOTO createDefaultKundenauftragsbankFahrzeugeGridConfiguration() {

		return createKundenauftragsbankFahrzeugeGridConfiguration(false);
	}

	private static BCiGridConfigurationOTO createDefaultAnfrageAnlassGridConfiguration() {
		return createAnfrageAnlassGridConfiguration(false);
	}

	private static BCiGridConfigurationOTO createDefaultAnfrageGridConfiguration() {
		return createAnfrageGridConfiguration(false);
	}

	private static BCiGridConfigurationOTO createDefaultKulanzquoteGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Kulanzquote default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER, false, 100 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ACTIVE, true, 80 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.REGION, true, 60 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 60 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER, true, 120 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART, true, 130 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ANZAHL_KULANZ, true, 85 },
				{ BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.QUOTE, true, 85 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}
	private static BCiGridConfigurationOTO createAnfrageAnlassGridConfiguration(boolean aIsDealer) {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("AnfrageAnlass " + (aIsDealer ? "dealer" : "default") + " configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE_ANLASS);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		if (aIsDealer) {
			Object[][] fieldArrayDealer = new Object[][] {

			};

			convertToFields(fields, fieldArrayDealer);
		}
		else {
			Object[][] fieldArrayDeafult = new Object[][] {
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE_ANLASS, false, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.AKTIV, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP_BEZEICHNUNG, true, 100 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BEZEICHNUNG, true, 240 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.CREATE_DATE, true, 100 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.CREATE_USER, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.DATUM_VORBEREITET, true, 100 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BENUTZER_ALS_VORBEREITET, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.IST_GEPRUEFT, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.DATUM_GEPRUEFT, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BENUTZER_ALS_GEPRUEFT_DURCH, true, 180 }

			};

			convertToFields(fields, fieldArrayDeafult);
		}
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createAnfrageGridConfiguration(boolean aIsDealer) {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Anfrage " + (aIsDealer ? "dealer" : "default") + " configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		if (aIsDealer) {
			Object[][] fieldArrayDealer = new Object[][] {

			};

			convertToFields(fields, fieldArrayDealer);
		}
		else {
			Object[][] fieldArrayDeafult = new Object[][] {
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE, false, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_NEU_FUER_ADMIN, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_MIT_KULANZ, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_NR, true, 80 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE_TYP, true, 100 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANLASS, true, 200 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.REGION, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DLV, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.STATUS, true, 240 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 240 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_NR, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_ORT, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.BEARBEITER, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.KULANZ_CORE, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.OFFER_FREIGABE, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.LESEBESTAETIGUNG_FEHLT_VON, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_STATUS_FINAL, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE, true, 200 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_DURCH, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_AM, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_DURCH, true, 150 },
					{ BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_AM, true, 150 },

			};

			convertToFields(fields, fieldArrayDeafult);
		}
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createKundenauftragsbankFahrzeugeGridConfiguration(boolean aIsDealer) {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("KundenauftragsbankFahrzeuge " + (aIsDealer ? "dealer" : "default") + " configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		if (aIsDealer) {
//			Object[][] fieldArrayDealer = new Object[][] {
//					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 80 },
//					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAUPT_HDL_NR, true, 120 },
//					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FGN, true, 140 }
//			};
//
//			convertToFields(fields, fieldArrayDealer);
//		}
//		else {
			Object[][] fieldArrayDeafult = new Object[][] {
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 80 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAUPT_HDL_NR, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HDL_NR, true, 100 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HDL_NAME, true, 150 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.PRODUKTIONSSTATUS, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.GEPLANTES_ERSTZULASSUNGSDATUM, true, 70 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.BESTELL_NR, true, 90 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FSC_CODE, true, 140 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELL, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELLBEZEICHNUNG, true, 150 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FARBE, true, 180 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FGN, true, 140 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDEN_NAME, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.KD_VERTRAGSDATUM, true, 100 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.KD_VERTRAGSART, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FAKTURIERT_AM, true, 100 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ANKUNFT_HDL_AM, true, 100 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_FAKTURIERUNG, true, 170 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_LIEFERUNG, true, 170 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_DATUM, true, 120 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_ERFASST_AM, true, 150 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNGSTYP, true, 85 },
					{ BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_HDL_NR, true, 150 }
			};

			convertToFields(fields, fieldArrayDeafult);
//		}
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultHaendlerGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Haendler default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER, false, 100 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ACTIVE, true, 80 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.SALES_EROFFNUNG, false, 130 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG, false, 140 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.REGION, true, 60 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 60 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER, true, 120 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART, true, 130 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultLwPlanerGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("LW-Planer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV, true, 80 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROFFNUNG, false, 130 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG, false, 140 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.REGION, true, 60 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT, true, 60 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_LW_MESSUNG, true, 95 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART, true, 130 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_LW, true, 140 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING, true, 140 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.LW_MINDESTENS, true, 75 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.LW_MINDESTENS_VORJAHR, false, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET, true, 80 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ, true, 120 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT, true, 80 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU, true, 90 },
				{ BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_LW_OK, true, 80 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultVfwFillialenPlanerGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("VFW-Planer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROEFFNUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG_DATUM, false, 140 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.REGION_NAME, true, 60 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_CODE, true, 60 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_MESSUNG, true, 110 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG, true, 130 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{
						BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true,
						100
				},
				{
						BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120
				},
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{
						BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_VFW, true,
						150
				},
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING, true, 150 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS, true, 95 },
				{
						BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS_VORJAHR,
						false, 120
				},
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU, true, 90 },
				{ BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_OK, true, 90 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultVfwPlanerGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("VFW-Planer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROEFFNUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG_DATUM, false, 140 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.REGION_NAME, true, 60 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_CODE, true, 60 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_MESSUNG, true, 110 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG, true, 130 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_VFW, true, 150 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING, true, 150 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS, true, 95 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS_VORJAHR, false, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ, true, 120 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT, true, 80 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU, true, 90 },
				{ BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_OK, true, 90 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFbcPlanerGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("FBC-VFW-Planer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV, true, 80 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROEFFNUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG_DATUM, false, 140 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.REGION_NAME, true, 60 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_CODE, true, 60 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_FBC_MESSUNG, true, 110 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG, true, 130 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_VFW, true, 150 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING, true, 150 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.FBC_MINDESTENS, true, 95 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.FBC_MINDESTENS_VORJAHR, false, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET, true, 80 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ, true, 120 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT, true, 80 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU, true, 90 },
				{ BCcgTOMetadata.PLANER_FBCVFWPLANER_BROWSE_FBC_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_FBC_OK, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultVbMonitorGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("VB-Monitor default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.AKTIV, true, 80 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_NEUWAGEN_HAENDLER, true, 50 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.SALES_EROEFFNUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.SALES_KUENDIGUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.REGION_NAME, true, 60 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.DISTRIKT_CODE, true, 60 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.DISTRIKT_LEITER_NAME, true, 120 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_VB_MESSUNG, true, 110 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_ART, true, 130 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_ORT, true, 120 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NAME, true, 120 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ, true, 50 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ_VORJAHR, false, 85 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ_EINSTUFUNG_VB, true, 140 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.ANZAHL_ZULASSUNGEN_IM_AKT_JAHR, true, 120 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST80_PROZENT_ZIELERREICH, true, 90 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_LW_HALTUNG, true, 90 },
				{ BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_HGSI_VORJAHR, true, 90 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultReportArchivGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Report-Archiv default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.AUSGEFUHRT_AM);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.ID, false, 0 },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.REPORT_TYP, true, 110 },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.DATENSTAND, true, 130 },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.AUSGEFUHRT_AM, true, STANDARD_DATE_AND_TIME_WIDTH },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.AUSGEFUHRT_DURCH, true, STANDARD_DATE_AND_TIME_WIDTH },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.ROLLE_BEZEICHNUNG, true, 130 },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.PARAMETER, true, 230 },
				{ BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.PARAMETER_BESCHREIBUNG, true, 630 }

		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultMeineFzgGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Meine Fahrzeuge default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_NUMMER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION, true, 60 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT, true, 60 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER, true, 70 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NAME, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FGN, true, 150 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_NUMMER, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_GRUPPE_NAME, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_NAME, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_BEZEICHNUNG, true, 140 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_CODE, false, 60 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FSC_CODE, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_JAHR, false, 80 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUSSTATTUNG_VARIANTE, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FARBE_AUSSEN, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FARBE_INNEN, false, 90 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KRAFTSTOFFART, false, 140 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MOTORISIERUNG, false, 90 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.GETRIEBE, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUSSTATTUNG, false, 160 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUFTRAGSART, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_BESTELLUNG, true, 150 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_DATUM_VON, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_BESTELLUNG, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_BESTELLUNG, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALLOKATION_DATUM, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.WUNSCH_LIEFER_DATUM, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNIERT, true, 80 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNO_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRODUCTION_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ANKUNFT_IMPORTEUR_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ANKUNFT_HAENDLER_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_SEIT_FAKTURA, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_KLASSE_SEIT_FAKTURA, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_FAKTURA, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_FAKTURA, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.RECHNUNG_NUMMER, true, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.UPE, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HEP, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_STORNIERT_ODER_RUECKNAHME, true, 80 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_STORNO_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KFZ_RUECKNAHME_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ERFASSUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ART, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ZULASSUNG_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ZULASSUNG_ERFASSUNG_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_ZULASSUNG, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_ZULASSUNG, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_NAME, true, 160 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KFZ_KENNZEICHEN, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAEUFER_ID, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAEUFER_NAME, false, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_NAME, null, 120 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.GROSSKUNDE_NUMMER, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME, true, 160 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_SEIT_HAENDLER_ZULASSUNG, true, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG, true, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_SEIT_HAENDLER_ANKUNFT, true, 100 },

				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_DATE_VIN, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_TYPE_VIN, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_ASAP_FLAG_VIN, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_DATE_ORDER, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_TYPE_ORDER, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_ASAP_FLAG_ORDER, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REQUESTED_DELIVERY_DATE, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VEHICLE_LOCATION_DESCRIPTION, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRIMARY_STATUS, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRIMARY_STATUS_DESCRIPTION, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.SECONDARY_STATUS, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.SECONDARY_STATUS_DESCRIPTION, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ETA_DATE, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRODUCTION_STATUS, false, 130 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.EXT_COLOR_CODE, false, 100 },
				{ BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.INT_COLOR_CODE, false, 100 },

		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static void convertToFields(List<BCiGridConfigFieldOTO> aFields, Object[][] aFieldArray) {
		for (Object[] objects : aFieldArray) {
			BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
			field.setName((String) objects[0]);
			field.setIsSelected((Boolean) objects[1]);
			field.setWidth((Integer) objects[2]);
			aFields.add(field);
		}
	}

	private static BCigdGridConfigurationOTO createEmptyConfiguration() {
		BCigdGridConfigurationOTO gridConfig = new BCcgdGridConfigurationOTO();
		gridConfig.setIdGridConfig(null);
		gridConfig.setName(null);
		gridConfig.setRecordCount(null);
		gridConfig.setAdvancedCriteria(null);
		gridConfig.setSimpleCriteria(null);
		gridConfig.setFields(null);
		gridConfig.setSort(null);
		gridConfig.setSimpleCriteria(BCsFilterUtils.createAnd());
		return gridConfig;
	}

}
