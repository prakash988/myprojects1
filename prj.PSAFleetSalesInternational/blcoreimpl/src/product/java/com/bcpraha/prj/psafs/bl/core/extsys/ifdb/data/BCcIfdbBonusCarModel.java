package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

/**
 * <p>
 * Title: {@link BCcIfdbBonusCarModel}
 * </p>
 * <p>
 * Description: Ifdb bonus car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 2:10 PM
 */
public class BCcIfdbBonusCarModel implements BCiIfdbBonusCarModel {

	private String bonusCarModelCode;
	private String bonusCode;
	private String carModelCode;
	private String eventType;
	private String mandantCode;
	private String marketCode;

	@Override
	public String getBonusCarModelCode() {
		return bonusCarModelCode;
	}

	/**
	 * @param aBonusCarModelCode the bonus car model code
	 */
	public void setBonusCarModelCode(String aBonusCarModelCode) {
		bonusCarModelCode = aBonusCarModelCode;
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
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the car model code
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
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
