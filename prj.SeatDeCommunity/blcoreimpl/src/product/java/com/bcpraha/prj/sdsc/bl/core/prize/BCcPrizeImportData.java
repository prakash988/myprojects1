package com.bcpraha.prj.sdsc.bl.core.prize;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;

/**
 * <p>
 * Title: {@link BCcPrizeImportData}
 * </p>
 * <p>
 * Description: Prize import data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2019 12:08
 */
public class BCcPrizeImportData implements BCiPrizeImportData {

	private Integer year;
	private String prizeName;
	private Integer prizeCount;
	private BigDecimal prizePrice;
	private Boolean isPrizeSplitPossible;
	private Date prizeAvailableAt;
	private BCnPrizeRefusalDeadlineType refusalDeadlineType;
	private Integer refusalDecisionPeriod;
	private Date refusalDeadline;
	private Integer portalUserId;
	private String firstName;
	private String lastName;
	private Integer prizeCountUser;
	private Date prizeAcceptedAt;

	/**
	 * @return year
	 */
	@Override
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear set year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return pri
	 */
	@Override
	public String getPrizeName() {
		return prizeName;
	}

	/**
	 * @param aPrizeName set prize name
	 */
	public void setPrizeName(String aPrizeName) {
		prizeName = aPrizeName;
	}

	/**
	 * @return prize count
	 */
	@Override
	public Integer getPrizeCount() {
		return prizeCount;
	}

	/**
	 * @param aPrizeCount the prizeCount
	 */
	public void setPrizeCount(Integer aPrizeCount) {
		prizeCount = aPrizeCount;
	}

	/**
	 * @return prize price
	 */
	@Override
	public BigDecimal getPrizePrice() {
		return prizePrice;
	}

	/**
	 * @param aPrizePrice the prizePrice
	 */
	public void setPrizePrice(BigDecimal aPrizePrice) {
		prizePrice = aPrizePrice;
	}

	/**
	 * @return is it possible to split the prize
	 */
	@Override
	public Boolean getIsPrizeSplitPossible() {
		return isPrizeSplitPossible;
	}

	/**
	 * @param aIsPrizeSplitPossible the prizeSplitPossible
	 */
	public void setIsPrizeSplitPossible(Boolean aIsPrizeSplitPossible) {
		isPrizeSplitPossible = aIsPrizeSplitPossible;
	}

	/**
	 * @return prize available at
	 */
	@Override
	public Date getPrizeAvailableAt() {
		return prizeAvailableAt;
	}

	/**
	 * @param aPrizeAvailableAt the prizeAvailableAt
	 */
	public void setPrizeAvailableAt(Date aPrizeAvailableAt) {
		prizeAvailableAt = aPrizeAvailableAt;
	}

	/**
	 * @return refusal deadline type
	 */
	@Override
	public BCnPrizeRefusalDeadlineType getRefusalDeadlineType() {
		return refusalDeadlineType;
	}

	/**
	 * @param aRefusalDeadlineType the refusalDeadlineType
	 */
	public void setRefusalDeadlineType(BCnPrizeRefusalDeadlineType aRefusalDeadlineType) {
		refusalDeadlineType = aRefusalDeadlineType;
	}

	/**
	 * @return refusal deadline period
	 */
	@Override
	public Integer getRefusalDecisionPeriod() {
		return refusalDecisionPeriod;
	}

	/**
	 * @param aRefusalDecisionPeriod the refusalDecisionPeriod
	 */
	public void setRefusalDecisionPeriod(Integer aRefusalDecisionPeriod) {
		refusalDecisionPeriod = aRefusalDecisionPeriod;
	}

	/**
	 * @return refusal dead line
	 */
	@Override
	public Date getRefusalDeadline() {
		return refusalDeadline;
	}

	/**
	 * @param aRefusalDeadline the refusalDeadline
	 */
	public void setRefusalDeadline(Date aRefusalDeadline) {
		refusalDeadline = aRefusalDeadline;
	}

	/**
	 * @return winner portal user id
	 */
	@Override
	public Integer getPortalUserId() {
		return portalUserId;
	}

	/**
	 * @param aPortalUserId the portalUserId
	 */
	public void setPortalUserId(Integer aPortalUserId) {
		portalUserId = aPortalUserId;
	}

	/**
	 * @return winner first name
	 */
	@Override
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return winner last name
	 */
	@Override
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	/**
	 * @return winner prize count
	 */
	@Override
	public Integer getPrizeCountUser() {
		return prizeCountUser;
	}

	/**
	 * @param aPrizeCountUser the prizeCountUser
	 */
	public void setPrizeCountUser(Integer aPrizeCountUser) {
		prizeCountUser = aPrizeCountUser;
	}

	/**
	 * @return winner prize accepted at
	 */
	@Override
	public Date getPrizeAcceptedAt() {
		return prizeAcceptedAt;
	}

	/**
	 * @param aPrizeAcceptedAt the prizeAcceptedAt
	 */
	public void setPrizeAcceptedAt(Date aPrizeAcceptedAt) {
		prizeAcceptedAt = aPrizeAcceptedAt;
	}
}
