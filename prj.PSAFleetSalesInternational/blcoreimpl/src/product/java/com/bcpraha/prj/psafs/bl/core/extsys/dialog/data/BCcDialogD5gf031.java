package com.bcpraha.prj.psafs.bl.core.extsys.dialog.data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcDialogD5gf031}
 * </p>
 * <p>
 * Description: BCcDialogD5gf031
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.01.2023 8:26
 */
public class BCcDialogD5gf031 implements BCiDialogD5gf031 {

	private BCnExternalDialogDataIdentificationType dataIdentificationType = null;
	private BCnExternalDialogDataOperationType operationType = null;
	private String carIdentification = null;
	private String position = null;
	private String option1 = null;
	private String option2 = null;
	private Date eingangMarckolsheim = null;
	private Date zuteilungsdatum = null;
	private String haendlernummerZugeteilt = null;
	private String bestellart = null;
	private String anrechnungsmonat = null;
	private String vorfuehrwagenbonus = null;
	private String indikator = null;
	private String haendlernummerAngeliefert = null;
	private BigDecimal rechnungpreisBrutto = null;
	private Date eingabederZulassung = null;
	private String zulassungInnerhalb3Tage = null;
	private Date verkaufVorfuehhrwagen = null;
	private Date abloessedatum = null;
	private String zulassungKBA = null;
	private String reservekennzeichen = null;
	private String kFZBriefnummer = null;
	private String carModelVersion = null;
	private String bezeichnungTitel = null;
	private String rechnungsnummer = null;
	private Date rechnungsdatum = null;
	private String carLicencePlate = null;
	private String indikatorVDOderV0 = null;
	private Date transportOrder = null;
	private Date auslieferungHeundler = null;
	private Date eingangHaundler = null;
	private Date zuteilungNiveau1 = null;
	private Date bereitstellungWerk = null;
	private String ortDerProduktion = null;
	private Date datumDerProduktion = null;
	private String handlernummerRechnerisch = null;
	private String carLineName = null;
	private String kennzeichenBoerse = null;
	private String fahrzeugart = null;
	private String fahrzeugartSchluessel = null;
	private String aufbauart = null;
	private String aufbauartSchluessel = null;
	private String antriebartMitSchluessel = null;
	private String leistungInKW = null;
	private String hubraumInCcm = null;
	private String carExternalEquipmentName = null;
	private String carExternalColourName = null;
	private String carInternalEquipmentName = null;
	private String carInternalColourName = null;
	private String rechnungsnummerEinkauf = null;
	private Date rechnungsdatumEinkauf = null;
	private BigDecimal rechnungsbetragEinkauf = null;
	private BigDecimal bonusNetto = null;
	private BigDecimal kundenNetto = null;
	private Integer anzahlZinsfreieTage = null;
	private String productionOrderNumber = null;
	private String indikatorZuteilbarkeit = null;
	private String veruezteZinsfreiheit = null;
	private String farbcodeKBA = null;
	private Date juengstesEingangsdatum = null;
	private String eTAPARC = null;
	private String cODCONF = null;
	private String indicReparation = null;
	private String indicTransformation = null;
	private String codePiecesManquantes = null;
	private String indicDepo = null;
	private String radioNummer = null;
	private String radioCode = null;
	private String eUKonfNummer = null;
	private String salesmanNumber = null;
	private String grundDerReserve = null;
	private String eigenesMerkmal = null;
	private String dringlichkeitHaendler = null;
	private String salesContractNumber = null;
	private String zulassungstyp = null;
	private String vorgeseheneLieferwoche = null;
	private String konzeptNummer = null;
	private String zugesagteLieferwoche = null;
	private String geplanteLieferwocheBeiBestellung = null;
	private String lagerplatzCodeGEFCO = null;
	private String beschreibungReservemotiv = null;
	private String rechnungsnummerStorno = null;
	private Date salesContractDate = null;
	private String haendlerbestellnummerAusDerVorzuteilung = null;
	private String sperrIndikator = null;
	private String dossierNummerDerSchadensmeldung = null;
	private Date datumSperre = null;
	private Date datumFreigabe = null;
	private String carLineCode = null;
	private String carBodyCode = null;
	private String carDesignCode = null;
	private String carEngineType = null;
	private String carGearType = null;
	private String carCountryCode = null;
	private String carCustomerSegment = null;
	private String carModelYear = null;
	private String carModelYearVersion = null;
	private String carExternalEquipment = null;
	private String carExternalColourCode = null;
	private String carInternalEquipment = null;
	private String carInternalColourCode = null;
	private String dealerNumber = null;
	private String orderNumber = null;
	private Date orderDate = null;
	private String customerContractUsageType = null;
	private Date firstRegistrationDate = null;

	@Override
	public String getFileName() {
		return "D5GF031";
	}

	@Override
	public BCnExternalDialogDataIdentificationType getDataIdentificationType() {
		return dataIdentificationType;
	}

	/**
	 * @param aDataIdentificationType the dataIdentificationType to set
	 */
	public void setDataIdentificationType(BCnExternalDialogDataIdentificationType aDataIdentificationType) {
		dataIdentificationType = aDataIdentificationType;
	}

	@Override
	public BCnExternalDialogDataOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @param aOperationType the operationType to set
	 */
	public void setOperationType(BCnExternalDialogDataOperationType aOperationType) {
		operationType = aOperationType;
	}

	@Override
	public String getCarIdentification() {
		return carIdentification;
	}

	/**
	 * @param aCarIdentification the car identification to set
	 */
	public void setCarIdentification(String aCarIdentification) {
		carIdentification = aCarIdentification;
	}

	@Override
	public String getPosition() {
		return position;
	}

	@Override
	public String getCarLineCode() {
		return carLineCode;
	}

	@Override
	public String getCarBodyCode() {
		return carBodyCode;
	}

	@Override
	public String getCarDesignCode() {
		return carDesignCode;
	}

	@Override
	public String getCarEngineType() {
		return carEngineType;
	}

	@Override
	public String getCarGearType() {
		return carGearType;
	}

	@Override
	public String getCarCountryCode() {
		return carCountryCode;
	}

	@Override
	public String getCarCustomerSegment() {
		return carCustomerSegment;
	}

	@Override
	public String getCarModelYear() {
		return carModelYear;
	}

	@Override
	public String getCarModelYearVersion() {
		return carModelYearVersion;
	}

	@Override
	public String getCarExternalEquipment() {
		return carExternalEquipment;
	}

	@Override
	public String getCarExternalColourCode() {
		return carExternalColourCode;
	}

	@Override
	public String getCarInternalEquipment() {
		return carInternalEquipment;
	}

	@Override
	public String getCarInternalColourCode() {
		return carInternalColourCode;
	}

	@Override
	public String getOption1() {
		return option1;
	}

	@Override
	public String getOption2() {
		return option2;
	}

	@Override
	public Date getEingangMarckolsheim() {
		return eingangMarckolsheim;
	}

	@Override
	public Date getZuteilungsdatum() {
		return zuteilungsdatum;
	}

	@Override
	public String getHaendlernummerZugeteilt() {
		return haendlernummerZugeteilt;
	}

	@Override
	public String getDealerNumber() {
		return dealerNumber;
	}

	@Override
	public String getOrderNumber() {
		return orderNumber;
	}

	@Override
	public Date getOrderDate() {
		return orderDate;
	}

	@Override
	public String getBestellart() {
		return bestellart;
	}

	@Override
	public String getAnrechnungsmonat() {
		return anrechnungsmonat;
	}

	@Override
	public String getCustomerContractUsageType() {
		return customerContractUsageType;
	}

	@Override
	public String getVorfuehrwagenbonus() {
		return vorfuehrwagenbonus;
	}

	@Override
	public String getIndikator() {
		return indikator;
	}

	@Override
	public String getHaendlernummerAngeliefert() {
		return haendlernummerAngeliefert;
	}

	@Override
	public BigDecimal getRechnungpreisBrutto() {
		return rechnungpreisBrutto;
	}

	@Override
	public Date getEingabederZulassung() {
		return eingabederZulassung;
	}

	@Override
	public Date getFirstRegistrationDate() {
		return firstRegistrationDate;
	}

	@Override
	public String getZulassungInnerhalb3Tage() {
		return zulassungInnerhalb3Tage;
	}

	@Override
	public Date getVerkaufVorfuehhrwagen() {
		return verkaufVorfuehhrwagen;
	}

	@Override
	public Date getAbloessedatum() {
		return abloessedatum;
	}

	@Override
	public String getZulassungKBA() {
		return zulassungKBA;
	}

	@Override
	public String getReservekennzeichen() {
		return reservekennzeichen;
	}

	@Override
	public String getKFZBriefnummer() {
		return kFZBriefnummer;
	}

	@Override
	public String getCarModelVersion() {
		return carModelVersion;

	}

	@Override
	public String getBezeichnungTitel() {
		return bezeichnungTitel;
	}

	@Override
	public String getRechnungsnummer() {
		return rechnungsnummer;
	}

	@Override
	public Date getRechnungsdatum() {
		return rechnungsdatum;
	}

	@Override
	public String getCarLicencePlate() {
		return carLicencePlate;
	}

	@Override
	public String getIndikatorVDOderV0() {
		return indikatorVDOderV0;
	}

	@Override
	public Date getTransportOrder() {
		return transportOrder;
	}

	@Override
	public Date getAuslieferungHeundler() {
		return auslieferungHeundler;
	}

	@Override
	public Date getEingangHaundler() {
		return eingangHaundler;
	}

	@Override
	public Date getZuteilungNiveau1() {
		return zuteilungNiveau1;
	}

	@Override
	public Date getBereitstellungWerk() {
		return bereitstellungWerk;
	}

	@Override
	public String getOrtDerProduktion() {
		return ortDerProduktion;
	}

	@Override
	public Date getDatumDerProduktion() {
		return datumDerProduktion;
	}

	@Override
	public String getHandlernummerRechnerisch() {
		return handlernummerRechnerisch;
	}

	@Override
	public String getCarLineName() {
		return carLineName;

	}

	@Override
	public String getKennzeichenBoerse() {
		return kennzeichenBoerse;
	}

	@Override
	public String getFahrzeugart() {
		return fahrzeugart;
	}

	@Override
	public String getFahrzeugartSchluessel() {
		return fahrzeugartSchluessel;
	}

	@Override
	public String getAufbauart() {
		return aufbauart;
	}

	@Override
	public String getAufbauartSchluessel() {
		return aufbauartSchluessel;
	}

	@Override
	public String getAntriebartMitSchluessel() {
		return antriebartMitSchluessel;
	}

	@Override
	public String getLeistungInKW() {
		return leistungInKW;
	}

	@Override
	public String getHubraumInCcm() {
		return hubraumInCcm;
	}

	@Override
	public String getCarExternalEquipmentName() {
		return carExternalEquipmentName;
	}

	@Override
	public String getCarExternalColourName() {
		return carExternalColourName;
	}

	@Override
	public String getCarInternalEquipmentName() {
		return carInternalEquipmentName;
	}

	@Override
	public String getCarInternalColourName() {
		return carInternalColourName;
	}

	@Override
	public String getRechnungsnummerEinkauf() {
		return rechnungsnummerEinkauf;
	}

	@Override
	public Date getRechnungsdatumEinkauf() {
		return rechnungsdatumEinkauf;
	}

	@Override
	public BigDecimal getRechnungsbetragEinkauf() {
		return rechnungsbetragEinkauf;
	}

	@Override
	public BigDecimal getBonusNetto() {
		return bonusNetto;
	}

	@Override
	public BigDecimal getKundenNetto() {
		return kundenNetto;
	}

	@Override
	public Integer getAnzahlZinsfreieTage() {
		return anzahlZinsfreieTage;
	}

	@Override
	public String getProductionOrderNumber() {
		return productionOrderNumber;
	}

	@Override
	public String getIndikatorZuteilbarkeit() {
		return indikatorZuteilbarkeit;
	}

	@Override
	public String getVeruezteZinsfreiheit() {
		return veruezteZinsfreiheit;
	}

	@Override
	public String getFarbcodeKBA() {
		return farbcodeKBA;
	}

	@Override
	public Date getJuengstesEingangsdatum() {
		return juengstesEingangsdatum;
	}

	@Override
	public String getETAPARC() {
		return eTAPARC;
	}

	@Override
	public String getCODCONF() {
		return cODCONF;
	}

	@Override
	public String getIndicReparation() {
		return indicReparation;
	}

	@Override
	public String getIndicTransformation() {
		return indicTransformation;
	}

	@Override
	public String getCodePiecesManquantes() {
		return codePiecesManquantes;
	}

	@Override
	public String getIndicDepo() {
		return indicDepo;
	}

	@Override
	public String getRadioNummer() {
		return radioNummer;
	}

	@Override
	public String getRadioCode() {
		return radioCode;
	}

	@Override
	public String getEUKonfNummer() {
		return eUKonfNummer;
	}

	@Override
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	@Override
	public String getGrundDerReserve() {
		return grundDerReserve;
	}

	@Override
	public String getEigenesMerkmal() {
		return eigenesMerkmal;
	}

	@Override
	public String getDringlichkeitHaendler() {
		return dringlichkeitHaendler;
	}

	@Override
	public String getSalesContractNumber() {
		return salesContractNumber;
	}

	@Override
	public String getZulassungstyp() {
		return zulassungstyp;
	}

	@Override
	public String getVorgeseheneLieferwoche() {
		return vorgeseheneLieferwoche;
	}

	@Override
	public String getKonzeptNummer() {
		return konzeptNummer;
	}

	@Override
	public String getZugesagteLieferwoche() {
		return zugesagteLieferwoche;
	}

	@Override
	public String getGeplanteLieferwocheBeiBestellung() {
		return geplanteLieferwocheBeiBestellung;
	}

	@Override
	public String getLagerplatzCodeGEFCO() {
		return lagerplatzCodeGEFCO;
	}

	@Override
	public String getBeschreibungReservemotiv() {
		return beschreibungReservemotiv;
	}

	@Override
	public String getRechnungsnummerStorno() {
		return rechnungsnummerStorno;
	}

	@Override
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	@Override
	public String getHaendlerbestellnummerAusDerVorzuteilung() {
		return haendlerbestellnummerAusDerVorzuteilung;
	}

	@Override
	public String getSperrIndikator() {
		return sperrIndikator;
	}

	@Override
	public String getDossierNummerDerSchadensmeldung() {
		return dossierNummerDerSchadensmeldung;
	}

	@Override
	public Date getDatumSperre() {
		return datumSperre;
	}

	@Override
	public Date getDatumFreigabe() {
		return datumFreigabe;
	}

	/**
	 * @param aPosition the position to set
	 */
	public void setPosition(String aPosition) {
		position = aPosition;
	}

	/**
	 * @param aOption1 the option1 to set
	 */
	public void setOption1(String aOption1) {
		option1 = aOption1;
	}

	/**
	 * @param aOption2 the option2 to set
	 */
	public void setOption2(String aOption2) {
		option2 = aOption2;
	}

	/**
	 * @param aEingangMarckolsheim the eingangMarckolsheim to set
	 */
	public void setEingangMarckolsheim(Date aEingangMarckolsheim) {
		eingangMarckolsheim = aEingangMarckolsheim;
	}

	/**
	 * @param aZuteilungsdatum the zuteilungsdatum to set
	 */
	public void setZuteilungsdatum(Date aZuteilungsdatum) {
		zuteilungsdatum = aZuteilungsdatum;
	}

	/**
	 * @param aHaendlernummerZugeteilt the haendlernummerZugeteilt to set
	 */
	public void setHaendlernummerZugeteilt(String aHaendlernummerZugeteilt) {
		haendlernummerZugeteilt = aHaendlernummerZugeteilt;
	}

	/**
	 * @param aBestellart the bestellart to set
	 */
	public void setBestellart(String aBestellart) {
		bestellart = aBestellart;
	}

	/**
	 * @param aAnrechnungsmonat the anrechnungsmonat to set
	 */
	public void setAnrechnungsmonat(String aAnrechnungsmonat) {
		anrechnungsmonat = aAnrechnungsmonat;
	}

	/**
	 * @param aVorfuehrwagenbonus the vorfuehrwagenbonus to set
	 */
	public void setVorfuehrwagenbonus(String aVorfuehrwagenbonus) {
		vorfuehrwagenbonus = aVorfuehrwagenbonus;
	}

	/**
	 * @param aIndikator the indikator to set
	 */
	public void setIndikator(String aIndikator) {
		indikator = aIndikator;
	}

	/**
	 * @param aHaendlernummerAngeliefert the haendlernummerAngeliefert to set
	 */
	public void setHaendlernummerAngeliefert(String aHaendlernummerAngeliefert) {
		haendlernummerAngeliefert = aHaendlernummerAngeliefert;
	}

	/**
	 * @param aRechnungpreisBrutto the rechnungpreisBrutto to set
	 */
	public void setRechnungpreisBrutto(BigDecimal aRechnungpreisBrutto) {
		rechnungpreisBrutto = aRechnungpreisBrutto;
	}

	/**
	 * @param aEingabederZulassung the eingabederZulassung to set
	 */
	public void setEingabederZulassung(Date aEingabederZulassung) {
		eingabederZulassung = aEingabederZulassung;
	}

	/**
	 * @param aZulassungInnerhalb3Tage the zulassungInnerhalb3Tage to set
	 */
	public void setZulassungInnerhalb3Tage(String aZulassungInnerhalb3Tage) {
		zulassungInnerhalb3Tage = aZulassungInnerhalb3Tage;
	}

	/**
	 * @param aVerkaufVorfuehhrwagen the verkaufVorfuehhrwagen to set
	 */
	public void setVerkaufVorfuehhrwagen(Date aVerkaufVorfuehhrwagen) {
		verkaufVorfuehhrwagen = aVerkaufVorfuehhrwagen;
	}

	/**
	 * @param aAbloessedatum the abloessedatum to set
	 */
	public void setAbloessedatum(Date aAbloessedatum) {
		abloessedatum = aAbloessedatum;
	}

	/**
	 * @param aZulassungKBA the zulassungKBA to set
	 */
	public void setZulassungKBA(String aZulassungKBA) {
		zulassungKBA = aZulassungKBA;
	}

	/**
	 * @param aReservekennzeichen the reservekennzeichen to set
	 */
	public void setReservekennzeichen(String aReservekennzeichen) {
		reservekennzeichen = aReservekennzeichen;
	}

	/**
	 * @param aKFZBriefnummer the kFZBriefnummer to set
	 */
	public void setKFZBriefnummer(String aKFZBriefnummer) {
		kFZBriefnummer = aKFZBriefnummer;
	}

	/**
	 * @param aCarModelVersion the carModelVersion to set
	 */
	public void setCarModelVersion(String aCarModelVersion) {
		carModelVersion = aCarModelVersion;
	}

	/**
	 * @param aBezeichnungTitel the bezeichnungTitel to set
	 */
	public void setBezeichnungTitel(String aBezeichnungTitel) {
		bezeichnungTitel = aBezeichnungTitel;
	}

	/**
	 * @param aRechnungsnummer the rechnungsnummer to set
	 */
	public void setRechnungsnummer(String aRechnungsnummer) {
		rechnungsnummer = aRechnungsnummer;
	}

	/**
	 * @param aRechnungsdatum the rechnungsdatum to set
	 */
	public void setRechnungsdatum(Date aRechnungsdatum) {
		rechnungsdatum = aRechnungsdatum;
	}

	/**
	 * @param aCarLicencePlate the carLicencePlate to set
	 */
	public void setCarLicencePlate(String aCarLicencePlate) {
		carLicencePlate = aCarLicencePlate;
	}

	/**
	 * @param aIndikatorVDOderV0 the indikatorVDOderV0 to set
	 */
	public void setIndikatorVDOderV0(String aIndikatorVDOderV0) {
		indikatorVDOderV0 = aIndikatorVDOderV0;
	}

	/**
	 * @param aTransportOrder the transportorder to set
	 */
	public void setTransportOrder(Date aTransportOrder) {
		transportOrder = aTransportOrder;
	}

	/**
	 * @param aAuslieferungHeundler the auslieferungHeundler to set
	 */
	public void setAuslieferungHeundler(Date aAuslieferungHeundler) {
		auslieferungHeundler = aAuslieferungHeundler;
	}

	/**
	 * @param aEingangHaundler the eingangHaundler to set
	 */
	public void setEingangHaundler(Date aEingangHaundler) {
		eingangHaundler = aEingangHaundler;
	}

	/**
	 * @param aZuteilungNiveau1 the zuteilungNiveau1 to set
	 */
	public void setZuteilungNiveau1(Date aZuteilungNiveau1) {
		zuteilungNiveau1 = aZuteilungNiveau1;
	}

	/**
	 * @param aBereitstellungWerk the bereitstellungWerk to set
	 */
	public void setBereitstellungWerk(Date aBereitstellungWerk) {
		bereitstellungWerk = aBereitstellungWerk;
	}

	/**
	 * @param aOrtDerProduktion the ortDerProduktion to set
	 */
	public void setOrtDerProduktion(String aOrtDerProduktion) {
		ortDerProduktion = aOrtDerProduktion;
	}

	/**
	 * @param aDatumDerProduktion the datumDerProduktion to set
	 */
	public void setDatumDerProduktion(Date aDatumDerProduktion) {
		datumDerProduktion = aDatumDerProduktion;
	}

	/**
	 * @param aHandlernummerRechnerisch the handlernummerRechnerisch to set
	 */
	public void setHandlernummerRechnerisch(String aHandlernummerRechnerisch) {
		handlernummerRechnerisch = aHandlernummerRechnerisch;
	}

	/**
	 * @param aCarLineName the carLineName to set
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * @param aKennzeichenBoerse the kennzeichenBoerse to set
	 */
	public void setKennzeichenBoerse(String aKennzeichenBoerse) {
		kennzeichenBoerse = aKennzeichenBoerse;
	}

	/**
	 * @param aFahrzeugart the fahrzeugart to set
	 */
	public void setFahrzeugart(String aFahrzeugart) {
		fahrzeugart = aFahrzeugart;
	}

	/**
	 * @param aFahrzeugartSchluessel the fahrzeugartSchluessel to set
	 */
	public void setFahrzeugartSchluessel(String aFahrzeugartSchluessel) {
		fahrzeugartSchluessel = aFahrzeugartSchluessel;
	}

	/**
	 * @param aAufbauart the aufbauart to set
	 */
	public void setAufbauart(String aAufbauart) {
		aufbauart = aAufbauart;
	}

	/**
	 * @param aAufbauartSchluessel the aufbauartSchluessel to set
	 */
	public void setAufbauartSchluessel(String aAufbauartSchluessel) {
		aufbauartSchluessel = aAufbauartSchluessel;
	}

	/**
	 * @param aAntriebartMitSchluessel the antriebartMitSchluessel to set
	 */
	public void setAntriebartMitSchluessel(String aAntriebartMitSchluessel) {
		antriebartMitSchluessel = aAntriebartMitSchluessel;
	}

	/**
	 * @param aLeistungInKW the leistungInKW to set
	 */
	public void setLeistungInKW(String aLeistungInKW) {
		leistungInKW = aLeistungInKW;
	}

	/**
	 * @param aHubraumInCcm the hubraumInCcm to set
	 */
	public void setHubraumInCcm(String aHubraumInCcm) {
		hubraumInCcm = aHubraumInCcm;
	}

	/**
	 * @param aCarExternalEquipmentName the carExternalEquipmentName to set
	 */
	public void setCarExternalEquipmentName(String aCarExternalEquipmentName) {
		carExternalEquipmentName = aCarExternalEquipmentName;
	}

	/**
	 * @param aCarExternalColourName the carExternalColourName to set
	 */
	public void setCarExternalColourName(String aCarExternalColourName) {
		carExternalColourName = aCarExternalColourName;
	}

	/**
	 * @param aCarInternalEquipmentName the carInternalEquipmentName to set
	 */
	public void setCarInternalEquipmentName(String aCarInternalEquipmentName) {
		carInternalEquipmentName = aCarInternalEquipmentName;
	}

	/**
	 * @param aCarInternalColourName the carInternalColourName to set
	 */
	public void setCarInternalColourName(String aCarInternalColourName) {
		carInternalColourName = aCarInternalColourName;
	}

	/**
	 * @param aRechnungsnummerEinkauf the rechnungsnummerEinkauf to set
	 */
	public void setRechnungsnummerEinkauf(String aRechnungsnummerEinkauf) {
		rechnungsnummerEinkauf = aRechnungsnummerEinkauf;
	}

	/**
	 * @param aRechnungsdatumEinkauf the rechnungsdatumEinkauf to set
	 */
	public void setRechnungsdatumEinkauf(Date aRechnungsdatumEinkauf) {
		rechnungsdatumEinkauf = aRechnungsdatumEinkauf;
	}

	/**
	 * @param aRechnungsbetragEinkauf the rechnungsbetragEinkauf to set
	 */
	public void setRechnungsbetragEinkauf(BigDecimal aRechnungsbetragEinkauf) {
		rechnungsbetragEinkauf = aRechnungsbetragEinkauf;
	}

	/**
	 * @param aBonusNetto the bonusNetto to set
	 */
	public void setBonusNetto(BigDecimal aBonusNetto) {
		bonusNetto = aBonusNetto;
	}

	/**
	 * @param aKundenNetto the kundenNetto to set
	 */
	public void setKundenNetto(BigDecimal aKundenNetto) {
		kundenNetto = aKundenNetto;
	}

	/**
	 * @param aAnzahlZinsfreieTage the anzahlZinsfreieTage to set
	 */
	public void setAnzahlZinsfreieTage(Integer aAnzahlZinsfreieTage) {
		anzahlZinsfreieTage = aAnzahlZinsfreieTage;
	}

	/**
	 * @param aProductionOrderNumber the productionOrderNumber to set
	 */
	public void setProductionOrderNumber(String aProductionOrderNumber) {
		productionOrderNumber = aProductionOrderNumber;
	}

	/**
	 * @param aIndikatorZuteilbarkeit the indikatorZuteilbarkeit to set
	 */
	public void setIndikatorZuteilbarkeit(String aIndikatorZuteilbarkeit) {
		indikatorZuteilbarkeit = aIndikatorZuteilbarkeit;
	}

	/**
	 * @param aVeruezteZinsfreiheit the veruezteZinsfreiheit to set
	 */
	public void setVeruezteZinsfreiheit(String aVeruezteZinsfreiheit) {
		veruezteZinsfreiheit = aVeruezteZinsfreiheit;
	}

	/**
	 * @param aFarbcodeKBA the farbcodeKBA to set
	 */
	public void setFarbcodeKBA(String aFarbcodeKBA) {
		farbcodeKBA = aFarbcodeKBA;
	}

	/**
	 * @param aJuengstesEingangsdatum the juengstesEingangsdatum to set
	 */
	public void setJuengstesEingangsdatum(Date aJuengstesEingangsdatum) {
		juengstesEingangsdatum = aJuengstesEingangsdatum;
	}

	/**
	 * @param aETAPARC the eTAPARC to set
	 */
	public void setETAPARC(String aETAPARC) {
		eTAPARC = aETAPARC;
	}

	/**
	 * @param aCODCONF the cODCONF to set
	 */
	public void setCODCONF(String aCODCONF) {
		cODCONF = aCODCONF;
	}

	/**
	 * @param aIndicReparation the indicReparation to set
	 */
	public void setIndicReparation(String aIndicReparation) {
		indicReparation = aIndicReparation;
	}

	/**
	 * @param aIndicTransformation the indicTransformation to set
	 */
	public void setIndicTransformation(String aIndicTransformation) {
		indicTransformation = aIndicTransformation;
	}

	/**
	 * @param aCodePiecesManquantes the codePiecesManquantes to set
	 */
	public void setCodePiecesManquantes(String aCodePiecesManquantes) {
		codePiecesManquantes = aCodePiecesManquantes;
	}

	/**
	 * @param aIndicDepo the indicDepo to set
	 */
	public void setIndicDepo(String aIndicDepo) {
		indicDepo = aIndicDepo;
	}

	/**
	 * @param aRadioNummer the radioNummer to set
	 */
	public void setRadioNummer(String aRadioNummer) {
		radioNummer = aRadioNummer;
	}

	/**
	 * @param aRadioCode the radioCode to set
	 */
	public void setRadioCode(String aRadioCode) {
		radioCode = aRadioCode;
	}

	/**
	 * @param aEUKonfNummer the eUKonfNummer to set
	 */
	public void setEUKonfNummer(String aEUKonfNummer) {
		eUKonfNummer = aEUKonfNummer;
	}

	/**
	 * @param aSalesmanNumber the salesmanNumber to set
	 */
	public void setSalesmanNumber(String aSalesmanNumber) {
		salesmanNumber = aSalesmanNumber;
	}

	/**
	 * @param aGrundDerReserve the grundDerReserve to set
	 */
	public void setGrundDerReserve(String aGrundDerReserve) {
		grundDerReserve = aGrundDerReserve;
	}

	/**
	 * @param aEigenesMerkmal the eigenesMerkmal to set
	 */
	public void setEigenesMerkmal(String aEigenesMerkmal) {
		eigenesMerkmal = aEigenesMerkmal;
	}

	/**
	 * @param aDringlichkeitHaendler the dringlichkeitHaendler to set
	 */
	public void setDringlichkeitHaendler(String aDringlichkeitHaendler) {
		dringlichkeitHaendler = aDringlichkeitHaendler;
	}

	/**
	 * @param aSalesContractNumber the salesContractNumber to set
	 */
	public void setSalesContractNumber(String aSalesContractNumber) {
		salesContractNumber = aSalesContractNumber;
	}

	/**
	 * @param aZulassungstyp the zulassungstyp to set
	 */
	public void setZulassungstyp(String aZulassungstyp) {
		zulassungstyp = aZulassungstyp;
	}

	/**
	 * @param aVorgeseheneLieferwoche the vorgeseheneLieferwoche to set
	 */
	public void setVorgeseheneLieferwoche(String aVorgeseheneLieferwoche) {
		vorgeseheneLieferwoche = aVorgeseheneLieferwoche;
	}

	/**
	 * @param aKonzeptNummer the konzeptNummer to set
	 */
	public void setKonzeptNummer(String aKonzeptNummer) {
		konzeptNummer = aKonzeptNummer;
	}

	/**
	 * @param aZugesagteLieferwoche the zugesagteLieferwoche to set
	 */
	public void setZugesagteLieferwoche(String aZugesagteLieferwoche) {
		zugesagteLieferwoche = aZugesagteLieferwoche;
	}

	/**
	 * @param aGeplanteLieferwocheBeiBestellung the geplanteLieferwocheBeiBestellung to set
	 */
	public void setGeplanteLieferwocheBeiBestellung(String aGeplanteLieferwocheBeiBestellung) {
		geplanteLieferwocheBeiBestellung = aGeplanteLieferwocheBeiBestellung;
	}

	/**
	 * @param aLagerplatzCodeGEFCO the lagerplatzCodeGEFCO to set
	 */
	public void setLagerplatzCodeGEFCO(String aLagerplatzCodeGEFCO) {
		lagerplatzCodeGEFCO = aLagerplatzCodeGEFCO;
	}

	/**
	 * @param aBeschreibungReservemotiv the beschreibungReservemotiv to set
	 */
	public void setBeschreibungReservemotiv(String aBeschreibungReservemotiv) {
		beschreibungReservemotiv = aBeschreibungReservemotiv;
	}

	/**
	 * @param aRechnungsnummerStorno the rechnungsnummerStorno to set
	 */
	public void setRechnungsnummerStorno(String aRechnungsnummerStorno) {
		rechnungsnummerStorno = aRechnungsnummerStorno;
	}

	/**
	 * @param aSalesContractDate the salesContractDate to set
	 */
	public void setSalesContractDate(Date aSalesContractDate) {
		salesContractDate = aSalesContractDate;
	}

	/**
	 * @param aHaendlerbestellnummerAusDerVorzuteilung the haendlerbestellnummerAusDerVorzuteilung to
	 * 		set
	 */
	public void setHaendlerbestellnummerAusDerVorzuteilung(String aHaendlerbestellnummerAusDerVorzuteilung) {
		haendlerbestellnummerAusDerVorzuteilung = aHaendlerbestellnummerAusDerVorzuteilung;
	}

	/**
	 * @param aSperrIndikator the sperrIndikator to set
	 */
	public void setSperrIndikator(String aSperrIndikator) {
		sperrIndikator = aSperrIndikator;
	}

	/**
	 * @param aDossierNummerDerSchadensmeldung the dossierNummerDerSchadensmeldung to set
	 */
	public void setDossierNummerDerSchadensmeldung(String aDossierNummerDerSchadensmeldung) {
		dossierNummerDerSchadensmeldung = aDossierNummerDerSchadensmeldung;
	}

	/**
	 * @param aDatumSperre the datumSperre to set
	 */
	public void setDatumSperre(Date aDatumSperre) {
		datumSperre = aDatumSperre;
	}

	/**
	 * @param aDatumFreigabe the datumFreigabe to set
	 */
	public void setDatumFreigabe(Date aDatumFreigabe) {
		datumFreigabe = aDatumFreigabe;
	}

	/**
	 * @param aCarLineCode the carLineCode to set
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * @param aCarBodyCode the carBodyCode to set
	 */
	public void setCarBodyCode(String aCarBodyCode) {
		carBodyCode = aCarBodyCode;
	}

	/**
	 * @param aCarDesignCode the carDesignCode to set
	 */
	public void setCarDesignCode(String aCarDesignCode) {
		carDesignCode = aCarDesignCode;
	}

	/**
	 * @param aCarEngineType the carEngineType to set
	 */
	public void setCarEngineType(String aCarEngineType) {
		carEngineType = aCarEngineType;
	}

	/**
	 * @param aCarGearType the carGearType to set
	 */
	public void setCarGearType(String aCarGearType) {
		carGearType = aCarGearType;
	}

	/**
	 * @param aCarCountryCode the carCountryCode to set
	 */
	public void setCarCountryCode(String aCarCountryCode) {
		carCountryCode = aCarCountryCode;
	}

	/**
	 * @param aCarCustomerSegment the carCustomerSegment to set
	 */
	public void setCarCustomerSegment(String aCarCustomerSegment) {
		carCustomerSegment = aCarCustomerSegment;
	}

	/**
	 * @param aCarModelYear the carModelYear to set
	 */
	public void setCarModelYear(String aCarModelYear) {
		carModelYear = aCarModelYear;
	}

	/**
	 * @param aCarModelYearVersion the carModelYearVersion to set
	 */
	public void setCarModelYearVersion(String aCarModelYearVersion) {
		carModelYearVersion = aCarModelYearVersion;
	}

	/**
	 * @param aCarExternalEquipment the carExternalEquipment to set
	 */
	public void setCarExternalEquipment(String aCarExternalEquipment) {
		carExternalEquipment = aCarExternalEquipment;
	}

	/**
	 * @param aCarExternalColourCode the carExternalColourCode to set
	 */
	public void setCarExternalColourCode(String aCarExternalColourCode) {
		carExternalColourCode = aCarExternalColourCode;
	}

	/**
	 * @param aCarInternalEquipment the carInternalEquipment to set
	 */
	public void setCarInternalEquipment(String aCarInternalEquipment) {
		carInternalEquipment = aCarInternalEquipment;
	}

	/**
	 * @param aCarInternalColourCode the carInternalColourCode to set
	 */
	public void setCarInternalColourCode(String aCarInternalColourCode) {
		carInternalColourCode = aCarInternalColourCode;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @param aOrderNumber the orderNumber to set
	 */
	public void setOrderNumber(String aOrderNumber) {
		orderNumber = aOrderNumber;
	}

	/**
	 * @param aOrderDate the orderDate to set
	 */
	public void setOrderDate(Date aOrderDate) {
		orderDate = aOrderDate;
	}

	/**
	 * @param aCustomerContractUsageType the customerContractUsageType to set
	 */
	public void setCustomerContractUsageType(String aCustomerContractUsageType) {
		customerContractUsageType = aCustomerContractUsageType;
	}

	/**
	 * @param aFirstRegistrationDate the firstRegistrationDate to set
	 */
	public void setFirstRegistrationDate(Date aFirstRegistrationDate) {
		firstRegistrationDate = aFirstRegistrationDate;
	}
}
