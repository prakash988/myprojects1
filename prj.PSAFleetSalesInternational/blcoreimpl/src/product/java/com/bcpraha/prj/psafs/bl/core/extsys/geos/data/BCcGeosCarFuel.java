package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcGeosCarFuel}
 * </p>
 * <p>
 * Description: Geos car fuel
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 15:50
 */
public class BCcGeosCarFuel extends BCcCommonGeosData implements BCiGeosCarFuel {

	private String carFuelCode;
	private String carFuelName;
	private BCiDataFiller filler;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;
	private String productBrandCode;
	private String distributionBrandCode;

	/**
	 * Constructs {@link BCcGeosCarFuel}
	 */
	public BCcGeosCarFuel() {
		super();
	}

	@Override
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Sets carFuelCode
	 *
	 * @param aCarFuelCode carFuelCode
	 */
	public void setCarFuelCode(String aCarFuelCode) {
		carFuelCode = aCarFuelCode;
	}

	@Override
	public String getIdentifier() {
		return getCarFuelCode();
	}

	@Override
	public String getCarFuelName() {
		return carFuelName;
	}

	/**
	 * Sets the carFuelName
	 *
	 * @param aCarFuelName the carFuelName
	 */
	public void setCarFuelName(String aCarFuelName) {
		carFuelName = aCarFuelName;
	}

	/**
	 * @return the filler
	 */
	@Override
	public BCiDataFiller getFiller() {
		return filler;
	}

	/**
	 * @param aFiller the filler
	 */
	public void setFiller(BCiDataFiller aFiller) {
		filler = aFiller;
	}

	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sortOrder
	 *
	 * @param aSortOrder sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the productBrandCode
	 */
	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * @param aProductBrandCode the productBrandCode
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	/**
	 * @return the distributionBrandCode
	 */
	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	/**
	 * @param aDistributionBrandCode the distributionBrandCode
	 */
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}
}
