package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalPropertyType}
 * </p>
 * <p>
 * Description: Financial approval property type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.03.2023 9:53
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalPropertyType implements BCiPersistentItem<String> {

	OPPORTUNITY_ID("Opportunity ID", "Opportunity ID", "Opportunity ID"),
	OPPORTUNITY_NAME("Opportunity Name", "Opportunity Name", "Opportunity Name"),
	VAT_NUMBER("VAT Number", "VAT Number", "VAT Number"),
	APPROVAL_STEP("Approval Step", "Approval Step", "Approval Step"),
	CLOSE_DATE("Close Date", "Close Date", "Close Date"),
	MARKET("Market", "Market", "Market"),
	MODEL("Model", "Model", "Model"),
	REFERENCE("Référence", "Référence", "Reference"),
	COMPANY("Societe", "Societe", "Company"),
	APPLICANT_ENTITY("Demandeur Entite", "Demandeur Entite", "Requester"),
	APPLICANT_OFFICE_PHONE("Demandeur Office Phone", "Demandeur Office Phone", "Telephone No."),
	APPLICANT_SITE("Demandeur Site", "Demandeur Site", "Site"),
	VAD_SERVICE_CONTRACT("VAD \"Contrats de service\"", "VAD \"Contrats de service\"", "Trade associated with \"Service contracts\""),
	FINANCING_BY_BPF("Financement par BPF", "Financement par BPF", "Financing by BPF"),
	ISSUE_DATE("Date d émission", "Date d'émission", "Creation date"),
	ADDITIONAL_VOLUME("Volume additionel", "Volume additionel", "Additional volume"),
	ARRIVAL_DATE("Date d arrivee", "Date d arrivee", "Arrival date"),
	INTERNSHIP("Stage", "Stage", "Step"),
	GROSS_RESULT("Resultat Brut", "Resultat Brut", "Gross profit"),
	CUSTOMER_NAME("Original Client name", "Original Client name", "Original Client name");

	private final String itemCode;
	private final String text;
	private final String propertyName;

	BCnFinancialApprovalPropertyType(String aItemCode, String aText, String aPropertyName) {
		itemCode = aItemCode;
		text = aText;
		propertyName = aPropertyName;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	 * @return the propertyName
	 */
	public String getPropertyName() {
		return propertyName;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalPropertyType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalPropertyType.values(), aItemCode);
	}
}
