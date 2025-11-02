package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsModelSetData}
 * </p>
 * <p>
 * Description: Profleets modelSet
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 12:17
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsModelSetData {

	/**
	 * @return country code
	 */
	@CSVColumnMapping(names = "Country", ord = 1, wordLengths = 2)
	String getCountryCode();

	/**
	 * @return brand code
	 */
	@CSVColumnMapping(names = "Brand", ord = 2, wordLengths = 2)
	String getBrandCode();

	/**
	 * @return movement code
	 */
	@CSVColumnMapping(names = "Movement", ord = 3, wordLengths = 4)
	String getMovementCode();

	/**
	 * @return model set id
	 */
	@CSVColumnMapping(names = "ModelSetId", ord = 4, wordLengths = 30)
	BCcDataId getModelSetId();

	/**
	 * @return model set name
	 */
	@CSVColumnMapping(names = "ModelSetName", ord = 5, wordLengths = 100)
	String getModelSetName();

	/**
	 * @return manufacturing type
	 */
	@CSVColumnMapping(names = "ManufacturingCategoryCriteria", ord = 6, wordLengths = 1)
	String getManufacturingCode();

	/**
	 * @return family
	 */
	@CSVColumnMapping(names = "LCDV-Family", ord = 7, wordLengths = 4)
	String getFamily();

	/**
	 * @return if it is body type
	 */
	@CSVColumnMapping(names = "LCDV-BodyType", ord = 8, wordLengths = 1)
	Boolean getBodyType();

	/**
	 * @return body type 1
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-1", ord = 9, wordLengths = 14)
	String getBodyType1();

	/**
	 * @return body type 2
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-2", ord = 10, wordLengths = 14)
	String getBodyType2();

	/**
	 * @return body type 3
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-3", ord = 11, wordLengths = 14)
	String getBodyType3();

	/**
	 * @return body type 4
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-4", ord = 12, wordLengths = 14)
	String getBodyType4();

	/**
	 * @return body type 5
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-5", ord = 13, wordLengths = 14)
	String getBodyType5();

	/**
	 * @return trim level condition
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel", ord = 14, wordLengths = 1)
	Boolean getTrimLevel();

	/**
	 * @return trim level 1
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-1", ord = 15, wordLengths = 9)
	String getTrimLevel1();

	/**
	 * @return trim level 2
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-2", ord = 16, wordLengths = 9)
	String getTrimLevel2();

	/**
	 * @return trim level 3
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-3", ord = 17, wordLengths = 9)
	String getTrimLevel3();

	/**
	 * @return trim level 4
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-4", ord = 18, wordLengths = 9)
	String getTrimLevel4();

	/**
	 * @return trim level 5
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-5", ord = 19, wordLengths = 9)
	String getTrimLevel5();

	/**
	 * @return engine condition
	 */
	@CSVColumnMapping(names = "LCDV-Engine", ord = 20, wordLengths = 1)
	Boolean getEngine();

	/**
	 * @return engine 1
	 */
	@CSVColumnMapping(names = "LCDV-Engine-1", ord = 21, wordLengths = 14)
	String getEngine1();

	/**
	 * @return engine 2
	 */
	@CSVColumnMapping(names = "LCDV-Engine-2", ord = 22, wordLengths = 14)
	String getEngine2();

	/**
	 * @return engine 3
	 */
	@CSVColumnMapping(names = "LCDV-Engine-3", ord = 23, wordLengths = 14)
	String getEngine3();

	/**
	 * @return engine 4
	 */
	@CSVColumnMapping(names = "LCDV-Engine-4", ord = 24, wordLengths = 14)
	String getEngine4();

	/**
	 * @return engine 5
	 */
	@CSVColumnMapping(names = "LCDV-Engine-5", ord = 25, wordLengths = 14)
	String getEngine5();

	/**
	 * @return gear box
	 */
	@CSVColumnMapping(names = "LCDV-GearBox", ord = 26, wordLengths = 1)
	Boolean getGearBox();

	/**
	 * @return gear box 1
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-1", ord = 27, wordLengths = 9)
	String getGearBox1();

	/**
	 * @return gear box 2
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-2", ord = 28, wordLengths = 9)
	String getGearBox2();

	/**
	 * @return gear box 3
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-3", ord = 29, wordLengths = 9)
	String getGearBox3();

	/**
	 * @return gear box 4
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-4", ord = 30, wordLengths = 9)
	String getGearBox4();

	/**
	 * @return gear box 5
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-5", ord = 31, wordLengths = 9)
	String getGearBox5();

	/**
	 * @return base conception
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.", ord = 32, wordLengths = 1)
	Boolean getBaseConception();

	/**
	 * @return base conception 1
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-1", ord = 33, wordLengths = 14)
	String getBaseConception1();

	/**
	 * @return base conception 2
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-2", ord = 34, wordLengths = 14)
	String getBaseConception2();

	/**
	 * @return base conception 3
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-3", ord = 35, wordLengths = 14)
	String getBaseConception3();

	/**
	 * @return base conception 4
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-4", ord = 36, wordLengths = 14)
	String getBaseConception4();

	/**
	 * @return base conception 5
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-5", ord = 37, wordLengths = 14)
	String getBaseConception5();

	/**
	 * @return customer
	 */
	@CSVColumnMapping(names = "LCDV-Customer", ord = 38, wordLengths = 1)
	Boolean getCustomer();

	/**
	 * @return customer 1
	 */
	@CSVColumnMapping(names = "LCDV-Customer-1", ord = 39, wordLengths = 14)
	String getCustomer1();

	/**
	 * @return customer 2
	 */
	@CSVColumnMapping(names = "LCDV-Customer-2", ord = 40, wordLengths = 14)
	String getCustomer2();

	/**
	 * @return customer 3
	 */
	@CSVColumnMapping(names = "LCDV-Customer-3", ord = 41, wordLengths = 14)
	String getCustomer3();

	/**
	 * @return customer 4
	 */
	@CSVColumnMapping(names = "LCDV-Customer-4", ord = 42, wordLengths = 14)
	String getCustomer4();

	/**
	 * @return customer 5
	 */
	@CSVColumnMapping(names = "LCDV-Customer-5", ord = 43, wordLengths = 14)
	String getCustomer5();

	/**
	 * @return model year condition
	 */
	@CSVColumnMapping(names = "LCDV-ModelYear", ord = 44, wordLengths = 1)
	Boolean getModelYear();

	/**
	 * @return model year 1
	 */
	@CSVColumnMapping(names = "LCDV-ModelYear-1", ord = 45, wordLengths = 29)
	String getModelYear1();

	/**
	 * @return model year 2
	 */
	@CSVColumnMapping(names = "LCDV-ModelYear-2", ord = 46, wordLengths = 29)
	String getModelYear2();

	/**
	 * @return model year 3
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-3", ord = 47, wordLengths = 29)
	String getModelYear3();

	/**
	 * @return model year 4
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-4", ord = 48, wordLengths = 29)
	String getModelYear4();

	/**
	 * @return model year 5
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-5", ord = 49, wordLengths = 29)
	String getModelYear5();

	/**
	 * @return energy condition
	 */
	@CSVColumnMapping(names = "Energy", ord = 50, wordLengths = 1)
	Boolean getEnergy();

	/**
	 * @return energy 1
	 */
	@CSVColumnMapping(names = "Energy-1", ord = 51, wordLengths = 2)
	String getEnergy1();

	/**
	 * @return energy 2
	 */
	@CSVColumnMapping(names = "Energy-2", ord = 52, wordLengths = 2)
	String getEnergy2();

	/**
	 * @return energy 3
	 */
	@CSVColumnMapping(names = "Energy-3", ord = 53, wordLengths = 2)
	String getEnergy3();

	/**
	 * @return energy 4
	 */
	@CSVColumnMapping(names = "Energy-4", ord = 54, wordLengths = 2)
	String getEnergy4();

	/**
	 * @return energy 5
	 */
	@CSVColumnMapping(names = "Energy-5", ord = 55, wordLengths = 2)
	String getEnergy5();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 56, wordLengths = 324)
	String getFiller();

}
