package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalFieldType}
 * </p>
 * <p>
 * Description: Financial Approval Field
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 15:2700
 */
public enum BCnFinancialApprovalFieldType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	FINANCIAL_APPROVAL_STATE("FAS", "financialapprovalstate", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_FINANCIALAPPROVALSTATE, false),
	RESPONSIBLE_USER("RU", "responsibleuser", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_RESPONSIBLEUSER, false),
	PROFITABILITY_STUDY_CODE("PSC", "profitabilitystudycode", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PROFITABILITYSTUDYCODE, false),
	IS_CONFIDENTIAL("IC","isconfidential",BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISCONFIDENTIAL,false),
	TOTAL_CAR_COUNT("TCC", "totalcarcount", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_TOTALCARCOUNT, false),
	REQUESTED_TOTAL_CAR_COUNT("RTCC", "requestedtotalcarcount", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_REQUESTEDTOTALCARCOUNT, false),
	ICE_CAR_COUNT("ICC", "icecarcount", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ICECARCOUNT, false),
	BEV_PERCENTAGE("BP", "bevpercentage", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_BEVPERCENTAGE, false),
	//BEV_CAR_COUNT("BCC", "bevcarcount", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_BEVCARCOUNT),
	PHEV_PERCENTAGE("PP", "phevpercentage", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PHEVPERCENTAGE, false),
	//PHEV_CAR_COUNT("PCC", "phevcarcount", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PHEVCARCOUNT),
	GROSS_PROFIT_PER_CAR("GPPC", "grossprofitpercar", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_GROSSPROFITPERCAR, false),
	GROSS_PROFIT_RATIO("GPR", "grossprofitratio", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_GROSSPROFITRATIO, false),
	GROSS_PROFIT_GAP("GPG", "grossprofitgap", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_GROSSPROFITGAP, false),
	CO2_ICE("C2I", "co2ice", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_CO2ICE, true),
	FINANCIAL_APPROVAL_CUSTOMER_CATEGORY("FACC", "financialapprovalcustomercategory", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_FINANCIALAPPROVALCUSTOM, false),
	SALES_TYPE("ST", "salestype", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_SALESTYPE, false),
	FINANCING_TYPE("FT", "financingtype", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_FINANCINGTYPE, false),
	ADDITIONAL_F2M_MARGIN("AFM", "additionalf2mmargin", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ADDITIONALF2MMARGIN, true),
	IS_FORCED_INTERNATIONAL_VALIDATION("IFIV", "isforcedinternationalvalidation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISFORCEDINTERNATIONALVA, true),
	PAYMENT_TERM_LEAD_TIME_TYPE("PTLTT","paymenttermleadtimetype",BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PAYMENTTERMTYPE,false),
	PAYMENT_TERM_LEAD_TIME("PTLT","paymenttermleadtimetype",BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PAYMENTTERMLEADTIME,false),
	PAYMENT_TERM_LEAD_TIME_TYPE_NAME("PTLTN","paymenttermleadtimetypename",BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PAYMENTTERMTYPENAME,false),
	PAYMENT_TERMS_IN_DAYS("PTID", "paymenttermsindays", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PAYMENTTERMSINDAYS, false),
	PRICE_GUARANTEE_IN_MONTHS("PGIM", "priceguaranteeinmonths", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_PRICEGUARANTEEINMONTHS, false),
	DISCOUNT_GUARANTEE_IN_MONTHS("DGIM", "discountguaranteeinmonths", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_DISCOUNTGUARANTEEINMONT, false),
	SCHEDULED_DELIVERY_SINCE("SDS", "scheduleddeliverysince", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_SCHEDULEDDELIVERYSINCE, false),
	SCHEDULED_DELIVERY_UNTIL("SDU", "scheduleddeliveryuntil", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_SCHEDULEDDELIVERYUNTIL, false),
	IS_INTERNATIONAL_CORPORATE_CUSTOMER("IICC", "isinternationalcorporatecustomer", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISINTERNATIONALCORPORAT, false),
	IS_INTERNATIONAL_LONG_TERM_LEASER("IILTL", "isinternationallongtermleaser", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISINTERNATIONALLONGTERM, false),
	FINANCIAL_APPROVAL_CAR_SEGMENT_LIST("FACSL", "financialapprovalcarsegmentlist", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_FINANCIALAPPROVALCARSEG, false),
	EXCHANGE_RATE("ER", "exchangerate", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_EXCHANGERATE, false),
	BUYBACK_TYPE("BT", "buybacktype", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_BUYBACKTYPE, false),
	AVERAGE_MONTHLY_HOLDING_COST("AMHC", "averagemonthlyholdingcost", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_AVERAGEMONTHLYHOLDINGCO, true),
	ENVISAGED_RETURN_SINCE("ERS", "envisagedreturnsince", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ENVISAGEDRETURNSINCE, true),
	ENVISAGED_RETURN_UNTIL("ERU", "envisagedreturnuntil", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ENVISAGEDRETURNUNTIL, true),
	MAXIMAL_MILEAGE("MM", "maximalmileage", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_MAXIMALMILEAGE, true),
	MINIMAL_RETENTION_IN_MONTHS("MRIM", "minimalretentioninmonths", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_MINIMALRETENTIONINMONTHS, true),
	IS_LATE_PAYMENT_PENALTY("ILPP", "islatepaymentpenalty", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISLATEPAYMENTPENALTY, false),
	IS_PAYMENT_TERMS("IPT", "ispaymentterms", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISPAYMENTTERMS, false),
	MARKET_TYPE("MT", "markettype", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_MARKETTYPE, false),
	IS_DELIVERED_FROM_INVENTORY("IDFI", "isdeliveredfrominventory", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISDELIVEREDFROMINVENTORY, false),
	IS_DECREASE_OF_CARS("IDOC", "isdecreaseofcars", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_ISDECREASEOFCARS, false),
	TOTAL_CUSTOMER_INVENTORY("TCI", "totalcustomerinventory", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_TOTALCUSTOMERINVENTORY, true),
	SHARE_PER_BRAND_IN_PERCENTAGE("SPBIP", "shareperbrandinpercenatge", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_SHAREPERBRANDINPERCENAT, true),
	COMMENT("COM", "comment", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_COMMENT, false),
	DOCUMENT_LIST("DOCL", "documentlist", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_DOCUMENTLIST, true);

	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean isFieldNullable;

	BCnFinancialApprovalFieldType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aIsFieldNullable) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isFieldNullable = aIsFieldNullable;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return is field nullable
	 */
	public boolean isFieldNullable() {
		return isFieldNullable;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalFieldType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalFieldType.values(), aItemCode);
	}
}