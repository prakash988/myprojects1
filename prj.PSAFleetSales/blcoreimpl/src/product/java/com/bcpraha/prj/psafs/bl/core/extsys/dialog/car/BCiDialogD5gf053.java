package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiDialogD5gf053}
 * </p>
 * <p>
 * Description: Dialog data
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
 * @date 18. 11. 2015 13:53:13
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiDialogD5gf053 extends BCiDialogDataIdentification, BCiDialogCarLcdvCode {

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPUTIL", ord = 5, wordLengths = 1)
	String getCustomerContractUsageType();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PGMPRES", ord = 6, wordLengths = 1)
	Integer getCustomerCareType();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMCCLT", ord = 7, wordLengths = 8)
	String getSalesContractNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ETACIVI", ord = 8, wordLengths = 1)
	Integer getCustomerSalutationType();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NOM", ord = 9, wordLengths = 32)
	String getCustomerName1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PRENOM", ord = 10, wordLengths = 15)
	String getCustomerName2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ADR1", ord = 11, wordLengths = 32)
	String getStreetAndNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ADR2", ord = 12, wordLengths = 32)
	String getStreetAndNumber2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODPOS", ord = 13, wordLengths = 6)
	String getZip();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "VILLE", ord = 14, wordLengths = 32)
	String getCity();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PROVINCE", ord = 15, wordLengths = 32)
	String getRegion();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PAYS", ord = 16, wordLengths = 32)
	String getCountry();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TELPRIV", ord = 17, wordLengths = 20)
	String getPhone();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATNAIS", ord = 18, wordLengths = 8, metadata = "yyyyMMdd")
	Date getBirthday();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "INDVREP", ord = 19, wordLengths = 1)
	String getInzahlungnahme();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "MARQUES", ord = 20, wordLengths = 2)
	String getCodeMarke();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "MODELE", ord = 21, wordLengths = 2)
	String getCodeModell();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ANMODEL", ord = 22, wordLengths = 4)
	String getMjRuecknahme();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "VINVREP", ord = 23, wordLengths = 17)
	String getVin();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODVEND", ord = 24, wordLengths = 3)
	String getSalesmanNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODAGENT", ord = 25, wordLengths = 6)
	String getDealerSubsidiaryNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ORICDE", ord = 26, wordLengths = 1)
	String getHerkunftBestellung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATIMMAT", ord = 27, wordLengths = 8, metadata = "yyyyMMdd")
	Date getRegistrationDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPCTRA", ord = 28, wordLengths = 1)
	String getVertragsart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMSVP", ord = 29, wordLengths = 6)
	String getUngenutzt();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "MODPAIE", ord = 30, wordLengths = 1)
	String getZahlungsart();

	@CSVColumnMapping(names = "FAMILLE", ord = 31, wordLengths = 4)
	@Override
	String getCarLineCode();

	@CSVColumnMapping(names = "SILHOUE", ord = 32, wordLengths = 2)
	@Override
	String getCarBodyCode();

	@CSVColumnMapping(names = "FINITIO", ord = 33, wordLengths = 1)
	@Override
	String getCarDesignCode();

	@CSVColumnMapping(names = "MOTEUR", ord = 34, wordLengths = 2)
	@Override
	String getCarEngineType();

	@CSVColumnMapping(names = "BOITE", ord = 35, wordLengths = 1)
	@Override
	String getCarGearType();

	@CSVColumnMapping(names = "ZONCONC", ord = 36, wordLengths = 2)
	@Override
	String getCarCountryCode();

	@CSVColumnMapping(names = "CLICONC", ord = 37, wordLengths = 2)
	@Override
	String getCarCustomerSegment();

	@CSVColumnMapping(names = "AAMODEL", ord = 38, wordLengths = 1)
	@Override
	String getCarModelYear();

	@CSVColumnMapping(names = "MODIFAA", ord = 39, wordLengths = 1)
	@Override
	String getCarModelYearVersion();

	@CSVColumnMapping(names = "HABEXTT", ord = 40, wordLengths = 2)
	@Override
	String getCarExternalEquipment();

	@CSVColumnMapping(names = "HABEXTC", ord = 41, wordLengths = 2)
	@Override
	String getCarExternalColourCode();

	@CSVColumnMapping(names = "HABINTT", ord = 42, wordLengths = 2)
	@Override
	String getCarInternalEquipment();

	@CSVColumnMapping(names = "HABINTC", ord = 43, wordLengths = 2)
	@Override
	String getCarInternalColourCode();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCPER", ord = 44, wordLengths = 4)
	String getOption1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCGES", ord = 45, wordLengths = 4)
	String getOption2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CCREPHY", ord = 46, wordLengths = 6)
	String getDealerNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATCCLT", ord = 47, wordLengths = 8, metadata = "yyyyMMdd")
	Date getSalesContractDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "IMMATR", ord = 48, wordLengths = 10)
	String getCarLicencePlate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATEXLIV", ord = 49, wordLengths = 8, metadata = "yyyyMMdd")
	Date getSpaetesterLiefertermin();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATMODIF", ord = 50, wordLengths = 8, metadata = "yyyyMMdd")
	Date getAenderungsdatum();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0004", ord = 51, wordLengths = 23)
	String getFahrzeugart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0027", ord = 52, wordLengths = 4)
	String getFahrzeugartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0032", ord = 53, wordLengths = 23)
	String getAufbauart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0058", ord = 54, wordLengths = 2)
	String getAufbauartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0144", ord = 55, wordLengths = 12)
	String getAntriebartmitSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0172", ord = 56, wordLengths = 10)
	String getLeistunginKW();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0190", ord = 57, wordLengths = 5)
	String getHubrauminccm();

}
