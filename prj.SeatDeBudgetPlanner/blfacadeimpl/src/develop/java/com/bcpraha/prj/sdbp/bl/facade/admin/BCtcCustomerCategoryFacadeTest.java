package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.admin.customer.BCiCustomerCategoryStructureTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.customer.BCsCustomerCategoryFacadeTestParameterProvider;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdChangedCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdNewCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdNewCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiNewCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;

/**
 * <p>
 * Title: {@link BCtcCustomerCategoryFacadeTest}
 * </p>
 * <p>
 * Description: Customer category facade test class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 3:21 PM
 */
public class BCtcCustomerCategoryFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerCategoryFacade customerCategoryFacade;

	private final BCiCustomerCategoryStructureTestParameter customerCategoryStructureTestParameter;

	/**
	 * Constructs {@link BCtcCustomerCategoryFacadeTest}
	 *
	 * @param aCustomerCategoryStructureTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerCategoryFacadeTestParameterProvider.class)
	public BCtcCustomerCategoryFacadeTest(BCiCustomerCategoryStructureTestParameter aCustomerCategoryStructureTestParameter) {
		super();
		customerCategoryStructureTestParameter = aCustomerCategoryStructureTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerCategoryStructureTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerCategoryFacade#getCustomerCategoryStructureBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerCategoryStructureBrowseView() {

		testBrowseViewMethod(
				customerCategoryFacade::getCustomerCategoryStructureBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_ID,
				customerCategoryStructureTestParameter.getExpectedCustomerCategoryStructureItemCount(),
				customerCategoryStructureTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCustomerCategoryFacade#getCustomerCategoryStructureBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerCategoryStructureBrowseExport() {

		testBrowseExportMethod(
				customerCategoryFacade::getCustomerCategoryStructureBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.class,
				customerCategoryStructureTestParameter.getExpectedExceptions()
		);

	}

	/**
	 * Tests {@link BCiCustomerCategoryFacade#getCustomerCategoryStructureDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerCategoryStructureDetail() {

		BCiMethodCallResult<BCiCustomerCategoryStructureDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getCustomerCategoryStructureDetail(customerCategoryStructureTestParameter.getCustomerCategoryStructureId()),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetail = methodCallResult.getResult();
		Assert.assertNotNull(customerCategoryStructureDetail);

		//check whether isLeaf property is set correctly
		testIsLeafSetCorrectlyInStructure(customerCategoryStructureDetail);
	}

	/**
	 * Tests {@link BCiCustomerCategoryFacade#getCustomerCategoryStructureDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetCustomerCategoryStructureDetailForNew() {

		Class<?> expectedPermission;

		if (customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId() == null) {
			expectedPermission = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCreationException();
		}
		else {
			expectedPermission = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCustomerCategoryStructureCopyingException();
		}

		BCiMethodCallResult<BCiCustomerCategoryStructureDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getCustomerCategoryStructureDetailForNew(customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId()),
				expectedPermission);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetail = methodCallResult.getResult();
		Assert.assertNotNull(customerCategoryStructureDetail);

		//check whether isLeaf property is set correctly
		testIsLeafSetCorrectlyInStructure(customerCategoryStructureDetail);
	}

	private void testIsLeafSetCorrectlyInStructure(BCiCustomerCategoryStructureDetailOTO aCustomerCategoryStructureDetail) {
		List<BCiCustomerCategoryStructureMemberItemOTO> root = aCustomerCategoryStructureDetail.getCustomerCategoryStructureMemberList();

		Queue<BCiCustomerCategoryStructureMemberItemOTO> queue = new ArrayDeque<>(root);

		while (!queue.isEmpty()) {
			BCiCustomerCategoryStructureMemberItemOTO currentNode = queue.poll();

			List<BCiCustomerCategoryStructureMemberItemOTO> currentNodeChildren = currentNode.getChildren();
			Assert.assertEquals(currentNodeChildren.isEmpty(), (boolean) currentNode.getLeaf());

			queue.addAll(currentNodeChildren);
		}

	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#getCustomerCategoryStructureMemberDetail(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetCustomerCategoryStructureMemberDetail() {

		BCcDataId transactionId;
		if (customerCategoryStructureTestParameter.createTransaction()) {
			transactionId = startCustomerCategoryStructureMemberTransaction(customerCategoryStructureTestParameter.getCustomerCategoryStructureId());
			if (transactionId == null) {
				return;
			}
		}
		else {
			transactionId = null;
		}

		BCiMethodCallResult<BCiCustomerCategoryStructureMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getCustomerCategoryStructureMemberDetail(
						customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
						customerCategoryStructureTestParameter.getCustomerCategoryId(),
						transactionId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCategoryStructureMemberDetailOTO result = methodCallResult.getResult();
		Assert.assertNotNull(result);

		if (customerCategoryStructureTestParameter.createTransaction()) {
			rollbackCustomerCategoryStructureMemberTransaction(
					customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
					transactionId);
		}
	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#getCustomerCategoryStructureMemberDetailForNew(BCcDataId, BCcDataId, boolean, BCcDataId)}
	 */
	@Test
	public void testGetCustomerCategoryStructureMemberDetailForNew() {

		BCcDataId transactionId = startCustomerCategoryStructureMemberTransaction(customerCategoryStructureTestParameter.getCustomerCategoryStructureId());
		Assert.assertNotNull(transactionId);

		BCiMethodCallResult<BCiCustomerCategoryStructureMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getCustomerCategoryStructureMemberDetailForNew(
						customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
						customerCategoryStructureTestParameter.getParentCustomerCategoryId(),
						customerCategoryStructureTestParameter.isCustomerCategoryChannel(),
						transactionId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCategoryStructureMemberDetailOTO result = methodCallResult.getResult();
		Assert.assertNotNull(result);

		rollbackCustomerCategoryStructureMemberTransaction(
				customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
				transactionId);
	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#createCustomerCategoryStructure(BCiNewCustomerCategoryStructureITO)}
	 */
	@Test
	public void testCustomerCategoryStructureLeaveMember() {

		if (!customerCategoryStructureTestParameter.createNewCustomerCategoryStructureMember()) {
			return;
		}

		//Customer Category Structure Member processing
		BiConsumer<BCcDataId, BCcDataId> customerCategoryStructureMemberProcessorFunction = (aCustomerCategoryStructureMemberId, aTransactionId) -> {
		};

		assertCustomerCategoryStructureWorkflow(
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructure(),
				customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId(),
				customerCategoryStructureTestParameter.getCustomerCategoryIdForCustomerCategoryStructureMemberTest(),
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructureMember(),
				customerCategoryStructureMemberProcessorFunction,
				null,
				customerCategoryStructureTestParameter.getCustomerCategoryStructureState()
		);
	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#createCustomerCategoryStructure(BCiNewCustomerCategoryStructureITO)}
	 */
	@Test
	public void testCustomerCategoryStructureModifyMember() {

		Class<?> customerCategoryStructureMemberProcessorFunctionExpectedException;
		boolean createNewCustomerCategoryStructure = customerCategoryStructureTestParameter.createNewCustomerCategoryStructure();

		//Customer Category Structure Member processing
		BiConsumer<BCcDataId, BCcDataId> customerCategoryStructureMemberProcessorFunction = (aCustomerCategoryStructureMemberId, aTransactionId) -> {

			BCiCustomerCategoryStructureMemberDetailOTO customerCategoryStructureMemberDetailOTO = customerCategoryFacade.getCustomerCategoryStructureMemberDetail(
					createNewCustomerCategoryStructure
							? null
							: customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId(),
					aCustomerCategoryStructureMemberId,
					aTransactionId);

			BCcgdChangedCustomerCategoryStructureMemberITO customerCategoryStructureMemberITO = new BCcgdChangedCustomerCategoryStructureMemberITO();
			/* HPTASK simon.kohout 11.10.2023 9:26 maybe we can have the member detail as parameter, so we can reuse existing values? */
			customerCategoryStructureMemberITO.setCustomerCategoryId(aCustomerCategoryStructureMemberId);
			customerCategoryStructureMemberITO.setCustomerCategoryCode(customerCategoryStructureMemberDetailOTO.getCustomerCategoryCode());
			customerCategoryStructureMemberITO.setCustomerCategoryName(customerCategoryStructureTestParameter.getCustomerCategoryName());
			customerCategoryStructureMemberITO.setTransactionId(aTransactionId);
			customerCategoryStructureMemberITO.setCustomerCategoryStructureId(createNewCustomerCategoryStructure
					? null
					: customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId());

			customerCategoryStructureMemberITO.setCustomerCategoryKpiId(null);
			customerCategoryStructureMemberITO.setParentCustomerCategoryId(null);
			customerCategoryStructureMemberITO.setCustomerClusterId(null);

			customerCategoryStructureMemberITO.setIncentiveType(customerCategoryStructureMemberDetailOTO.getIncentiveType());
			customerCategoryStructureMemberITO.setActive(true);
			customerCategoryStructureMemberITO.setDemoCarCustomerCategory(false);
			customerCategoryStructureMemberITO.setDescription("");

			customerCategoryFacade.modifyCustomerCategoryStructureMember(customerCategoryStructureMemberITO);
		};
		customerCategoryStructureMemberProcessorFunctionExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberModificationException();

		assertCustomerCategoryStructureWorkflow(
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructure(),
				customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId(),
				customerCategoryStructureTestParameter.getCustomerCategoryIdForCustomerCategoryStructureMemberTest(),
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructureMember(),
				customerCategoryStructureMemberProcessorFunction,
				customerCategoryStructureMemberProcessorFunctionExpectedException,
				customerCategoryStructureTestParameter.getCustomerCategoryStructureState()
		);
	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#modifyCustomerCategoryStructure(BCiChangedCustomerCategoryStructureITO)}
	 */
	@Test
	public void testCustomerCategoryStructureDeleteMember() {

		Class<?> customerCategoryStructureMemberProcessorFunctionExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberDeletionException();

		//Process Customer Category Structure Member
		BiConsumer<BCcDataId, BCcDataId> customerCategoryStructureMemberProcessorFunction = (aCustomerCategoryStructureMemberId, aTransactionId) ->
				customerCategoryFacade.deleteCustomerCategoryStructureMember(
						customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberId,
						aTransactionId);

		assertCustomerCategoryStructureWorkflow(
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructure(),
				customerCategoryStructureTestParameter.getDetailForNewCustomerCategoryStructureId(),
				customerCategoryStructureTestParameter.getCustomerCategoryIdForCustomerCategoryStructureMemberTest(),
				customerCategoryStructureTestParameter.createNewCustomerCategoryStructureMember(),
				customerCategoryStructureMemberProcessorFunction,
				customerCategoryStructureMemberProcessorFunctionExpectedException,
				customerCategoryStructureTestParameter.getCustomerCategoryStructureState()
		);

	}

	/**
	 * Tests{@link BCcCustomerCategoryFacade#getAvailableParentCustomerCategoryList(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableParentCustomerCategoryList() {

		BCcDataId transactionId = startCustomerCategoryStructureMemberTransaction(customerCategoryStructureTestParameter.getCustomerCategoryStructureId());
		Assert.assertNotNull(transactionId);

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getAvailableParentCustomerCategoryList(
						customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
						customerCategoryStructureTestParameter.getCustomerCategoryId(),
						transactionId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedAvailableParentCustomerCategoryListException());

		if (result.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(result.getResult());
		Assert.assertEquals(
				result.getResult().size(),
				customerCategoryStructureTestParameter.getExpectedAvailableParentCustomerCategoryItemCount());

		rollbackCustomerCategoryStructureMemberTransaction(
				customerCategoryStructureTestParameter.getCustomerCategoryStructureId(),
				transactionId);
	}

	/**
	 * Tests {@link BCcCustomerCategoryFacade#orderCustomerCategoryStructureMembers(BCcDataId, BCcDataId, List, BCcDataId)}
	 */
	@Test
	public void testOrderCustomerCategoryStructureMembers() {

		BCcDataId usedCustomerCategoryStructureId = customerCategoryStructureTestParameter.getCustomerCategoryStructureId();
		BCcDataId usedParentCustomerCategoryId = customerCategoryStructureTestParameter.getParentCustomerCategoryId();
		BCcDataId transactionId = startCustomerCategoryStructureMemberTransaction(usedCustomerCategoryStructureId);
		List<BCcDataId> itemIdList = customerCategoryStructureTestParameter.getCustomerCategoryChildListForOrderTest();

		//order
		BCiMethodCallResult<BCiCustomerCategoryStructureMemberModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.orderCustomerCategoryStructureMembers(
						usedCustomerCategoryStructureId,
						usedParentCustomerCategoryId,
						itemIdList,
						transactionId
				),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedOrderCustomerCategoryStructureMembersException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());

		testTreeSortOrder(
				usedCustomerCategoryStructureId,
				usedParentCustomerCategoryId,
				itemIdList,
				methodCallResult.getResult().getCustomerCategoryStructureMemberList());

		//commit
		BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetail = customerCategoryFacade.getCustomerCategoryStructureDetail(
				usedCustomerCategoryStructureId);
		Long changeTimeStamp = customerCategoryStructureDetail.getChangeTimestamp();

		BCcgdChangedCustomerCategoryStructureITO customerCategoryStructureITO = new BCcgdChangedCustomerCategoryStructureITO();
		customerCategoryStructureITO.setChangeTimestamp(changeTimeStamp);
		customerCategoryStructureITO.setCustomerCategoryStructureId(usedCustomerCategoryStructureId);
		customerCategoryStructureITO.setCustomerStructureState(customerCategoryStructureTestParameter.getCustomerCategoryStructureState());
		customerCategoryStructureITO.setTransactionId(transactionId);

		BCiMethodCallResult<Void> commitResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.modifyCustomerCategoryStructure(customerCategoryStructureITO),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (commitResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiCustomerCategoryStructureDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.getCustomerCategoryStructureDetail(usedCustomerCategoryStructureId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedViewDetailException()
		);

		if (detailResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(detailResult.getResult());

		testTreeSortOrder(
				usedCustomerCategoryStructureId,
				usedParentCustomerCategoryId,
				itemIdList,
				detailResult.getResult().getCustomerCategoryStructureMemberList());

	}

	private void testTreeSortOrder(
			BCcDataId aUsedCustomerCategoryStructureId,
			BCcDataId aUsedParentCustomerCategoryId,
			List<BCcDataId> aItemIdList,
			List<BCiCustomerCategoryStructureMemberItemOTO> aMemberList) {

		/* Check root node */
		Assert.assertEquals(aMemberList.size(), 1);
		BCiCustomerCategoryStructureMemberItemOTO rootItem = aMemberList.get(0);

		Assert.assertNull(rootItem.getCustomerCategoryId());
		List<BCiCustomerCategoryStructureMemberItemOTO> memberList = rootItem.getChildren();
		//get modified tree level
		List<BCiCustomerCategoryStructureMemberItemOTO> resultParentCustomerCategoryChildren = null;
		// parent Customer Category == some tree node
		if (aUsedParentCustomerCategoryId != null) {

			if (aItemIdList.size() == 0) {
				Assert.assertEquals(memberList.size(), 0);
				return;
			}
			else {
				Assert.assertNotEquals(memberList.size(), 0, "Got empty Tree from order method.");
			}

			Deque<BCiCustomerCategoryStructureMemberItemOTO> queue = new ArrayDeque<>(memberList);
			while (!queue.isEmpty()) {
				BCiCustomerCategoryStructureMemberItemOTO element = queue.poll();
				queue.addAll(element.getChildren());

				if (BCsObjectUtils.objectsEqual(element.getCustomerCategoryId(), aUsedParentCustomerCategoryId)) {
					resultParentCustomerCategoryChildren = element.getChildren();
					break;
				}
			}
			// parent Customer Category == root
		}
		else {
			resultParentCustomerCategoryChildren = memberList;
		}

		Assert.assertNotNull(resultParentCustomerCategoryChildren);

		List<BCcDataId> resultItemIdList = resultParentCustomerCategoryChildren.stream().map(BCiCustomerCategoryStructureMemberItemOTO::getCustomerCategoryId).collect(
				Collectors.toList());

		Assert.assertEquals(
				resultItemIdList,
				aItemIdList,
				"parent: " + (aUsedParentCustomerCategoryId == null ? "root" : convertIdToValue(List.of(aUsedCustomerCategoryStructureId)))
						+ ", expected ids: " + convertIdToValue(aItemIdList) + ", actual ids: " + convertIdToValue(resultItemIdList));
	}

	private List<String> convertIdToValue(List<BCcDataId> aIdList) {
		List<String> result = aIdList.stream().map(
				(aItem) -> {
					if (aItem == null) {
						return "root";
					}
					String[] tmp = aItem.getValue().split(":");
					return tmp[tmp.length - 1];
				}
		).collect(Collectors.toList());
		return result;
	}

	/**
	 * @param aCreateNewCustomerCategoryStructure Customer Category Structure providing
	 * @param aCustomerCategoryStructureId customer category strucutre id
	 * @param aCustomerCategoryId Customer Category Structure Member providing
	 * @param aCreateNewCustomerCategoryStructureMember true = create new Customer Category Structure Member
	 * @param aCustomerCategoryStructureMemberProcessorFunction Customer Category Structure Member processing
	 * @param aCustomerCategoryStructureMemberProcessorFunctionExpectedException exception
	 * @param aCustomerCategoryStructureState Customer Category Structure committing
	 */
	private void assertCustomerCategoryStructureWorkflow(
			boolean aCreateNewCustomerCategoryStructure,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			boolean aCreateNewCustomerCategoryStructureMember,
			BiConsumer<BCcDataId, BCcDataId> aCustomerCategoryStructureMemberProcessorFunction,
			Class<?> aCustomerCategoryStructureMemberProcessorFunctionExpectedException,
			BCnCustomerCategoryStructureState aCustomerCategoryStructureState

	) {

		Function<BCcDataId, BCcDataId> customerCategoryStructureProvider;
		Class<?> customerCategoryStructureProviderExpectedException;
		//Provide Customer Category Structure
		if (aCreateNewCustomerCategoryStructure) {
			customerCategoryStructureProvider = (aCustomerCategoryStructureIdParameter) -> {
				BCiCustomerCategoryStructureDetailOTO result = customerCategoryFacade.getCustomerCategoryStructureDetailForNew(
						aCustomerCategoryStructureIdParameter);
				return result.getTransactionId();
			};
			if (aCustomerCategoryStructureId == null) {
				customerCategoryStructureProviderExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCreationException();
			}
			else {
				customerCategoryStructureProviderExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCustomerCategoryStructureCopyingException();
			}
		}
		else {
			customerCategoryStructureProvider = (aCustomerCategoryStructureIdParameter) -> {
				BCiStartTransactionResultOTO result = customerCategoryFacade.startCustomerCategoryStructureTransaction(
						aCustomerCategoryStructureIdParameter);
				return result.getTransactionId();
			};
			customerCategoryStructureProviderExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedModificationException();
		}

		//Provide Customer Category Structure Member
		Function<BCcDataId, BCcDataId> customerCategoryStructureMemberProvider;
		Class<?> customerCategoryStructureMemberProviderExpectedException;
		if (aCreateNewCustomerCategoryStructureMember) {
			//create Customer Category Structure Member
			customerCategoryStructureMemberProvider = (aTransactionId) -> {

				BCiCustomerCategoryStructureMemberDetailOTO customerCategoryStructureMemberDetail = customerCategoryFacade.getCustomerCategoryStructureMemberDetailForNew(
						aCreateNewCustomerCategoryStructure ? null : aCustomerCategoryStructureId,
						null,
						customerCategoryStructureTestParameter.isCustomerCategoryStructureMemberChannel(),
						aTransactionId);

				BCcgdNewCustomerCategoryStructureMemberITO customerCategoryStructureMemberITO = new BCcgdNewCustomerCategoryStructureMemberITO();
				customerCategoryStructureMemberITO.setCustomerCategoryCode(customerCategoryStructureTestParameter.getCustomerCategoryCode());
				customerCategoryStructureMemberITO.setCustomerCategoryName(customerCategoryStructureTestParameter.getCustomerCategoryName());

				customerCategoryStructureMemberITO.setChannel(customerCategoryStructureTestParameter.isCustomerCategoryStructureMemberChannel());

				customerCategoryStructureMemberITO.setTransactionId(aTransactionId);
				customerCategoryStructureMemberITO.setCustomerCategoryStructureId(aCreateNewCustomerCategoryStructure
						? null
						: aCustomerCategoryStructureId);

				customerCategoryStructureMemberITO.setCustomerCategoryKpiId(null);
				customerCategoryStructureMemberITO.setParentCustomerCategoryId(null);
				customerCategoryStructureMemberITO.setCustomerClusterId(null);

				customerCategoryStructureMemberITO.setDemoCarCustomerCategory(false);
				customerCategoryStructureMemberITO.setIncentiveType(customerCategoryStructureMemberDetail.getIncentiveType());
				customerCategoryStructureMemberITO.setActive(true);
				customerCategoryStructureMemberITO.setDescription("");

				BCiCustomerCategoryStructureMemberModificationResultOTO result = customerCategoryFacade.createCustomerCategoryStructureMember(
						customerCategoryStructureMemberITO);
				return result.getCustomerCategoryId();
			};

			customerCategoryStructureMemberProviderExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberCreationException();
		}
		else {
			customerCategoryStructureMemberProvider = (aTransactionId) -> {
				BCiCustomerCategoryStructureMemberDetailOTO result = customerCategoryFacade.getCustomerCategoryStructureMemberDetail(
						aCustomerCategoryStructureId,
						aCustomerCategoryId,
						aTransactionId);
				return result.getCustomerCategoryId();
			};

			customerCategoryStructureMemberProviderExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberModificationException();
		}

		Consumer<BCcDataId> customerCategoryStructureCommit;
		Class<?> customerCategoryStructureCommitExpectedException;
		//Commit Customer Category Structure
		if (aCreateNewCustomerCategoryStructure) {
			customerCategoryStructureCommit = (aTransactionId) -> {
				BCcgdNewCustomerCategoryStructureITO customerCategoryStructureITO = new BCcgdNewCustomerCategoryStructureITO();
				customerCategoryStructureITO.setCustomerStructureState(aCustomerCategoryStructureState);
				customerCategoryStructureITO.setSourceCustomerCategoryStructureId(aCustomerCategoryStructureId);
				customerCategoryStructureITO.setTransactionId(aTransactionId);

				customerCategoryFacade.createCustomerCategoryStructure(customerCategoryStructureITO);
			};
			if (aCustomerCategoryStructureId == null) {
				customerCategoryStructureCommitExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCreationException();
			}
			else {
				customerCategoryStructureCommitExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedCustomerCategoryStructureCopyingException();
			}
		}
		else {
			customerCategoryStructureCommit = (aTransactionId) -> {

				BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetail = customerCategoryFacade.getCustomerCategoryStructureDetail(
						aCustomerCategoryStructureId);
				Long changeTimeStamp = customerCategoryStructureDetail.getChangeTimestamp();

				BCcgdChangedCustomerCategoryStructureITO customerCategoryStructureITO = new BCcgdChangedCustomerCategoryStructureITO();
				customerCategoryStructureITO.setChangeTimestamp(changeTimeStamp);
				customerCategoryStructureITO.setCustomerCategoryStructureId(aCustomerCategoryStructureId);
				customerCategoryStructureITO.setCustomerStructureState(aCustomerCategoryStructureState);
				customerCategoryStructureITO.setTransactionId(aTransactionId);

				customerCategoryFacade.modifyCustomerCategoryStructure(customerCategoryStructureITO);
			};

			customerCategoryStructureCommitExpectedException = customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedModificationException();
		}

		assertCustomerCategoryStructureNewMethodMethod(
				aCustomerCategoryStructureId,
				customerCategoryStructureProvider,
				customerCategoryStructureMemberProvider,
				aCustomerCategoryStructureMemberProcessorFunction,
				customerCategoryStructureCommit,
				customerCategoryStructureProviderExpectedException,
				customerCategoryStructureMemberProviderExpectedException,
				aCustomerCategoryStructureMemberProcessorFunctionExpectedException,
				customerCategoryStructureCommitExpectedException);

	}

	/**
	 * @param aSourceCustomerCategoryStructureId source customer category structure id
	 * @param aCustomerCategoryStructureProvider provides transaction for modification / creation of customer category structure:
	 * @param aCustomerCategoryStructureMemberProvider provides new customer category structure member for modification / creation:
	 * @param aCustomerCategoryStructureMemberProcessorFunction processes provided customer category structure member (modify / delete):
	 * @param aCustomerCategoryStructureCommit commits customer category structure (creates or modifies):
	 * @param aCustomerCategoryStructureProviderExpectedException exception provider
	 * @param aNewCustomerCategoryStructureMemberProviderExpectedException exception provider
	 * @param aCustomerCategoryStructureMemberProcessorFunctionExpectedException exception provider
	 * @param aCustomerCategoryStructureCommitExpectedException exception provider
	 */
	private void assertCustomerCategoryStructureNewMethodMethod(
			BCcDataId aSourceCustomerCategoryStructureId,
			Function<BCcDataId, BCcDataId> aCustomerCategoryStructureProvider,
			Function<BCcDataId, BCcDataId> aCustomerCategoryStructureMemberProvider,
			BiConsumer<BCcDataId, BCcDataId> aCustomerCategoryStructureMemberProcessorFunction,
			Consumer<BCcDataId> aCustomerCategoryStructureCommit,
			Class<?> aCustomerCategoryStructureProviderExpectedException,
			Class<?> aNewCustomerCategoryStructureMemberProviderExpectedException,
			Class<?> aCustomerCategoryStructureMemberProcessorFunctionExpectedException,
			Class<?> aCustomerCategoryStructureCommitExpectedException
	) {

		BCcDataId transactionId;

		//Provide Customer Category Structure (Trn)
		BCiMethodCallResult<BCcDataId> customerCategoryStructureProviderResult = BCsAssert.assertMethodCall(
				() -> aCustomerCategoryStructureProvider.apply(aSourceCustomerCategoryStructureId),
				aCustomerCategoryStructureProviderExpectedException);

		if (customerCategoryStructureProviderResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(customerCategoryStructureProviderResult.getResult());
		transactionId = customerCategoryStructureProviderResult.getResult();

		//Provide Customer Category Structure Member
		BCiMethodCallResult<BCcDataId> customerCategoryStructureMemberProviderResult = BCsAssert.assertMethodCall(
				() -> aCustomerCategoryStructureMemberProvider.apply(transactionId),
				aNewCustomerCategoryStructureMemberProviderExpectedException);

		if (customerCategoryStructureMemberProviderResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(customerCategoryStructureMemberProviderResult.getResult());

		//Process provided Customer Category Structure Member
		BCiMethodCallResult<Void> processProvidedCustomerCategoryStructureMemberResult = BCsAssert.assertMethodCall(
				() -> aCustomerCategoryStructureMemberProcessorFunction.accept(
						customerCategoryStructureMemberProviderResult.getResult(),
						transactionId),
				aCustomerCategoryStructureMemberProcessorFunctionExpectedException);

		if (processProvidedCustomerCategoryStructureMemberResult.isTestSkipped()) {
			return;
		}

		//Commit
		BCsAssert.assertMethodCall(
				() -> aCustomerCategoryStructureCommit.accept(transactionId),
				aCustomerCategoryStructureCommitExpectedException);

	}

	private BCcDataId startCustomerCategoryStructureMemberTransaction(BCcDataId aCustomerCategoryStructureId) {

		BCiMethodCallResult<BCiStartTransactionResultOTO> startCustomerCategoryStructureMemberTransactionResult = BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.startCustomerCategoryStructureTransaction(aCustomerCategoryStructureId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberModificationException());

		if (startCustomerCategoryStructureMemberTransactionResult.isTestSkipped()) {
			return null;
		}

		BCcDataId transactionId = startCustomerCategoryStructureMemberTransactionResult.getResult().getTransactionId();
		return transactionId;
	}

	private void rollbackCustomerCategoryStructureMemberTransaction(BCcDataId aCustomerCategoryStructureId, BCcDataId aTransactionId) {
		BCsAssert.assertMethodCall(
				() -> customerCategoryFacade.rollbackCustomerCategoryStructureTransaction(
						aCustomerCategoryStructureId,
						aTransactionId),
				customerCategoryStructureTestParameter.getExpectedExceptions().getExpectedMemberModificationException());
	}

}
