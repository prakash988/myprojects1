package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryTestParameter}
 * </p>
 * <p>
 * Description: Customer subsidiary test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:08 PM
 */
public class BCcCustomerSubsidiaryTestParameter implements BCiCustomerSubsidiaryTestParameter {

	private final BCcDataId customerRelationId;
	private final BCcDataId customerId;
	private final BCcDataId newCustomerSubsidiaryId;
	private final BCcFilterBinaryCondition<?> customerSubsidiaryFilterCondition;
	private final Date validSince;
	private final Date validUntil;
	private final String importCustomerSubsidiaryDataFileName;
	private final Integer expectedCustomerSubsidiaryCount;
	private final BCiCustomerSubsidiaryExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerRelationId customer relation id
	 * @param aCustomerId customer id
	 * @param aNewCustomerSubsidiaryId new customer subsidiary id
	 * @param aCustomerSubsidiaryFilterCondition customer subsidiary
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aImportCustomerSubsidiaryDataFileName import customer subsidiary data file name
	 * @param aExpectedCustomerSubsidiaryCount expected customer subsidiary count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerSubsidiaryTestParameter(
			BCcDataId aCustomerRelationId,
			BCcDataId aCustomerId,
			BCcDataId aNewCustomerSubsidiaryId,
			BCcFilterBinaryCondition<?> aCustomerSubsidiaryFilterCondition,
			Date aValidSince,
			Date aValidUntil,
			String aImportCustomerSubsidiaryDataFileName,
			Integer aExpectedCustomerSubsidiaryCount,
			BCiCustomerSubsidiaryExpectedExceptions aExpectedExceptions) {
		customerRelationId = aCustomerRelationId;
		customerId = aCustomerId;
		newCustomerSubsidiaryId = aNewCustomerSubsidiaryId;
		customerSubsidiaryFilterCondition = aCustomerSubsidiaryFilterCondition;
		validSince = aValidSince;
		validUntil = aValidUntil;
		importCustomerSubsidiaryDataFileName = aImportCustomerSubsidiaryDataFileName;
		expectedCustomerSubsidiaryCount = aExpectedCustomerSubsidiaryCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerRelationId() {
		return customerRelationId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getNewCustomerSubsidiaryId() {
		return newCustomerSubsidiaryId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerSubsidiaryFilterCondition() {
		return customerSubsidiaryFilterCondition;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public String getImportCustomerSubsidiaryDataFileName() {
		return importCustomerSubsidiaryDataFileName;
	}

	@Override
	public Integer getExpectedCustomerSubsidiaryCount() {
		return expectedCustomerSubsidiaryCount;
	}

	@Override
	public BCiCustomerSubsidiaryExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
