package com.bcpraha.prj.psafs.bl.core.extsys.essor.data;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcEssorBonusPayment}
 * </p>
 * <p>
 * Description: Essor Bonus Payment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.04.2022 9:15
 */
public class BCcEssorBonusPayment implements BCiEssorBonusPayment {
	private String marketCode;
	private String mandantCode;
	private String dataTypeCode;
	private String vin;
	private String customerRecipientRrdi;
	private String agent;
	private String type;
	private String operation;
	private BigDecimal cataloguePriceBonusInPercentage;
	private BigDecimal subisidiaryPrice;
	private BigDecimal bonusAmount;
	private BigDecimal remiseClient;
	private String motif;
	private String comment;
	private String userIdent;
	private BigDecimal prixCatHorsOptions;
	private BigDecimal prixDesOptions;
	private String filler;
	private String date1erEnvoi;

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * Sets code pays.
	 *
	 * @param aMarketCode the a code pays
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * Sets code marque.
	 *
	 * @param aMandantCode the a code marque
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	@Override
	public String getDataTypeCode() {
		return dataTypeCode;
	}

	/**
	 * Sets code mouvement.
	 *
	 * @param aDataTypeCode the a code mouvement
	 */
	public void setDataTypeCode(String aDataTypeCode) {
		dataTypeCode = aDataTypeCode;
	}

	@Override
	public String getVin() {
		return vin;
	}

	/**
	 * Sets vin.
	 *
	 * @param aVin the a vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	@Override
	public String getCustomerRecipientRrdi() {
		return customerRecipientRrdi;
	}

	/**
	 * Sets pdv.
	 *
	 * @param aCustomerRecipientRrdi the customer recipient rrdi
	 */
	public void setCustomerRecipientRrdi(String aCustomerRecipientRrdi) {
		customerRecipientRrdi = aCustomerRecipientRrdi;
	}

	@Override
	public String getAgent() {
		return agent;
	}

	/**
	 * Sets agent.
	 *
	 * @param aAgent the a agent
	 */
	public void setAgent(String aAgent) {
		agent = aAgent;
	}

	@Override
	public String getType() {
		return type;
	}

	/**
	 * Sets type.
	 *
	 * @param aType the a type
	 */
	public void setType(String aType) {
		type = aType;
	}

	@Override
	public String getOperation() {
		return operation;
	}

	/**
	 * Sets operation.
	 *
	 * @param aOperation the operation
	 */
	public void setOperation(String aOperation) {
		operation = aOperation;
	}

	@Override
	public BigDecimal getCataloguePriceBonusInPercentage() {
		return cataloguePriceBonusInPercentage;
	}

	/**
	 * Sets prix catalogue.
	 *
	 * @param aCataloguePriceBonusInPercentage the catalogue price
	 */
	public void setCataloguePriceBonusInPercentage(BigDecimal aCataloguePriceBonusInPercentage) {
		cataloguePriceBonusInPercentage = aCataloguePriceBonusInPercentage;
	}

	@Override
	public BigDecimal getSubisidiaryPrice() {
		return subisidiaryPrice;
	}

	/**
	 * Sets prix filiale.
	 *
	 * @param aSubisidiaryPrice the a prix filiale
	 */
	public void setSubisidiaryPrice(BigDecimal aSubisidiaryPrice) {
		subisidiaryPrice = aSubisidiaryPrice;
	}

	@Override
	public BigDecimal getBonusAmount() {
		return bonusAmount;
	}

	/**
	 * Sets montant forfaitaire.
	 *
	 * @param aBonusAmount the a montant forfaitaire
	 */
	public void setBonusAmount(BigDecimal aBonusAmount) {
		bonusAmount = aBonusAmount;
	}

	@Override
	public BigDecimal getRemiseClient() {
		return remiseClient;
	}

	/**
	 * Sets remise client.
	 *
	 * @param aRemiseClient the a remise client
	 */
	public void setRemiseClient(BigDecimal aRemiseClient) {
		remiseClient = aRemiseClient;
	}

	@Override
	public String getMotif() {
		return motif;
	}

	/**
	 * Sets motif.
	 *
	 * @param aMotif the a motif
	 */
	public void setMotif(String aMotif) {
		motif = aMotif;
	}

	@Override
	public String getComment() {
		return comment;
	}

	/**
	 * Sets comment.
	 *
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	@Override
	public String getUserIdent() {
		return userIdent;
	}

	/**
	 * Sets user id.
	 *
	 * @param aUserIdent the a user id
	 */
	public void setUserIdent(String aUserIdent) {
		userIdent = aUserIdent;
	}

	@Override
	public BigDecimal getPrixCatHorsOptions() {
		return prixCatHorsOptions;
	}

	/**
	 * Sets prix car hors options.
	 *
	 * @param aPrixCatHorsOptions the a prix car hors options
	 */
	public void setPrixCatHorsOptions(BigDecimal aPrixCatHorsOptions) {
		prixCatHorsOptions = aPrixCatHorsOptions;
	}

	@Override
	public BigDecimal getPrixDesOptions() {
		return prixDesOptions;
	}

	/**
	 * Sets prix des options.
	 *
	 * @param aPrixDesOptions the a prix des options
	 */
	public void setPrixDesOptions(BigDecimal aPrixDesOptions) {
		prixDesOptions = aPrixDesOptions;
	}

	@Override
	public String getFiller() {
		return filler;
	}

	/**
	 * Sets filler.
	 *
	 * @param aFiller the a filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}

	@Override
	public String getDate1erEnvoi() {
		return date1erEnvoi;
	}

	/**
	 * Sets date 1 er envoi.
	 *
	 * @param aDate1erEnvoi the a date 1 er envoi
	 */
	public void setDate1erEnvoi(String aDate1erEnvoi) {
		date1erEnvoi = aDate1erEnvoi;
	}
}
