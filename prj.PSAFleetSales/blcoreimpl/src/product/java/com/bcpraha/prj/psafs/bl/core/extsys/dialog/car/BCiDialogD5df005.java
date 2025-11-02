package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiDialogD5df005}
 * </p>
 * <p>
 * Description: Dialog data "D5DF005"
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
 * @date 18. 11. 2015 13:49:34
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiDialogD5df005 extends BCiDialogDataIdentification, BCiDialogCarLcdvCode {

	@CSVColumnMapping(names = "FAMILLE", ord = 5, wordLengths = 4)
	@Override
	String getCarLineCode();

	@CSVColumnMapping(names = "SILHOUE", ord = 6, wordLengths = 2)
	@Override
	String getCarBodyCode();

	@CSVColumnMapping(names = "FINITIO", ord = 7, wordLengths = 1)
	@Override
	String getCarDesignCode();

	@CSVColumnMapping(names = "MOTEUR", ord = 8, wordLengths = 2)
	@Override
	String getCarEngineType();

	@CSVColumnMapping(names = "BOITE", ord = 9, wordLengths = 1)
	@Override
	String getCarGearType();

	@CSVColumnMapping(names = "ZONCONC", ord = 10, wordLengths = 2)
	@Override
	String getCarCountryCode();

	@CSVColumnMapping(names = "CLICONC", ord = 11, wordLengths = 2)
	@Override
	String getCarCustomerSegment();

	@CSVColumnMapping(names = "AAMODEL", ord = 12, wordLengths = 1)
	@Override
	String getCarModelYear();

	@CSVColumnMapping(names = "MODIFAA", ord = 13, wordLengths = 1)
	@Override
	String getCarModelYearVersion();

	@CSVColumnMapping(names = "HABEXTT", ord = 14, wordLengths = 2)
	@Override
	String getCarExternalEquipment();

	@CSVColumnMapping(names = "HABEXTC", ord = 15, wordLengths = 2)
	@Override
	String getCarExternalColourCode();

	@CSVColumnMapping(names = "HABINTT", ord = 16, wordLengths = 2)
	@Override
	String getCarInternalEquipment();

	@CSVColumnMapping(names = "HABINTC", ord = 17, wordLengths = 2)
	@Override
	String getCarInternalColourCode();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCPER", ord = 18, wordLengths = 4)
	String getOption1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCGES", ord = 19, wordLengths = 4)
	String getOption2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CLIENT", ord = 20, wordLengths = 6)
	String getDealerNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMCCRE", ord = 21, wordLengths = 6)
	String getOrderNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATPCDE", ord = 22, wordLengths = 8, metadata = "yyyyMMdd")
	Date getOrderDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPCCRE", ord = 23, wordLengths = 1)
	String getBestellart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "AAAAMM", ord = 24, wordLengths = 6)
	String getAnrechnungsmonat();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPUTIL", ord = 25, wordLengths = 1)
	String getCustomerContractUsageType();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDCCE2", ord = 26, wordLengths = 1)
	String getVorfuehrwagenbonus();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "ADRLIV", ord = 27, wordLengths = 6)
	String getHaendlernummerAngeliefert();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "COUTITR", ord = 28, wordLengths = 12)
	BigDecimal getRechnungpreisBrutto();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPURGE", ord = 29, wordLengths = 1)
	String getDringlichkeit();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDCCE1", ord = 30, wordLengths = 1)
	String getVerkuerzteZinsfreiheit();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "FARBCODE", ord = 31, wordLengths = 1)
	String getFarbcodeKBA();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBFAMI", ord = 32, wordLengths = 10)
	String getCarLineName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBVERS", ord = 33, wordLengths = 20)
	String getCarModelVersion();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBTITR", ord = 34, wordLengths = 32)
	String getBezeichnungTitel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBEXTT", ord = 35, wordLengths = 20)
	String getCarExternalEquipmentName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBEXTC", ord = 36, wordLengths = 20)
	String getCarExternalColourName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBINTT", ord = 37, wordLengths = 20)
	String getCarInternalEquipmentName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "LIBINTC", ord = 38, wordLengths = 20)
	String getCarInternalColourName();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0004", ord = 39, wordLengths = 23)
	String getFahrzeugart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0027", ord = 40, wordLengths = 4)
	String getFahrzeugartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0032", ord = 41, wordLengths = 23)
	String getAufbauart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0058", ord = 42, wordLengths = 2)
	String getAufbauartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0144", ord = 43, wordLengths = 12)
	String getAntriebartMitSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0172", ord = 44, wordLengths = 10)
	String getLeistungInKW();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0190", ord = 45, wordLengths = 5)
	String getHubraumInCcm();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NUMCCLT", ord = 46, wordLengths = 8)
	String getSalesContractNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "REFLOC", ord = 47, wordLengths = 10)
	String getEigenesMerkmal();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODSOUH", ord = 48, wordLengths = 1)
	String getDringlichkeitHandler();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODCPRO", ord = 49, wordLengths = 2)
	String getProduktionscodeWerk();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "SEMLANN", ord = 50, wordLengths = 6)
	String getZugesagteLieferwoche();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "SEMLACC", ord = 51, wordLengths = 6)
	String getGeplanteLieferwocheBeiBestellung();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATCCLT", ord = 52, wordLengths = 8, metadata = "yyyyMMdd")
	Date getSalesContractDate();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "NOCAF", ord = 53, wordLengths = 8)
	String getProductionOrderNumber();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPRAP", ord = 54, wordLengths = 1)
	String getAktuelleVerknuepfung();

}
