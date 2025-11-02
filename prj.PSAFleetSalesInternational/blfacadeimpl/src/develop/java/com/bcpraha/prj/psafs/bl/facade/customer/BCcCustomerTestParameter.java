package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;

/**
 * <p>
 * Title: {@link BCcCustomerTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 18:47:59
 */
public class BCcCustomerTestParameter implements BCiCustomerTestParameter {

	private final BCcDataId customerId;
	private final BCcDataId leaserId;
	private final BCcDataId leaserPersonId;
	private final Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap;
	private final Map<String, Integer> estimatedCarCountMap;
	private final BCiAbstractFilterNode customerFilterCondition;
	private final boolean isExternalCustomerIdentificationListModified;
	private final Integer expectedCustomerCount;
	private final String importCustomerSubsidiaryGlobalDataFileName;
	private final List<String> customerDvlaCodeList;
	private final BCiCustomerExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerTestParameter}
	 *
	 * @param aCustomerId customer id
	 * @param aLeaserId leaser id
	 * @param aLeaserPersonId leaser person id
	 * @param aCarSegmentIdCarCountMap car segment id car count map
	 * @param aEstimatedCarCountMap estimated car count map
	 * @param aCustomerFilterCondition filtering condition for customer browse list
	 * @param aIsExternalCustomerIdentificationListModified aIsExternalCustomerIdentificationListModified
	 * @param aExpectedCustomerCount Expected number of found dealers
	 * @param aImportCustomerSubsidiaryGlobalDataFileName import customer subsidiary file name
	 * @param aCustomerDvlaCodeList list of customer DVLA codes
	 * @param aCustomerExpectedExceptions expected exceptions
	 */
	public BCcCustomerTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aLeaserId,
			BCcDataId aLeaserPersonId,
			Map<BCcDataId, Map<String, Integer>> aCarSegmentIdCarCountMap,
			Map<String, Integer> aEstimatedCarCountMap,
			BCiAbstractFilterNode aCustomerFilterCondition,
			boolean aIsExternalCustomerIdentificationListModified,
			Integer aExpectedCustomerCount,
			String aImportCustomerSubsidiaryGlobalDataFileName,
			List<String> aCustomerDvlaCodeList,
			BCiCustomerExpectedExceptions aCustomerExpectedExceptions) {

		super();
		this.customerId = aCustomerId;
		this.leaserId = aLeaserId;
		this.leaserPersonId = aLeaserPersonId;
		this.carSegmentIdCarCountMap = aCarSegmentIdCarCountMap;
		this.estimatedCarCountMap = aEstimatedCarCountMap;
		this.customerFilterCondition = aCustomerFilterCondition;
		isExternalCustomerIdentificationListModified = aIsExternalCustomerIdentificationListModified;
		this.expectedCustomerCount = aExpectedCustomerCount;
		this.importCustomerSubsidiaryGlobalDataFileName = aImportCustomerSubsidiaryGlobalDataFileName;
		this.customerDvlaCodeList = aCustomerDvlaCodeList;
		this.expectedExceptions = aCustomerExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return this.customerId;
	}

	@Override
	public BCcDataId getLeaserId() {
		return leaserId;
	}

	@Override
	public BCcDataId getLeaserPersonId() {
		return leaserPersonId;
	}

	@Override
	public Map<BCcDataId, Map<String, Integer>> getCarSegmentIdCarCountMap() {
		return carSegmentIdCarCountMap;
	}

	@Override
	public Map<String, Integer> getEstimatedCarCountMap() {
		return estimatedCarCountMap;
	}

	@Override
	public BCiAbstractFilterNode getCustomerFilterCondition() {
		return this.customerFilterCondition;
	}

	@Override
	public boolean isExternalCustomerIdentificationListModified() {
		return isExternalCustomerIdentificationListModified;
	}

	@Override
	public Integer getExpectedCustomerCount() {
		return this.expectedCustomerCount;
	}

	@Override
	public String getImportCustomerSubsidiaryGlobalDataFileName() {
		return importCustomerSubsidiaryGlobalDataFileName;
	}

	@Override
	public List<String> getCustomerDvlaCodeList() {
		return customerDvlaCodeList;
	}

	@Override
	public BCiCustomerExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
