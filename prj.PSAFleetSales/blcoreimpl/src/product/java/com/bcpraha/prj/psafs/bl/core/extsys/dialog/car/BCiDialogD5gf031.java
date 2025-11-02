package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiDialogD5gf031}
 * </p>
 * <p>
 * Description: Dialog data "D5GF031"
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 18. 11. 2015 13:50:58
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiDialogD5gf031 extends BCiDialogDataIdentification, BCiDialogCarLcdvCode {

	@CSVColumnMapping(names = "INDPOS", ord = 5, wordLengths = 1)
	@Override
	String getPosition();

	@CSVColumnMapping(names = "FAMILLE", ord = 6, wordLengths = 4)
	@Override
	String getCarLineCode();

	@CSVColumnMapping(names = "SILHOUE", ord = 7, wordLengths = 2)
	@Override
	String getCarBodyCode();

	@CSVColumnMapping(names = "FINITIO", ord = 8, wordLengths = 1)
	@Override
	String getCarDesignCode();

	@CSVColumnMapping(names = "MOTEUR", ord = 9, wordLengths = 2)
	@Override
	String getCarEngineType();

	@CSVColumnMapping(names = "BOITE", ord = 10, wordLengths = 1)
	@Override
	String getCarGearType();

	@CSVColumnMapping(names = "ZONCONC", ord = 11, wordLengths = 2)
	@Override
	String getCarCountryCode();

	@CSVColumnMapping(names = "CLICONC", ord = 12, wordLengths = 2)
	@Override
	String getCarCustomerSegment();

	@CSVColumnMapping(names = "AAMODEL", ord = 13, wordLengths = 1)
	@Override
	String getCarModelYear();

	@CSVColumnMapping(names = "MODIFAA", ord = 14, wordLengths = 1)
	@Override
	String getCarModelYearVersion();

	@CSVColumnMapping(names = "HABEXTT", ord = 15, wordLengths = 2)
	@Override
	String getCarExternalEquipment();

	@CSVColumnMapping(names = "HABEXTC", ord = 16, wordLengths = 2)
	@Override
	String getCarExternalColourCode();

	@CSVColumnMapping(names = "HABINTT", ord = 17, wordLengths = 2)
	@Override
	String getCarInternalEquipment();

	@CSVColumnMapping(names = "HABINTC", ord = 18, wordLengths = 2)
	@Override
	String getCarInternalColourCode();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCPER", ord = 19, wordLengths = 4)
	String getOption1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCGES", ord = 20, wordLengths = 4)
	String getOption2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATAPAR", ord = 21, wordLengths = 8, metadata = "yyyyMMdd")
	Date getEingangMarckolsheim();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATAFF2", ord = 22, wordLengths = 8, metadata = "yyyyMMdd")
	Date getZuteilungsdatum();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CCREAFF", ord = 23, wordLengths = 6)
	String getHaendlernummerZugeteilt();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CCREPHY", ord = 24, wordLengths = 6)
	String getDealerNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMCCRE", ord = 25, wordLengths = 6)
	String getOrderNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATPCDE", ord = 26, wordLengths = 8, metadata = "yyyyMMdd")
	Date getOrderDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPCCRE", ord = 27, wordLengths = 1)
	String getBestellart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "AAAAMM", ord = 28, wordLengths = 6)
	String getAnrechnungsmonat();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPUTIL", ord = 29, wordLengths = 1)
	String getCustomerContractUsageType();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDCCE2", ord = 30, wordLengths = 1)
	String getVorfuehrwagenbonus();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDDEMO", ord = 31, wordLengths = 1)
	String getIndikator();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ADRLIV", ord = 32, wordLengths = 6)
	String getHaendlernummerAngeliefert();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "COUTITR", ord = 33, wordLengths = 12)
	BigDecimal getRechnungpreisBrutto();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATVENT", ord = 34, wordLengths = 8, metadata = "yyyyMMdd")
	Date getEingabederZulassung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATDGAR", ord = 35, wordLengths = 8, metadata = "yyyyMMdd")
	Date getFirstRegistrationDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ZUL_OKAY", ord = 36, wordLengths = 1)
	String getZulassungInnerhalb3Tage();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATVEVD", ord = 37, wordLengths = 8, metadata = "yyyyMMdd")
	Date getVerkaufVorfuehhrwagen();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATREGL", ord = 38, wordLengths = 8, metadata = "yyyyMMdd")
	Date getAbloessedatum();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ZULAMELD", ord = 39, wordLengths = 6, metadata = "yyyyMMdd")
	String getZulassungKBA();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODMRES", ord = 40, wordLengths = 2)
	String getReservekennzeichen();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "BRIEF", ord = 41, wordLengths = 8)
	String getKFZBriefnummer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBVERS", ord = 42, wordLengths = 20)
	String getCarModelVersion();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBTITR", ord = 43, wordLengths = 32)
	String getBezeichnungTitel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "RGNR", ord = 44, wordLengths = 8)
	String getRechnungsnummer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "RGDAT", ord = 45, wordLengths = 8, metadata = "yyyyMMdd")
	Date getRechnungsdatum();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "IMMATR", ord = 46, wordLengths = 10)
	String getCarLicencePlate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TOPVEAD", ord = 47, wordLengths = 2)
	String getIndikatorVDOderV0();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATEMOE", ord = 48, wordLengths = 8, metadata = "yyyyMMdd")
	Date getTransportOrder();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATEXPC", ord = 49, wordLengths = 8, metadata = "yyyyMMdd")
	Date getAuslieferungHeundler();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATARCR", ord = 50, wordLengths = 8, metadata = "yyyyMMdd")
	Date getEingangHaundler();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATAFFE", ord = 51, wordLengths = 8, metadata = "yyyyMMdd")
	Date getZuteilungNiveau1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATMAD", ord = 52, wordLengths = 8, metadata = "yyyyMMdd")
	Date getBereitstellungWerk();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCPROD", ord = 53, wordLengths = 2)
	String getOrtDerProduktion();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATPROD", ord = 54, wordLengths = 8, metadata = "yyyyMMdd")
	Date getDatumDerProduktion();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CREREGL", ord = 55, wordLengths = 6)
	String getHandlernummerRechnerisch();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBFAMI", ord = 56, wordLengths = 10)
	String getCarLineName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "FZGBORSE", ord = 57, wordLengths = 2)
	String getKennzeichenBoerse();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0004", ord = 58, wordLengths = 23)
	String getFahrzeugart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0027", ord = 59, wordLengths = 4)
	String getFahrzeugartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0032", ord = 60, wordLengths = 23)
	String getAufbauart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0058", ord = 61, wordLengths = 2)
	String getAufbauartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0144", ord = 62, wordLengths = 12)
	String getAntriebartMitSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0172", ord = 63, wordLengths = 10)
	String getLeistungInKW();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0190", ord = 64, wordLengths = 5)
	String getHubraumInCcm();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBEXTT", ord = 65, wordLengths = 20)
	String getCarExternalEquipmentName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBEXTC", ord = 66, wordLengths = 20)
	String getCarExternalColourName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBINTT", ord = 67, wordLengths = 20)
	String getCarInternalEquipmentName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBINTC", ord = 68, wordLengths = 20)
	String getCarInternalColourName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "EKRGNR", ord = 69, wordLengths = 8)
	String getRechnungsnummerEinkauf();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "EKRGDAT", ord = 70, wordLengths = 8, metadata = "yyyyMMdd")
	Date getRechnungsdatumEinkauf();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "EKRGBETR", ord = 71, wordLengths = 12)
	BigDecimal getRechnungsbetragEinkauf();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "BONUSNET", ord = 72, wordLengths = 12)
	BigDecimal getBonusNetto();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KDNET", ord = 73, wordLengths = 12)
	BigDecimal getKundenNetto();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ZINSFREI", ord = 74, wordLengths = 3)
	Integer getAnzahlZinsfreieTage();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NOCAF", ord = 75, wordLengths = 8)
	String getProductionOrderNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDAFFE", ord = 76, wordLengths = 1)
	String getIndikatorZuteilbarkeit();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDCCE1", ord = 77, wordLengths = 1)
	String getVeruezteZinsfreiheit();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "FARBCODE", ord = 78, wordLengths = 1)
	String getFarbcodeKBA();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATARR2", ord = 79, wordLengths = 8, metadata = "yyyyMMdd")
	Date getJuengstesEingangsdatum();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ETAPARC", ord = 80, wordLengths = 1)
	String getETAPARC();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCONF", ord = 81, wordLengths = 1)
	String getCODCONF();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDREPA", ord = 82, wordLengths = 1)
	String getIndicReparation();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDTRAN", ord = 83, wordLengths = 1)
	String getIndicTransformation();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CPIMANQ", ord = 84, wordLengths = 1)
	String getCodePiecesManquantes();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDDEPO", ord = 85, wordLengths = 1)
	String getIndicDepo();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMRAD", ord = 86, wordLengths = 11)
	String getRadioNummer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODRAD", ord = 87, wordLengths = 11)
	String getRadioCode();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMRECEP", ord = 88, wordLengths = 25)
	String getEUKonfNummer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODVEND", ord = 89, wordLengths = 3)
	String getSalesmanNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "RAISON", ord = 90, wordLengths = 20)
	String getGrundDerReserve();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "REFLOC", ord = 91, wordLengths = 10)
	String getEigenesMerkmal();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODSOUH", ord = 92, wordLengths = 1)
	String getDringlichkeitHaendler();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMCCLT", ord = 93, wordLengths = 8)
	String getSalesContractNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPUTIL3", ord = 94, wordLengths = 1)
	String getZulassungstyp();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "SEMDCAF", ord = 95, wordLengths = 6)
	String getVorgeseheneLieferwoche();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KONZEPNR", ord = 96, wordLengths = 10)
	String getKonzeptNummer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "SEMLANN", ord = 97, wordLengths = 6)
	String getZugesagteLieferwoche();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "SEMLACC", ord = 98, wordLengths = 6)
	String getGeplanteLieferwocheBeiBestellung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PARCFIL", ord = 99, wordLengths = 9)
	String getLagerplatzCodeGEFCO();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBMRES", ord = 100, wordLengths = 20)
	String getBeschreibungReservemotiv();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "RGNR_STORNO", ord = 101, wordLengths = 8)
	String getRechnungsnummerStorno();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATCCLT", ord = 102, wordLengths = 8, metadata = "yyyyMMdd")
	Date getSalesContractDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NCARRAP", ord = 103, wordLengths = 6)
	String getHaendlerbestellnummerAusDerVorzuteilung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDBD", ord = 104, wordLengths = 1)
	String getSperrIndikator();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NOOPERAT", ord = 105, wordLengths = 5)
	String getDossierNummerDerSchadensmeldung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATEVBLO", ord = 106, wordLengths = 8, metadata = "yyyyMMdd")
	Date getDatumSperre();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATEVDEB", ord = 107, wordLengths = 8, metadata = "yyyyMMdd")
	Date getDatumFreigabe();

}
