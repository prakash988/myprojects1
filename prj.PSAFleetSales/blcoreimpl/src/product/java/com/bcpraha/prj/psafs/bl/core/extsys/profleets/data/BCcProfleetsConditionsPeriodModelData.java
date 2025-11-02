package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsConditionsPeriodModelData}
 * </p>
 * <p>
 * Description: Profleets conditional period model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 12:09
 */
public class BCcProfleetsConditionsPeriodModelData implements BCiProfleetsConditionPeriodModelData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private BCcDataId discountId;
	private BCcDataId contractId;
	private BCcDataId modelSetId;
	private Date validStartDate;
	private Date validEndDate;
	private BigDecimal discountPercentage;
	private BigDecimal restMargin;
	private String filler;

	@Override
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * Sets countryCode
	 *
	 * @param aCountryCode countryCode
	 */
	public void setCountryCode(String aCountryCode) {
		countryCode = aCountryCode;
	}

	@Override
	public String getBrandCode() {
		return brandCode;
	}

	/**
	 * Sets brandCode
	 *
	 * @param aBrandCode brandCode
	 */
	public void setBrandCode(String aBrandCode) {
		brandCode = aBrandCode;
	}

	@Override
	public String getMovementCode() {
		return movementCode;
	}

	/**
	 * Sets movementCode
	 *
	 * @param aMovementCode movementCode
	 */
	public void setMovementCode(String aMovementCode) {
		movementCode = aMovementCode;
	}

	@Override
	public BCcDataId getDiscountId() {
		return discountId;
	}

	/**
	 * Sets discountId
	 *
	 * @param aDiscountId discountId
	 */
	public void setDiscountId(BCcDataId aDiscountId) {
		discountId = aDiscountId;
	}

	@Override
	public BCcDataId getContractId() {
		return contractId;
	}

	/**
	 * Sets contractId
	 *
	 * @param aContractId contractId
	 */
	public void setContractId(BCcDataId aContractId) {
		contractId = aContractId;
	}

	@Override
	public BCcDataId getModelSetId() {
		return modelSetId;
	}

	/**
	 * Sets modelSetId
	 *
	 * @param aModelSetId modelSetId
	 */
	public void setModelSetId(BCcDataId aModelSetId) {
		modelSetId = aModelSetId;
	}

	@Override
	public Date getValidStartDate() {
		return validStartDate;
	}

	/**
	 * Sets validStartDate
	 *
	 * @param aValidStartDate validStartDate
	 */
	public void setValidStartDate(Date aValidStartDate) {
		validStartDate = aValidStartDate;
	}

	@Override
	public Date getValidEndDate() {
		return validEndDate;
	}

	/**
	 * Sets validEndDate
	 *
	 * @param aValidEndDate validEndDate
	 */
	public void setValidEndDate(Date aValidEndDate) {
		validEndDate = aValidEndDate;
	}

	@Override
	public BigDecimal getDiscountPercentage() {
		return discountPercentage;
	}

	/**
	 * Sets discountPercentage
	 *
	 * @param aDiscountPercentage discountPercentage
	 */
	public void setDiscountPercentage(BigDecimal aDiscountPercentage) {
		discountPercentage = aDiscountPercentage;
	}

	@Override
	public BigDecimal getRestMargin() {
		return restMargin;
	}

	/**
	 * Sets restMargin
	 *
	 * @param aRestMargin restMargin
	 */
	public void setRestMargin(BigDecimal aRestMargin) {
		restMargin = aRestMargin;
	}

	@Override
	public String getFiller() {
		return filler;
	}

	/**
	 * Sets filler
	 *
	 * @param aFiller filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}
}
