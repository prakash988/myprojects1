package com.bcpraha.prj.psafs.dal.dao.finance;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;

/**
 * <p>
 * Title: {@link BCsFinanceDaoUtils}
 * </p>
 * <p>
 * Description: Financial DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.06.2022 13:30
 */
public final class BCsFinanceDaoUtils {

	private static final String COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_PREFIX = "COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID:";
	private static final String FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION_ID_FIELD_NAME = "financialApprovalTypeAuthorizationTransactionId";
	private static final String FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME = "financialApprovalTypeId";
	private static final String DELIMITER = "=";
	private static final String PARTS_DELIMITER = ";";

	/**
	 * Constructs {@link BCsFinanceDaoUtils}
	 */
	private BCsFinanceDaoUtils() {
	}

	/**
	 * Encodes financial approval type authorization id data
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId Identifier of the financial approval type authorization
	 * @param aFinancialApprovalTypeAuthorizationTransactionId financial approval type authorization transaction id
	 * @return encoded financial approval type authorization id data
	 */
	public static BCcDataId encodeFinancialApprovalTypeAuthorizationDataId(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId) {

		if (aFinancialApprovalTypeAuthorizationId != null) {
			return aFinancialApprovalTypeAuthorizationId;
		}

		if (aFinancialApprovalTypeAuthorizationTransactionId == null) {
			throw new IllegalArgumentException("Invalid financial approval type authorization data format!");
		}

		String value;
		if (aFinancialApprovalTypeId == null) {
			value = COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_PREFIX
					+ FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION_ID_FIELD_NAME
					+ DELIMITER
					+ aFinancialApprovalTypeAuthorizationTransactionId.getValue()
					+ PARTS_DELIMITER;

		}
		else {
			value = COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_PREFIX

					+ FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME
					+ DELIMITER
					+ aFinancialApprovalTypeId.getValue()
					+ PARTS_DELIMITER

					+ FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION_ID_FIELD_NAME
					+ DELIMITER
					+ aFinancialApprovalTypeAuthorizationTransactionId.getValue()
					+ PARTS_DELIMITER;
		}

		BCcDataId dataId = new BCcDataId(value);

		return dataId;

	}

	/**
	 * Decodes financial approval type authorization id
	 *
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aFunction fill function
	 * @param <T> parameter
	 * @return decoded financial approval type authorization id
	 */
	public static <T> T decodeFinancialApprovalTypeAuthorizationDataId(
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCiFinancialApprovalTypeAuthorizationDataIdFillerFunction<T> aFunction) {

		if (aFinancialApprovalTypeAuthorizationId == null) {
			return null;
		}

		String encodedValue = aFinancialApprovalTypeAuthorizationId.getValue();
		if (!encodedValue.startsWith(COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_PREFIX)) {
			return aFunction.fill(null, aFinancialApprovalTypeAuthorizationId, null);
		}

		encodedValue = encodedValue.replaceFirst(COMPOSITE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_PREFIX, "");

		String[] parts = encodedValue.split(PARTS_DELIMITER);
		BCcDataId financialApprovalTypeId = null;
		BCcDataId financialApprovalTypeAuthorizationTransactionId = null;
		for (String part : parts) {
			String[] dataValue = part.split(DELIMITER);
			if (dataValue.length != 2) {
				continue;
			}
			String field = dataValue[0];
			String value = dataValue[1];

			if (FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION_ID_FIELD_NAME.equals(field)) {
				financialApprovalTypeAuthorizationTransactionId = new BCcEntityDependentDataId(new BCcDataId(value));
			}
			else if (FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME.equals(field)) {
				financialApprovalTypeId = new BCcEntityDependentDataId(new BCcDataId(value));
			}
			else {
				throw new IllegalArgumentException("Invalid composite part!" + field);
			}
		}
		if (financialApprovalTypeAuthorizationTransactionId == null) {
			throw new IllegalArgumentException("Invalid  data format!");
		}
		return aFunction.fill(financialApprovalTypeId, null, financialApprovalTypeAuthorizationTransactionId);

	}

	/**
	 * @param <T> parameter
	 */
	@FunctionalInterface
	public interface BCiFinancialApprovalTypeAuthorizationDataIdFillerFunction<T> {

		/**
		 * The fill method
		 *
		 * @param aFinancialApprovalTypeId financial approval type id
		 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
		 * @param aFinancialApprovalTypeAuthorizationTransactionId financial approval type authorization transaction id
		 * @return the data
		 */
		T fill(
				BCcDataId aFinancialApprovalTypeId,
				BCcDataId aFinancialApprovalTypeAuthorizationId,
				BCcDataId aFinancialApprovalTypeAuthorizationTransactionId);
	}

}
