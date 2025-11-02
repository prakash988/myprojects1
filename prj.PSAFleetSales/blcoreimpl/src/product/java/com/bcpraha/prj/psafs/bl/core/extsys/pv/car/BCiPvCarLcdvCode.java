package com.bcpraha.prj.psafs.bl.core.extsys.pv.car;

/**
 * <p>
 * Title: {@link BCiPvCarLcdvCode}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 22-11-2023 11:55
 */
public interface BCiPvCarLcdvCode {
	/**
	 * @return the carLineCode (length = 4 chars)
	 */
	String getCarLineCode();

	/**
	 * @return the carBodyCode (length = 2 chars)
	 */
	String getCarBodyCode();

	/**
	 * @return the carDesignCode (length = 1 char)
	 */
	String getCarDesignCode();

	/**
	 * @return the carEngineType (length = 2 chars)
	 */
	String getCarEngineType();

	/**
	 * @return the carGearType (length = 1 char)
	 */
	String getCarGearType();

	/**
	 * @return the carCountryCode (length = 2 chars)
	 */
	String getCarCountryCode();

	/**
	 * @return the carCustomerSegment (length = 2 chars)
	 */
	String getCarCustomerSegment();

	/**
	 * @return the carModelYear (length = 1 char)
	 */
	String getCarModelYear();

	/**
	 * @return the carModelYearVersion  (length = 1 char)
	 */
	String getCarModelYearVersion();

	/**
	 * @return the carExternalEquipment (length = 2 chars)
	 */
	String getCarExternalEquipment();

	/**
	 * @return the carExternalColourCode (length = 2 chars)
	 */
	String getCarExternalColourCode();

	/**
	 * @return the carInternalEquipment (length = 2 chars)
	 */
	String getCarInternalEquipment();

	/**
	 * @return the carInternalColourCode (length = 2 chars)
	 */
	String getCarInternalColourCode();

}
