package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcIfdbBonus}
 * </p>
 * <p>
 * Description: Ifdb bonus
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/6/2021 9:33 AM
 */
public class BCcIfdbBonus implements BCiIfdbBonus {

	private String protocolCode;
	private String bonusCode;
	private String bonusName;
	private String bonusShortName;
	private Boolean active;
	private Date orderValidSince;
	private Date orderValidUntil;
	private Date deliveryValidSince;
	private Date deliveryValidUntil;
	private Date registrationValidSince;
	private Date registrationValidUntil;
	private Integer bonusType;
	private Integer totalTargetVolume;
	private BigDecimal pricePerCar;
	private Integer bonusCalculationType;
	private Integer volumeFrom1;
	private BigDecimal bonusValue1;
	private Integer volumeFrom2;
	private BigDecimal bonusValue2;
	private Integer volumeFrom3;
	private BigDecimal bonusValue3;
	private Integer volumeFrom4;
	private BigDecimal bonusValue4;
	private Integer volumeFrom5;
	private BigDecimal bonusValue5;
	private Integer volumeFrom6;
	private BigDecimal bonusValue6;
	private Date customerSubsidiaryExclusionValidSince;
	private Date customerSubsidiaryExclusionValidUntil;
	private Integer customerSubsidiaryExclusionType;
	private Integer carUtilizationType;
	private Date utilizationExclusionValidSince;
	private Date utilizationExclusionValidUntil;
	private Integer utilizationExclusionType;
	private Integer mandantNumber;
	private Date carModelExclusionValidSince;
	private Date carModelExclusionValidUntil;
	private Integer carModelExclusionType;
	private String eventType;
	private String mandantCode;
	private String marketCode;

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocol code
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	@Override
	public String getBonusCode() {
		return bonusCode;
	}

	/**
	 * @param aBonusCode the bonus code
	 */
	public void setBonusCode(String aBonusCode) {
		bonusCode = aBonusCode;
	}

	@Override
	public String getBonusName() {
		return bonusName;
	}

	/**
	 * @param aBonusName the bonus name
	 */
	public void setBonusName(String aBonusName) {
		bonusName = aBonusName;
	}

	@Override
	public String getBonusShortName() {
		return bonusShortName;
	}

	/**
	 * @param aBonusShortName the bonus short name
	 */
	public void setBonusShortName(String aBonusShortName) {
		bonusShortName = aBonusShortName;
	}

	@Override
	public Boolean getActive() {
		return active;
	}

	/**
	 * @param aActive is active
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	@Override
	public Date getOrderValidSince() {
		return orderValidSince;
	}

	/**
	 * @param aOrderValidSince the order valid since
	 */
	public void setOrderValidSince(Date aOrderValidSince) {
		orderValidSince = aOrderValidSince;
	}

	@Override
	public Date getOrderValidUntil() {
		return orderValidUntil;
	}

	/**
	 * @param aOrderValidUntil the order valid until
	 */
	public void setOrderValidUntil(Date aOrderValidUntil) {
		orderValidUntil = aOrderValidUntil;
	}

	@Override
	public Date getDeliveryValidSince() {
		return deliveryValidSince;
	}

	/**
	 * @param aDeliveryValidSince the delivery valid since
	 */
	public void setDeliveryValidSince(Date aDeliveryValidSince) {
		deliveryValidSince = aDeliveryValidSince;
	}

	@Override
	public Date getDeliveryValidUntil() {
		return deliveryValidUntil;
	}

	/**
	 * @param aDeliveryValidUntil the delivery valid until
	 */
	public void setDeliveryValidUntil(Date aDeliveryValidUntil) {
		deliveryValidUntil = aDeliveryValidUntil;
	}

	@Override
	public Date getRegistrationValidSince() {
		return registrationValidSince;
	}

	/**
	 * @param aRegistrationValidSince the registration valid since
	 */
	public void setRegistrationValidSince(Date aRegistrationValidSince) {
		registrationValidSince = aRegistrationValidSince;
	}

	@Override
	public Date getRegistrationValidUntil() {
		return registrationValidUntil;
	}

	/**
	 * @param aRegistrationValidUntil the registration valid until
	 */
	public void setRegistrationValidUntil(Date aRegistrationValidUntil) {
		registrationValidUntil = aRegistrationValidUntil;
	}

	@Override
	public Integer getBonusType() {
		return bonusType;
	}

	/**
	 * @param aBonusType the bonus type
	 */
	public void setBonusType(Integer aBonusType) {
		bonusType = aBonusType;
	}

	@Override
	public Integer getTotalTargetVolume() {
		return totalTargetVolume;
	}

	/**
	 * @param aTotalTargetVolume the car count
	 */
	public void setTotalTargetVolume(Integer aTotalTargetVolume) {
		totalTargetVolume = aTotalTargetVolume;
	}

	@Override
	public BigDecimal getPricePerCar() {
		return pricePerCar;
	}

	/**
	 * @param aPricePerCar the total amount
	 */
	public void setPricePerCar(BigDecimal aPricePerCar) {
		pricePerCar = aPricePerCar;
	}

	@Override
	public Integer getBonusCalculationType() {
		return bonusCalculationType;
	}

	/**
	 * @param aBonusCalculationType the bonus calculation type
	 */
	public void setBonusCalculationType(Integer aBonusCalculationType) {
		bonusCalculationType = aBonusCalculationType;
	}

	@Override
	public Integer getVolumeFrom1() {
		return volumeFrom1;
	}

	/**
	 * @param aVolumeFrom1 the volume from 1
	 */
	public void setVolumeFrom1(Integer aVolumeFrom1) {
		volumeFrom1 = aVolumeFrom1;
	}

	@Override
	public BigDecimal getBonusValue1() {
		return bonusValue1;
	}

	/**
	 * @param aBonusValue1 the bonus value 1
	 */
	public void setBonusValue1(BigDecimal aBonusValue1) {
		bonusValue1 = aBonusValue1;
	}

	@Override
	public Integer getVolumeFrom2() {
		return volumeFrom2;
	}

	/**
	 * @param aVolumeFrom2 the volume from 2
	 */
	public void setVolumeFrom2(Integer aVolumeFrom2) {
		volumeFrom2 = aVolumeFrom2;
	}

	@Override
	public BigDecimal getBonusValue2() {
		return bonusValue2;
	}

	/**
	 * @param aBonusValue2 the bonus value 2
	 */
	public void setBonusValue2(BigDecimal aBonusValue2) {
		bonusValue2 = aBonusValue2;
	}

	@Override
	public Integer getVolumeFrom3() {
		return volumeFrom3;
	}

	/**
	 * @param aVolumeFrom3 the volume from 3
	 */
	public void setVolumeFrom3(Integer aVolumeFrom3) {
		volumeFrom3 = aVolumeFrom3;
	}

	@Override
	public BigDecimal getBonusValue3() {
		return bonusValue3;
	}

	/**
	 * @param aBonusValue3 the bonus value 3
	 */
	public void setBonusValue3(BigDecimal aBonusValue3) {
		bonusValue3 = aBonusValue3;
	}

	@Override
	public Integer getVolumeFrom4() {
		return volumeFrom4;
	}

	/**
	 * @param aVolumeFrom4 the volume from 4
	 */
	public void setVolumeFrom4(Integer aVolumeFrom4) {
		volumeFrom4 = aVolumeFrom4;
	}

	@Override
	public BigDecimal getBonusValue4() {
		return bonusValue4;
	}

	/**
	 * @param aBonusValue4 the bonus value 4
	 */
	public void setBonusValue4(BigDecimal aBonusValue4) {
		bonusValue4 = aBonusValue4;
	}

	@Override
	public Integer getVolumeFrom5() {
		return volumeFrom5;
	}

	/**
	 * @param aVolumeFrom5 the volume from 5
	 */
	public void setVolumeFrom5(Integer aVolumeFrom5) {
		volumeFrom5 = aVolumeFrom5;
	}

	@Override
	public BigDecimal getBonusValue5() {
		return bonusValue5;
	}

	/**
	 * @param aBonusValue5 the bonus value 5
	 */
	public void setBonusValue5(BigDecimal aBonusValue5) {
		bonusValue5 = aBonusValue5;
	}

	@Override
	public Integer getVolumeFrom6() {
		return volumeFrom6;
	}

	/**
	 * @param aVolumeFrom6 the volume from 6
	 */
	public void setVolumeFrom6(Integer aVolumeFrom6) {
		volumeFrom6 = aVolumeFrom6;
	}

	@Override
	public BigDecimal getBonusValue6() {
		return bonusValue6;
	}

	/**
	 * @param aBonusValue6 the bonus value 6
	 */
	public void setBonusValue6(BigDecimal aBonusValue6) {
		bonusValue6 = aBonusValue6;
	}

	@Override
	public Date getCustomerSubsidiaryExclusionValidSince() {
		return customerSubsidiaryExclusionValidSince;
	}

	/**
	 * @param aCustomerSubsidiaryExclusionValidSince the customer subsidiary exclusion valid since
	 */
	public void setCustomerSubsidiaryExclusionValidSince(Date aCustomerSubsidiaryExclusionValidSince) {
		customerSubsidiaryExclusionValidSince = aCustomerSubsidiaryExclusionValidSince;
	}

	@Override
	public Date getCustomerSubsidiaryExclusionValidUntil() {
		return customerSubsidiaryExclusionValidUntil;
	}

	/**
	 * @param aCustomerSubsidiaryExclusionValidUntil the customer subsidiary exclusion valid until
	 */
	public void setCustomerSubsidiaryExclusionValidUntil(Date aCustomerSubsidiaryExclusionValidUntil) {
		customerSubsidiaryExclusionValidUntil = aCustomerSubsidiaryExclusionValidUntil;
	}

	@Override
	public Integer getCustomerSubsidiaryExclusionType() {
		return customerSubsidiaryExclusionType;
	}

	/**
	 * @param aCustomerSubsidiaryExclusionType the customer subsidiary exclusion type
	 */
	public void setCustomerSubsidiaryExclusionType(Integer aCustomerSubsidiaryExclusionType) {
		customerSubsidiaryExclusionType = aCustomerSubsidiaryExclusionType;
	}

	@Override
	public Integer getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * @param aCarUtilizationType the car utilization type (PC/LCV)
	 */
	public void setCarUtilizationType(Integer aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	@Override
	public Date getUtilizationExclusionValidSince() {
		return utilizationExclusionValidSince;
	}

	/**
	 * @param aUtilizationExclusionValidSince the utilization exclusion valid since
	 */
	public void setUtilizationExclusionValidSince(Date aUtilizationExclusionValidSince) {
		utilizationExclusionValidSince = aUtilizationExclusionValidSince;
	}

	@Override
	public Date getUtilizationExclusionValidUntil() {
		return utilizationExclusionValidUntil;
	}

	/**
	 * @param aUtilizationExclusionValidUntil the utilization exclusion valid until
	 */
	public void setUtilizationExclusionValidUntil(Date aUtilizationExclusionValidUntil) {
		utilizationExclusionValidUntil = aUtilizationExclusionValidUntil;
	}

	@Override
	public Integer getUtilizationExclusionType() {
		return utilizationExclusionType;
	}

	/**
	 * @param aUtilizationExclusionType the utilization exclusion type
	 */
	public void setUtilizationExclusionType(Integer aUtilizationExclusionType) {
		utilizationExclusionType = aUtilizationExclusionType;
	}

	@Override
	public Integer getMandantNumber() {
		return mandantNumber;
	}

	/**
	 * @param aMandantNumber the mandant
	 */
	public void setMandantNumber(Integer aMandantNumber) {
		mandantNumber = aMandantNumber;
	}

	@Override
	public Date getCarModelExclusionValidSince() {
		return carModelExclusionValidSince;
	}

	/**
	 * @param aCarModelExclusionValidSince the car model exclusion valid since
	 */
	public void setCarModelExclusionValidSince(Date aCarModelExclusionValidSince) {
		carModelExclusionValidSince = aCarModelExclusionValidSince;
	}

	@Override
	public Date getCarModelExclusionValidUntil() {
		return carModelExclusionValidUntil;
	}

	/**
	 * @param aCarModelExclusionValidUntil the car model exclusion valid until
	 */
	public void setCarModelExclusionValidUntil(Date aCarModelExclusionValidUntil) {
		carModelExclusionValidUntil = aCarModelExclusionValidUntil;
	}

	@Override
	public Integer getCarModelExclusionType() {
		return carModelExclusionType;
	}

	/**
	 * @param aCarModelExclusionType the car model exclusion type
	 */
	public void setCarModelExclusionType(Integer aCarModelExclusionType) {
		carModelExclusionType = aCarModelExclusionType;
	}

	@Override
	public String getEventType() {
		return eventType;
	}

	/**
	 * @param aEventType the event type
	 */
	public void setEventType(String aEventType) {
		eventType = aEventType;
	}

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @param aMandantCode the mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * @param aMarketCode the country code
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}
}
