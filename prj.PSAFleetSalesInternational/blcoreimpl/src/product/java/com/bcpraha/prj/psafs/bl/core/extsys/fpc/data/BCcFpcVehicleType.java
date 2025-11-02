package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcVehicleType}
 * </p>
 * <p>
 * Description: Car utilization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:45
 */
public class BCcFpcVehicleType extends BCcCommonFpcData implements BCiFpcVehicleType {

	private String languageCode;
	private String vehicleTypeCode;
	private String vehicleTypeDescription;

	@Override
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * Sets language code.
	 *
	 * @param aLanguageCode the language code
	 */
	public void setLanguageCode(String aLanguageCode) {
		languageCode = aLanguageCode;
	}

	@Override
	public String getVehicleTypeCode() {
		return vehicleTypeCode;
	}

	/**
	 * Sets car utilization code.
	 *
	 * @param aVehicleTypeCode the car utilization code
	 */
	public void setVehicleTypeCode(String aVehicleTypeCode) {
		vehicleTypeCode = aVehicleTypeCode;
	}

	@Override
	public String getVehicleTypeDescription() {
		return vehicleTypeDescription;
	}

	/**
	 * Sets car utilization name.
	 *
	 * @param aVehicleTypeDescription the car utilization name
	 */
	public void setVehicleTypeDescription(String aVehicleTypeDescription) {
		vehicleTypeDescription = aVehicleTypeDescription;
	}
}
