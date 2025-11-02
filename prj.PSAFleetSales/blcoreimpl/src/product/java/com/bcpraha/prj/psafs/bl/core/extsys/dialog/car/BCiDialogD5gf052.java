package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiDialogD5gf052}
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
 * @date 18. 11. 2015 13:52:52
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiDialogD5gf052 extends BCiDialogDataIdentification, BCiDialogCarLcdvCode {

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
	@CSVColumnMapping(names = "NIVSUP", ord = 19, wordLengths = 4)
	String getDistrictTransferDealer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CODSECT", ord = 20, wordLengths = 4)
	String getAreaCode();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CRECEDAN", ord = 21, wordLengths = 6)
	String getTransferDealer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CREPRENE", ord = 22, wordLengths = 6)
	String getAcceptingDealer();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATFOPT", ord = 23, wordLengths = 8, metadata = "yyyyMMdd")
	Date getDATFOPT();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "DATCVEH", ord = 24, wordLengths = 8, metadata = "yyyyMMdd")
	Date getDATCVEH();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDSBO1", ord = 25, wordLengths = 1)
	String getPSDDSBO1();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "PSDDSBO2", ord = 26, wordLengths = 2)
	String getPSDDSBO2();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TRANSFIN", ord = 27, wordLengths = 1)
	String getTRANSFIN();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "CONTACT", ord = 28, wordLengths = 6)
	String getCONTACT();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "TYPCONT", ord = 29, wordLengths = 2)
	String getTYPCONT();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0004", ord = 30, wordLengths = 23)
	String getFahrzeugart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0027", ord = 31, wordLengths = 4)
	String getFahrzeugartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0032", ord = 32, wordLengths = 23)
	String getAufbauart();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0058", ord = 33, wordLengths = 2)
	String getAufbauartSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0144", ord = 34, wordLengths = 12)
	String getAntriebartMitSchluessel();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0172", ord = 35, wordLengths = 10)
	String getLeistungInKW();

	/**
	 * @return ...
	 */
	@CSVColumnMapping(names = "KB0190", ord = 36, wordLengths = 5)
	String getHubraumInCcm();

}
