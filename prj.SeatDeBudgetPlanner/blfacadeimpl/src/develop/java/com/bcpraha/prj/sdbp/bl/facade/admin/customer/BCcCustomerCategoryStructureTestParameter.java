package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureTestParameter}
 * </p>
 * <p>
 * Description: Customer category structure test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 3:15 PM
 */
public class BCcCustomerCategoryStructureTestParameter extends BCcCommonTestParameter implements BCiCustomerCategoryStructureTestParameter {

	private final BCcDataId customerCategoryStructureId;
	private final BCcDataId customerCategoryId;
	private final BCcDataId parentCustomerCategoryId;
	private final BCcDataId detailForNewCustomerCategoryStructureId;
	private final boolean isCustomerCategoryChannel;
	private final boolean createTransaction;
	private final Integer expectedCustomerCategoryStructureItemCount;
	private final Integer expectedAvailableParentCustomerCategoryItemCount;
	private final Integer expectedAvailableCustomerCategoryItemCount;
	private final BCcDataId customerCategoryIdForCustomerCategoryStructureMemberTest;
	private final boolean createNewCustomerCategoryStructure;
	private final boolean createNewCustomerCategoryStructureMember;
	private final boolean isCustomerCategoryStructureMemberChannel;
	private final String customerCategoryCode;
	private final String customerCategoryName;
	private final BCnCustomerCategoryStructureState customerCategoryStructureState;
	private final List<BCcDataId> customerCategoryChildList;
	private final BCiCustomerCategoryStructureExpectedExceptions expectedCustomerCategoryStructureExceptions;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @param aCustomerCategoryId customer category identifier
	 * @param aParentCustomerCategoryId parent customer category identifier
	 * @param aDetailForNewCustomerCategoryStructureId customer category structure id for test of method getCCSDetailForNew
	 * @param aIsCustomerCategoryChannel is customer category channel
	 * @param aCreateTransaction whether to create a transaction
	 * @param aExpectedCustomerCategoryStructureItemCount expected customer category structure item count
	 * @param aExpectedAvailableParentCustomerCategoryItemCount expected available parent customer category item count
	 * @param aExpectedAvailableCustomerCategoryItemCount expected available customer category item count
	 * @param aCustomerCategoryIdForCustomerCategoryStructureMemberTest Customer Category Id For Customer Category Structure Member Creation
	 * @param aCreateNewCustomerCategoryStructure create new customer category structure
	 * @param aCreateNewCustomerCategoryStructureMember create new customer category structure member
	 * @param aIsCustomerCategoryStructureMemberChannel is customer category structure member a channel
	 * @param aCustomerCategoryCode customer category code
	 * @param aCustomerCategoryName customer category name
	 * @param aCustomerCategoryStructureState customer category structure state
	 * @param aCustomerCategoryChildList customer category child list
	 * @param aExpectedCustomerCategoryStructureExceptions expected customer category structure exceptions
	 */
	public BCcCustomerCategoryStructureTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aParentCustomerCategoryId,
			BCcDataId aDetailForNewCustomerCategoryStructureId,
			boolean aIsCustomerCategoryChannel,
			boolean aCreateTransaction,
			Integer aExpectedCustomerCategoryStructureItemCount,
			Integer aExpectedAvailableParentCustomerCategoryItemCount,
			Integer aExpectedAvailableCustomerCategoryItemCount,
			BCcDataId aCustomerCategoryIdForCustomerCategoryStructureMemberTest,
			boolean aCreateNewCustomerCategoryStructure,
			boolean aCreateNewCustomerCategoryStructureMember,
			boolean aIsCustomerCategoryStructureMemberChannel,
			String aCustomerCategoryCode,
			String aCustomerCategoryName,
			BCnCustomerCategoryStructureState aCustomerCategoryStructureState,
			List<BCcDataId> aCustomerCategoryChildList,
			BCiCustomerCategoryStructureExpectedExceptions aExpectedCustomerCategoryStructureExceptions) {
		super(aUserTestParameter);
		customerCategoryStructureId = aCustomerCategoryStructureId;
		customerCategoryId = aCustomerCategoryId;
		parentCustomerCategoryId = aParentCustomerCategoryId;
		detailForNewCustomerCategoryStructureId = aDetailForNewCustomerCategoryStructureId;
		isCustomerCategoryChannel = aIsCustomerCategoryChannel;
		createTransaction = aCreateTransaction;
		expectedCustomerCategoryStructureItemCount = aExpectedCustomerCategoryStructureItemCount;
		expectedAvailableParentCustomerCategoryItemCount = aExpectedAvailableParentCustomerCategoryItemCount;
		expectedAvailableCustomerCategoryItemCount = aExpectedAvailableCustomerCategoryItemCount;
		customerCategoryIdForCustomerCategoryStructureMemberTest = aCustomerCategoryIdForCustomerCategoryStructureMemberTest;
		createNewCustomerCategoryStructure = aCreateNewCustomerCategoryStructure;
		createNewCustomerCategoryStructureMember = aCreateNewCustomerCategoryStructureMember;
		isCustomerCategoryStructureMemberChannel = aIsCustomerCategoryStructureMemberChannel;
		customerCategoryCode = aCustomerCategoryCode;
		customerCategoryName = aCustomerCategoryName;
		customerCategoryStructureState = aCustomerCategoryStructureState;
		customerCategoryChildList = aCustomerCategoryChildList;
		expectedCustomerCategoryStructureExceptions = aExpectedCustomerCategoryStructureExceptions;
	}

	@Override
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	@Override
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	@Override
	public BCcDataId getParentCustomerCategoryId() {
		return parentCustomerCategoryId;
	}

	@Override
	public BCcDataId getDetailForNewCustomerCategoryStructureId() {
		return detailForNewCustomerCategoryStructureId;
	}

	@Override
	public boolean isCustomerCategoryChannel() {
		return isCustomerCategoryChannel;
	}

	@Override
	public boolean createTransaction() {
		return createTransaction;
	}

	@Override
	public Integer getExpectedCustomerCategoryStructureItemCount() {
		return expectedCustomerCategoryStructureItemCount;
	}

	@Override
	public Integer getExpectedAvailableParentCustomerCategoryItemCount() {
		return expectedAvailableParentCustomerCategoryItemCount;
	}

	@Override
	public Integer getExpectedAvailableCustomerCategoryItemCount() {
		return expectedAvailableCustomerCategoryItemCount;
	}

	@Override
	public BCcDataId getCustomerCategoryIdForCustomerCategoryStructureMemberTest() {
		return customerCategoryIdForCustomerCategoryStructureMemberTest;
	}

	@Override
	public boolean createNewCustomerCategoryStructure() {
		return createNewCustomerCategoryStructure;
	}

	@Override
	public boolean createNewCustomerCategoryStructureMember() {
		return createNewCustomerCategoryStructureMember;
	}

	@Override
	public boolean isCustomerCategoryStructureMemberChannel() {
		return isCustomerCategoryStructureMemberChannel;
	}

	@Override
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	@Override
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	@Override
	public BCnCustomerCategoryStructureState getCustomerCategoryStructureState() {
		return customerCategoryStructureState;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryChildListForOrderTest() {
		return customerCategoryChildList;
	}

	@Override
	public BCiCustomerCategoryStructureExpectedExceptions getExpectedExceptions() {
		return expectedCustomerCategoryStructureExceptions;
	}
}
