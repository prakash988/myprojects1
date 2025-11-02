package com.bcpraha.prj.psafs.bl.common.to.sales;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiSalesAnalysisItemOTO}
 * </p>
 * <p>
 * Description: sales analysis item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 10:55 AM
 */
@BlTO
@PlTO(idProperty = "salesId")
public interface BCiSalesAnalysisItemOTO extends BCiOutputDataObject {

	/**
	 * @return sales id
	 */
	BCcDataId getSalesId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return sales type
	 */
	BCnSalesType getSalesType();

	/**
	 * @return is b2b sale
	 */
	boolean isB2bSale();

	/**
	 * @return order number
	 */
	String getOrderNumber();

	/**
	 * @return the leaser order number
	 */
	String getLeaserOrderNumber();

	/**
	 * @return order date
	 */
	Date getOrderDate();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return promo code 1
	 */
	String getPromoCode1();

	/**
	 * @return the promo code 1 matching flag
	 */
	boolean isPromoCode1Matching();

	/**
	 * @return promo code 2
	 */
	String getPromoCode2();

	/**
	 * @return the c1st channel
	 */
	String getC1stChannel();

	/**
	 * @return channel
	 */
	String getChannel();

	/**
	 * @return sub channel
	 */
	String getSubChannel();

	/**
	 * @return sub sub channel
	 */
	String getSubSubChannel();

	/**
	 * @return deal number
	 */
	String getDealNumber();

	/**
	 * @return the deal line number
	 */
	String getDealLineNumber();

	/**
	 * @return the deal line ident
	 */
	String getDealLineIdent();

	/**
	 * @return buyback type
	 */
	String getBuybackType();

	/**
	 * @return the buy back type name
	 */
	String getBuybackTypeName();

	/**
	 * @return the fleet code
	 */
	String getFleetCode();

	/**
	 * @return the payment method code
	 */
	String getPaymentMethodCode();

	/**
	 * @return the promotional operation 1
	 */
	String getPromotionalOperation1();

	/**
	 * @return the promotional operation 2
	 */
	String getPromotionalOperation2();

	/**
	 * @return the promotional operation 3
	 */
	String getPromotionalOperation3();

	/**
	 * @return the promotional operation 4
	 */
	String getPromotionalOperation4();

	/**
	 * @return the promotional operation 5
	 */
	String getPromotionalOperation5();

	/**
	 * @return the financing company code
	 */
	String getFinancingCompanyCode();

	/**
	 * @return the net prince without taxes
	 */
	BigDecimal getNetPriceWithoutTaxes();

	/**
	 * @return the net price including taxes
	 */
	BigDecimal getNetPriceIncludingTaxes();

	/**
	 * @return the price without taxes
	 */
	BigDecimal getPriceWithoutTaxes();

	/**
	 * @return the price including taxes
	 */
	BigDecimal getPriceIncludingTaxes();

	/**
	 * @return b2b discount
	 */
	BigDecimal getB2bDiscount();

	/**
	 * @return the b2b discount without taxes
	 */
	BigDecimal getB2bDiscountWithoutTaxes();

	/**
	 * @return the b2b discount including taxes
	 */
	BigDecimal getB2bDiscountIncludingTaxes();

	/**
	 * @return the global discount
	 */
	BigDecimal getGlobalDiscount();

	/**
	 * @return the global discount without taxes
	 */
	BigDecimal getGlobalDiscountWithoutTaxes();

	/**
	 * @return the global discount including taxes
	 */
	BigDecimal getGlobalDiscountIncludingTaxes();

	/**
	 * @return teh benefits
	 */
	BigDecimal getBenefits();

	/**
	 * @return the carDiscount
	 */
	BigDecimal getCarDiscount();

	/**
	 * @return the cataloguePrice
	 */
	BigDecimal getCataloguePrice();

	/**
	 * @return the cataloguePriceIncludingVat
	 */
	BigDecimal getCataloguePriceIncludingVat();

	/**
	 * @return the invoiceAmount
	 */
	BigDecimal getInvoiceAmount();

	/**
	 * @return the invoiceAmountIncludingVat
	 */
	BigDecimal getInvoiceAmountIncludingVat();

	/**
	 * @return the optionCataloguePrice
	 */
	BigDecimal getOptionCataloguePrice();

	/**
	 * @return the optionInvoiceAmount
	 */
	BigDecimal getOptionInvoiceAmount();

	/**
	 * @return the optionCount
	 */
	Integer getOptionCount();

	/**
	 * @return the car
	 */
	String getCar();

	/**
	 * @return caf
	 */
	String getCaf();

	/**
	 * @return vin
	 */
	String getVin();

	/**
	 * @return the vehicle status
	 */
	String getVehicleStatus();

	/**
	 * @return lcdv code
	 */
	String getCarModelVersionCode();

	/**
	 * @return registration number
	 */
	String getRegistrationNumber();

	/**
	 * @return registration date
	 */
	Date getRegistrationDate();

	/**
	 * @return sales date
	 */
	Date getSalesDate();

	/**
	 * @return sales cancellation date
	 */
	Date getSalesCancellationDate();

	/**
	 * @return the announced delivery date
	 */
	Date getAnnouncedDeliveryDate();

	/**
	 * @return the expected delivery date
	 */
	Date getExpectedDeliveryDate();

	/**
	 * @return teh deal create date
	 */
	Date getDealCreateDate();

	/**
	 * @return teh warranty valid since
	 */
	Date getWarrantyValidSince();

	/**
	 * @return car model version name
	 */
	String getCarModelVersionName();

	/**
	 * @return car line code
	 */
	String getCarLineCode();

	/**
	 * @return car line name
	 */
	String getCarLineName();

	/**
	 * @return car body code
	 */
	String getCarBodyCode();

	/**
	 * @return car design code
	 */
	String getCarDesignCode();

	/**
	 * @return car engine code
	 */
	String getCarEngineCode();

	/**
	 * @return car gear box code
	 */
	String getCarGearBoxCode();

	/**
	 * @return car country code
	 */
	String getCarCountryCode();

	/**
	 * @return car counter segment code
	 */
	String getCarCustomerSegmentCode();

	/**
	 * @return car model year code
	 */
	String getCarModelYearCode();

	/**
	 * @return car utilization code
	 */
	String getCarUtilizationCode();

	/**
	 * @return car fuel code
	 */
	String getCarFuelCode();

	/**
	 * @return the arcad actor code
	 */
	String getArcadActorCode();

	/**
	 * @return the c1st customer ident
	 */
	String getC1stCustomerIdent();

	/**
	 * @return the business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the sales ident
	 */
	String getSalesmanIdent();

	/**
	 * @return the countermark
	 */
	String getCountermark();

	/**
	 * @return the tenant type
	 */
	String getTenantType();

	/**
	 * @return contact company name
	 */
	String getContactCompanyName();

	/**
	 * @return contact tva
	 */
	String getContactTva();

	/**
	 * @return is contact customer exists
	 */
	boolean isContactCustomerExists();

	/**
	 * @return contact customer id
	 */
	BCcDataId getContactCustomerId();

	/**
	 * @return contact customer code
	 */
	String getContactCustomerCode();

	/**
	 * @return contact customer legal name
	 */
	String getContactCustomerLegalName();

	/**
	 * @return contact protocol exists
	 */
	boolean isContactProtocolExists();

	/**
	 * @return contact protocol id
	 */
	BCcDataId getContactProtocolId();

	/**
	 * @return contact protocol code
	 */
	String getContactProtocolCode();

	/**
	 * @return contact protocol type name
	 */
	String getContactProtocolTypeName();

	/**
	 * @return is contact protocol matches
	 */
	boolean isContactProtocolMatches();

	/**
	 * @return is contact protocol car model exists
	 */
	boolean isContactProtocolCarModelExists();

	/**
	 * @return relation contact company name
	 */
	String getRelationContactCompanyName();

	/**
	 * @return relation contact tva
	 */
	String getRelationContactTva();

	/**
	 * @return is relation contact customer exists
	 */
	boolean isRelationContactCustomerExists();

	/**
	 * @return relation contact customer id
	 */
	BCcDataId getRelationContactCustomerId();

	/**
	 * @return relation contact customer code
	 */
	String getRelationContactCustomerCode();

	/**
	 * @return relation contact customer legal name
	 */
	String getRelationContactCustomerLegalName();

	/**
	 * @return relation contact protocol exists
	 */
	boolean isRelationContactProtocolExists();

	/**
	 * @return relation contact protocol id
	 */
	BCcDataId getRelationContactProtocolId();

	/**
	 * @return relation contact protocol code
	 */
	String getRelationContactProtocolCode();

	/**
	 * @return relation contact protocol type name
	 */
	String getRelationContactProtocolTypeName();

	/**
	 * @return relation contact protocol matches
	 */
	boolean isRelationContactProtocolMatches();

	/**
	 * @return is relation contact protocol car model exists
	 */
	boolean isRelationContactProtocolCarModelExists();

	/**
	 * @return direct customer rrdi
	 */
	String getDirectCustomerRrdi();

	/**
	 * @return direct customer exists
	 */
	boolean isDirectCustomerExists();

	/**
	 * @return direct customer id
	 */
	BCcDataId getDirectCustomerId();

	/**
	 * @return direct customer code
	 */
	String getDirectCustomerCode();

	/**
	 * @return direct customer legal name
	 */
	String getDirectCustomerLegalName();

	/**
	 * @return direct protocol exists
	 */
	boolean isDirectProtocolExists();

	/**
	 * @return direct protocol id
	 */
	BCcDataId getDirectProtocolId();

	/**
	 * @return direct protocol code
	 */
	String getDirectProtocolCode();

	/**
	 * @return direct protocol type name
	 */
	String getDirectProtocolTypeName();

	/**
	 * @return direct protocol matches
	 */
	boolean isDirectProtocolMatches();

	/**
	 * @return is direct protocol car model exists
	 */
	boolean isDirectProtocolCarModelExists();

	/**
	 * @return direct leaser customer rrdi
	 */
	String getDirectLeaserCustomerRrdi();

	/**
	 * @return is direct leaser customer exists
	 */
	boolean isDirectLeaserCustomerExists();

	/**
	 * @return direct leaser customer id
	 */
	BCcDataId getDirectLeaserCustomerId();

	/**
	 * @return direct leaser customer code
	 */
	String getDirectLeaserCustomerCode();

	/**
	 * @return direct leaser customer legal name
	 */
	String getDirectLeaserCustomerLegalName();

	/**
	 * @return is direct leaser protocol exists
	 */
	boolean isDirectLeaserProtocolExists();

	/**
	 * @return direct leaser protocol id
	 */
	BCcDataId getDirectLeaserProtocolId();

	/**
	 * @return direct leaser protocol code
	 */
	String getDirectLeaserProtocolCode();

	/**
	 * @return direct leaser protocol type name
	 */
	String getDirectLeaserProtocolTypeName();

	/**
	 * @return is direct leaser protocol matches
	 */
	boolean isDirectLeaserProtocolMatches();

	/**
	 * @return is direct leaser protocol car model exists
	 */
	boolean isDirectLeaserProtocolCarModelExists();

	/**
	 * @return subscriber direct customer rrdi
	 */
	String getSubscriberDirectCustomerRrdi();

	/**
	 * @return is subscriber direct customer exists
	 */
	boolean isSubscriberDirectCustomerExists();

	/**
	 * @return subscriber direct customer id
	 */
	BCcDataId getSubscriberDirectCustomerId();

	/**
	 * @return subscriber direct customer code
	 */
	String getSubscriberDirectCustomerCode();

	/**
	 * @return subscriber direct customer legal name
	 */
	String getSubscriberDirectCustomerLegalName();

	/**
	 * @return is subscriber direct protocol exists
	 */
	boolean isSubscriberDirectProtocolExists();

	/**
	 * @return subscriber direct protocol id
	 */
	BCcDataId getSubscriberDirectProtocolId();

	/**
	 * @return subscriber direct protocol code
	 */
	String getSubscriberDirectProtocolCode();

	/**
	 * @return subscriber direct protocol type name
	 */
	String getSubscriberDirectProtocolTypeName();

	/**
	 * @return is subscriber direct protocol matches
	 */
	boolean isSubscriberDirectProtocolMatches();

	/**
	 * @return is subscriber direct protocol car model exists
	 */
	boolean isSubscriberDirectProtocolCarModelExists();

	/**
	 * @return the subscriberDirectIsCustomer
	 */
	boolean isSubscriberDirectIsCustomer();

	/**
	 * @return the subscriberDirectIsLeaser
	 */
	boolean isSubscriberDirectIsLeaser();

}
