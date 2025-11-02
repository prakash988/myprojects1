package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelData}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 9:00
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcProtocolBaseConditionCarModelData implements BCiCommercialPolicyData {

	private String protocolBaseConditionCode;
	private String carModelCode;
	private Boolean active;
	private String actionCode;
	private Integer sortOrder;
	private BigDecimal discount;
	private BigDecimal dealerRestMargin;
	private BigDecimal dealerRestMarginAmount;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROTOCOL_BASE_CONDITION_CAR_MODEL;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	@CSVColumnMapping(names = "carModelCode", ord = 2)
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Sets car model code.
	 *
	 * @param aCarModelCode the a car model code
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * Gets active.
	 *
	 * @return the active
	 */
	@CSVColumnMapping(names = "active", ord = 3)
	public Boolean getActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the a active
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets action code.
	 *
	 * @return the action code
	 */
	@CSVColumnMapping(names = "actionCode", ord = 4)
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * Sets action code.
	 *
	 * @param aActionCode the a action code
	 */
	public void setActionCode(String aActionCode) {
		actionCode = aActionCode;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "sortOrder", ord = 5)
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the a sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets protocol base condition code.
	 *
	 * @return the protocol base condition code
	 */
	@CSVColumnMapping(names = "protocolBaseConditionCode", ord = 6)
	public String getProtocolBaseConditionCode() {
		return protocolBaseConditionCode;
	}

	/**
	 * @return discount
	 */
	@CSVColumnMapping(names = "discount", ord = 7)
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return dealer rest margin
	 */
	@CSVColumnMapping(names = "dealerRestMargin", ord = 8)
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	/**
	 * @param aDealerRestMargin dealer rest margin
	 */
	public void setDealerRestMargin(BigDecimal aDealerRestMargin) {
		dealerRestMargin = aDealerRestMargin;
	}

	/**
	 * @return dealer rest margin amount
	 */
	@CSVColumnMapping(names = "dealerRestmarginAmount", ord = 8)
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

	/**
	 * @param aDealerRestMarginAmount dealer rest margin amount
	 */
	public void setDealerRestMarginAmount(BigDecimal aDealerRestMarginAmount) {
		dealerRestMarginAmount = aDealerRestMarginAmount;
	}

	/**
	 * Sets protocol base condition code.
	 *
	 * @param aProtocolBaseConditionCode the a protocol base condition code
	 */
	public void setProtocolBaseConditionCode(String aProtocolBaseConditionCode) {
		protocolBaseConditionCode = aProtocolBaseConditionCode;
	}

}
