package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbCarModel}
 * </p>
 * <p>
 * Description: Ifdb  model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2020 16:07
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbCarModel {

	/**
	 * Gets car model .
	 *
	 * @return the car model
	 */
	@CSVColumnMapping(names = "ProductId", ord = 1, wordLengths = 30)
	String getCarModelCode();

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	@CSVColumnMapping(names = "ProductName", ord = 2, wordLengths = 100)
	String getCarModelName();

	/**
	 * Gets market .
	 *
	 * @return the market
	 */
	@CSVColumnMapping(names = "Country", ord = 3, wordLengths = 30)
	String getMarketCode();

	/**
	 * Gets available.
	 *
	 * @return the  available
	 */
	@CSVColumnMapping(names = "Orderable", ord = 4, wordLengths = 1)
	Boolean getAvailable();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "DisplayOrder", ord = 5, wordLengths = 10)
	Integer getSortOrder();

	/**
	 * Gets utilization .
	 *
	 * @return the utilization
	 */
	@CSVColumnMapping(names = "ManufacturingCategoryCriteria", ord = 6, wordLengths = 1)
	String getUtilizationCode();

	/**
	 * Gets car line .
	 *
	 * @return the car line
	 */
	@CSVColumnMapping(names = "LCDV-Family", ord = 7, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets body assignment .
	 *
	 * @return the body assignment
	 */
	@CSVColumnMapping(names = "LCDV-BodyType", ord = 8, wordLengths = 2)
	String getBodyAssignment();

	/**
	 * Gets body 1 .
	 *
	 * @return the body 1
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-1", ord = 9, wordLengths = 14)
	String getBody1();

	/**
	 * Gets body 2 .
	 *
	 * @return the body 2
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-2", ord = 10, wordLengths = 14)
	String getBody2();

	/**
	 * Gets body 3 .
	 *
	 * @return the body 3
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-3", ord = 11, wordLengths = 14)
	String getBody3();

	/**
	 * Gets body 4 .
	 *
	 * @return the body 4
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-4", ord = 12, wordLengths = 14)
	String getBody4();

	/**
	 * Gets body 5 .
	 *
	 * @return the body 5
	 */
	@CSVColumnMapping(names = "LCDV-BodyType-5", ord = 13, wordLengths = 14)
	String getBody5();

	/**
	 * Gets design assignment .
	 *
	 * @return the design assignment
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel", ord = 14, wordLengths = 2)
	String getDesignAssignmentTypeCode();

	/**
	 * Gets design 1 .
	 *
	 * @return the design 1
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-1", ord = 15, wordLengths = 9)
	String getDesign1();

	/**
	 * Gets design 2 .
	 *
	 * @return the design 2
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-2", ord = 16, wordLengths = 9)
	String getDesign2();

	/**
	 * Gets design 3 .
	 *
	 * @return the design 3
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-3", ord = 17, wordLengths = 9)
	String getDesign3();

	/**
	 * Gets design 4 .
	 *
	 * @return the design 4
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-4", ord = 18, wordLengths = 9)
	String getDesign4();

	/**
	 * Gets design 5 .
	 *
	 * @return the design 5
	 */
	@CSVColumnMapping(names = "LCDV-TrimLevel-5", ord = 19, wordLengths = 9)
	String getDesign5();

	/**
	 * Gets engine assignment .
	 *
	 * @return the engine assignment
	 */
	@CSVColumnMapping(names = "LCDV-engine", ord = 20, wordLengths = 2)
	String getEngineAssignmentTypeCode();

	/**
	 * Gets engine 1 .
	 *
	 * @return the engine 1
	 */
	@CSVColumnMapping(names = "LCDV-engine-1", ord = 21, wordLengths = 14)
	String getEngine1();

	/**
	 * Gets engine 2 .
	 *
	 * @return the engine 2
	 */
	@CSVColumnMapping(names = "LCDV-engine-2", ord = 22, wordLengths = 14)
	String getEngine2();

	/**
	 * Gets engine 3 .
	 *
	 * @return the engine 3
	 */
	@CSVColumnMapping(names = "LCDV-engine-3", ord = 23, wordLengths = 14)
	String getEngine3();

	/**
	 * Gets engine 4 .
	 *
	 * @return the engine 4
	 */
	@CSVColumnMapping(names = "LCDV-engine-4", ord = 24, wordLengths = 14)
	String getEngine4();

	/**
	 * Gets engine 5 .
	 *
	 * @return the engine 5
	 */
	@CSVColumnMapping(names = "LCDV-engine-5", ord = 25, wordLengths = 14)
	String getEngine5();

	/**
	 * Gets gear box assignment .
	 *
	 * @return the gear box assignment
	 */
	@CSVColumnMapping(names = "LCDV-GearBox", ord = 26, wordLengths = 2)
	String getGearBoxAssignmentTypeCode();

	/**
	 * Gets gear box 1 .
	 *
	 * @return the gear box 1
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-2", ord = 27, wordLengths = 9)
	String getGearBox1();

	/**
	 * Gets gear box 2 .
	 *
	 * @return the gear box 2
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-3", ord = 28, wordLengths = 9)
	String getGearBox2();

	/**
	 * Gets gear box 3 .
	 *
	 * @return the gear box 3
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-4", ord = 29, wordLengths = 9)
	String getGearBox3();

	/**
	 * Gets gear box 4 .
	 *
	 * @return the gear box 4
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-5", ord = 30, wordLengths = 9)
	String getGearBox4();

	/**
	 * Gets gear box 5 .
	 *
	 * @return the gear box 5
	 */
	@CSVColumnMapping(names = "LCDV-GearBox-6", ord = 31, wordLengths = 9)
	String getGearBox5();

	/**
	 * Gets country assignment .
	 *
	 * @return the country assignment
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.", ord = 32, wordLengths = 2)
	String getCountryAssignmentTypeCode();

	/**
	 * Gets country 1 .
	 *
	 * @return the country 1
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-1", ord = 33, wordLengths = 14)
	String getCountry1();

	/**
	 * Gets country 2 .
	 *
	 * @return the country 2
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-2", ord = 34, wordLengths = 14)
	String getCountry2();

	/**
	 * Gets country 3 .
	 *
	 * @return the country 3
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-3", ord = 35, wordLengths = 14)
	String getCountry3();

	/**
	 * Gets country 4 .
	 *
	 * @return the country 4
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-4", ord = 36, wordLengths = 14)
	String getCountry4();

	/**
	 * Gets country 5 .
	 *
	 * @return the country 5
	 */
	@CSVColumnMapping(names = "LCDV-BaseConc.-5", ord = 37, wordLengths = 14)
	String getCountry5();

	/**
	 * Gets customer segment assignment .
	 *
	 * @return the customer segment assignment
	 */
	@CSVColumnMapping(names = "LCDV-Customer", ord = 38, wordLengths = 2)
	String getCustomerSegmentAssignmentTypeCode();

	/**
	 * Gets customer segment 1 .
	 *
	 * @return the customer segment 1
	 */
	@CSVColumnMapping(names = "LCDV-Customer-1", ord = 39, wordLengths = 14)
	String getCustomerSegment1();

	/**
	 * Gets customer segment 2 .
	 *
	 * @return the customer segment 2
	 */
	@CSVColumnMapping(names = "LCDV-Customer-2", ord = 40, wordLengths = 14)
	String getCustomerSegment2();

	/**
	 * Gets customer segment 3 .
	 *
	 * @return the customer segment 3
	 */
	@CSVColumnMapping(names = "LCDV-Customer-3", ord = 41, wordLengths = 14)
	String getCustomerSegment3();

	/**
	 * Gets customer segment 4 .
	 *
	 * @return the customer segment 4
	 */
	@CSVColumnMapping(names = "LCDV-Customer-4", ord = 42, wordLengths = 14)
	String getCustomerSegment4();

	/**
	 * Gets customer segment 5 .
	 *
	 * @return the customer segment 5
	 */
	@CSVColumnMapping(names = "LCDV-Customer-5", ord = 43, wordLengths = 14)
	String getCustomerSegment5();

	/**
	 * Gets model year assignment .
	 *
	 * @return the model year assignment
	 */
	@CSVColumnMapping(names = "LCDV-Model Year", ord = 44, wordLengths = 2)
	String getModelYearAssignmentTypeCode();

	/**
	 * Gets model year 1 .
	 *
	 * @return the model year 1
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-1", ord = 45, wordLengths = 29)
	String getModelYear1();

	/**
	 * Gets model year 2 .
	 *
	 * @return the model year 2
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-2", ord = 46, wordLengths = 29)
	String getModelYear2();

	/**
	 * Gets model year 3 .
	 *
	 * @return the model year 3
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-3", ord = 47, wordLengths = 29)
	String getModelYear3();

	/**
	 * Gets model year 4 .
	 *
	 * @return the model year 4
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-4", ord = 48, wordLengths = 29)
	String getModelYear4();

	/**
	 * Gets model year 5 .
	 *
	 * @return the model year 5
	 */
	@CSVColumnMapping(names = "LCDV-Model Year-5", ord = 49, wordLengths = 29)
	String getModelYear5();

	/**
	 * Gets fuel assignment .
	 *
	 * @return the fuel assignment
	 */
	@CSVColumnMapping(names = "Energy", ord = 50, wordLengths = 2)
	String getFuelAssignmentTypeCode();

	/**
	 * Gets fuel 1 .
	 *
	 * @return the fuel 1
	 */
	@CSVColumnMapping(names = "Energy-1", ord = 51, wordLengths = 2)
	String getFuel1();

	/**
	 * Gets fuel 2 .
	 *
	 * @return the fuel 2
	 */
	@CSVColumnMapping(names = "Energy-2", ord = 52, wordLengths = 2)
	String getFuel2();

	/**
	 * Gets fuel 3 .
	 *
	 * @return the fuel 3
	 */
	@CSVColumnMapping(names = "Energy-3", ord = 53, wordLengths = 2)
	String getFuel3();

	/**
	 * Gets fuel 4 .
	 *
	 * @return the fuel 4
	 */
	@CSVColumnMapping(names = "Energy-4", ord = 54, wordLengths = 2)
	String getFuel4();

	/**
	 * Gets fuel 5 .
	 *
	 * @return the fuel 5
	 */
	@CSVColumnMapping(names = "Energy-5", ord = 55, wordLengths = 2)
	String getFuel5();

}
