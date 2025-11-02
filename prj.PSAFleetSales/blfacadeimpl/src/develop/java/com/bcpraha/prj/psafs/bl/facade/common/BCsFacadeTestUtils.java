package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCsFacadeTestUtils}
 * </p>
 * <p>
 * Description: Facade test utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 8.2.2013 11:16:26
 */
public final class BCsFacadeTestUtils {

	/**
	 * Constructs {@link BCsFacadeTestUtils}
	 */
	private BCsFacadeTestUtils() {
		super();
	}

	/**
	 * Creates user identifier
	 *
	 * @param aUserIdValue Value of the identifier
	 * @return user identifier
	 */
	public static BCcDataId createUserId(Long aUserIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(aUserIdValue, BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * Creates "news" identifier
	 *
	 * @param aNewsIdValue Value of the identifier
	 * @return news identifier
	 */
	public static BCcDataId createNewsId(Long aNewsIdValue) {
		BCcDataId newsId = new BCcEntityDependentDataId(aNewsIdValue, BCcgMetadata.DSY_NEWS_ENTITY.NEWS_ID_ROOT_PRIMARY_KEY);
		return newsId;
	}

	/**
	 * Creates dealer identifier
	 *
	 * @param aDealerIdValue Value of the identifier
	 * @return dealer identifier
	 */
	public static BCcDataId createDealerId(Long aDealerIdValue) {
		BCcDataId dealerId = new BCcEntityDependentDataId(aDealerIdValue, BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY);
		return dealerId;
	}

	/**
	 * Creates dealer person identifier
	 *
	 * @param aDealerPersonIdValue Value of the identifier
	 * @return dealer person identifier
	 */
	public static BCcDataId createDealerPersonId(Long aDealerPersonIdValue) {
		BCcDataId dealerPersonId = new BCcEntityDependentDataId(
				aDealerPersonIdValue,
				BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_ROOT_PRIMARY_KEY);
		return dealerPersonId;
	}

	/**
	 * Creates customer identifier
	 *
	 * @param aCustomerIdValue Value of the identifier
	 * @return customer identifier
	 */
	public static BCcDataId createCustomerId(Long aCustomerIdValue) {
		BCcDataId customerId = new BCcEntityDependentDataId(aCustomerIdValue, BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY);
		return customerId;
	}

	/**
	 * Creates customer person identifier
	 *
	 * @param aCustomerPersonIdValue Value of the identifier
	 * @return customer person identifier
	 */
	public static BCcDataId createCustomerPersonId(Long aCustomerPersonIdValue) {
		BCcDataId customerPersonId = new BCcEntityDependentDataId(
				aCustomerPersonIdValue,
				BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY);
		return customerPersonId;
	}

	/**
	 * Creates customer user identifier
	 *
	 * @param aCustomerUserIdValue Value of the identifier
	 * @return customer user identifier
	 */
	public static BCcDataId createCustomerUserId(Long aCustomerUserIdValue) {
		BCcDataId customerUserId = new BCcEntityDependentDataId(
				aCustomerUserIdValue,
				BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_ROOT_PRIMARY_KEY);
		return customerUserId;
	}

	/**
	 * Creates customer contract identifier
	 *
	 * @param aCustomerContractIdValue Value of the identifier
	 * @return customer contract identifier
	 */
	public static BCcDataId createCustomerContractId(Long aCustomerContractIdValue) {
		BCcDataId customerContractId = new BCcEntityDependentDataId(
				aCustomerContractIdValue,
				BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_ROOT_PRIMARY_KEY);
		return customerContractId;
	}

	/**
	 * Creates customer contract condition identifier
	 *
	 * @param aCustomerContractConditionIdValue Value of the identifier
	 * @return customer contract condition identifier
	 */
	public static BCcDataId createCustomerContractConditionId(Long aCustomerContractConditionIdValue) {
		BCcDataId customerContractId = new BCcEntityDependentDataId(
				aCustomerContractConditionIdValue,
				BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY);
		return customerContractId;
	}
	/**
	 * Creates customer contract period identifier
	 *
	 * @param aCustomerContractPeriodIdValue Value of the identifier
	 * @return customer contract period identifier
	 */
	public static BCcDataId createCustomerContractPeriodId(Long aCustomerContractPeriodIdValue) {
		BCcDataId customerContractPeriodId = new BCcEntityDependentDataId(
				aCustomerContractPeriodIdValue,
				BCcgMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY);
		return customerContractPeriodId;
	}

	/**
	 * Creates customer contract employee certificate id
	 *
	 * @param aCustomerContractEmployeeCertificateIdValue id value
	 * @return id
	 */
	public static BCcDataId createCustomerContractEmployeeCertificateId(Long aCustomerContractEmployeeCertificateIdValue) {
		BCcDataId customerContractEmployeeCertificateId = new BCcEntityDependentDataId(
				aCustomerContractEmployeeCertificateIdValue,
				BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_ROOT_PRIMARY_KEY);
		return customerContractEmployeeCertificateId;
	}

	/**
	 * Creates customer contract type identifier
	 *
	 * @param aCustomerContractTypeIdValue Value of the identifier
	 * @return customer contract type identifier
	 */
	public static BCcDataId createCustomerContractTypeId(Long aCustomerContractTypeIdValue) {
		BCcDataId customerContractTypeId = new BCcEntityDependentDataId(
				aCustomerContractTypeIdValue,
				BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY);
		return customerContractTypeId;
	}

	/**
	 * Creates customer selection identifier
	 *
	 * @param aCustomerSelectionIdValue Value of the identifier
	 * @return customer selection identifier
	 */
	public static BCcDataId createCustomerSelectionId(Long aCustomerSelectionIdValue) {
		BCcDataId customerSelectionId = new BCcEntityDependentDataId(
				aCustomerSelectionIdValue,
				BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY);
		return customerSelectionId;
	}

	/**
	 * Creates customer selection member identifier
	 *
	 * @param aCustomerSelectionMemberIdValue Value of the identifier
	 * @return customer selection member identifier
	 */
	public static BCcDataId createCustomerSelectionMemberId(Long aCustomerSelectionMemberIdValue) {
		BCcDataId customerSelectionMemberId = new BCcEntityDependentDataId(
				aCustomerSelectionMemberIdValue,
				BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_ROOT_PRIMARY_KEY);
		return customerSelectionMemberId;
	}

	/**
	 * Creates contact identifier
	 *
	 * @param aContactIdValue Value of the identifier
	 * @return contact identifier
	 */
	public static BCcDataId createContactId(Long aContactIdValue) {
		BCcDataId contactId = new BCcEntityDependentDataId(aContactIdValue, BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_ROOT_PRIMARY_KEY);
		return contactId;
	}

	/**
	 * Creates task identifier
	 *
	 * @param aTaskIdValue Value of the identifier
	 * @return task identifier
	 */
	public static BCcDataId createTaskId(Long aTaskIdValue) {
		BCcDataId taskId = new BCcEntityDependentDataId(aTaskIdValue, BCcgMetadata.DTA_TASK_ENTITY.TASK_ID_ROOT_PRIMARY_KEY);
		return taskId;
	}

	/**
	 * Creates task category identifier
	 *
	 * @param aTaskCategoryIdValue Value of the identifier
	 * @return task category identifier
	 */
	public static BCcDataId createTaskCategoryId(Long aTaskCategoryIdValue) {
		BCcDataId taskCategoryId = new BCcEntityDependentDataId(
				aTaskCategoryIdValue,
				BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return taskCategoryId;
	}

	/**
	 * Creates car bonus application identifier
	 *
	 * @param aCarBonusApplicationIdValue Value of the identifier
	 * @return car bonus application identifier
	 */
	public static BCcDataId createCarBonusApplicationId(Long aCarBonusApplicationIdValue) {
		BCcDataId carBonusApplicationId = new BCcEntityDependentDataId(
				aCarBonusApplicationIdValue,
				BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY);
		return carBonusApplicationId;
	}

	/**
	 * Creates salutation identifier
	 *
	 * @param aSalutationIdValue Value of the identifier
	 * @return salutation identifier
	 */
	public static BCcDataId createSalutationId(Long aSalutationIdValue) {
		BCcDataId salutationId = new BCcEntityDependentDataId(
				aSalutationIdValue,
				BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_ROOT_PRIMARY_KEY);
		return salutationId;
	}

	/**
	 * Creates sales area identifier
	 *
	 * @param aSalesAreaIdValue Value of the identifier
	 * @return sales area identifier
	 */
	public static BCcDataId createSalesAreaId(Long aSalesAreaIdValue) {
		BCcDataId salesAreaId = new BCcEntityDependentDataId(
				aSalesAreaIdValue,
				BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY);
		return salesAreaId;
	}

	/**
	 * Creates system message identifier
	 *
	 * @param aSystemMessageIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createSystemMessageId(Long aSystemMessageIdValue) {
		BCcDataId systemMessageId = new BCcEntityDependentDataId(
				aSystemMessageIdValue,
				BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY);
		return systemMessageId;
	}

	/**
	 * Creates customer interest identifier
	 *
	 * @param aCustomerInterestIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createCustomerInterestId(Long aCustomerInterestIdValue) {
		BCcDataId customerInterestId = new BCcEntityDependentDataId(
				aCustomerInterestIdValue,
				BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY);
		return customerInterestId;
	}

	/**
	 * Creates customer interest group identifier
	 *
	 * @param aCustomerInterestGroupIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createCustomerInterestGroupId(Long aCustomerInterestGroupIdValue) {
		BCcDataId customerInterestGroupId = new BCcEntityDependentDataId(
				aCustomerInterestGroupIdValue,
				BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_ID_ROOT_PRIMARY_KEY);
		return customerInterestGroupId;
	}

	/**
	 * Creates car model identifier
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car model identifier
	 */
	public static BCcDataId createCarModelId(Long aCarModelIdValue) {
		BCcDataId carModelId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return carModelId;
	}

	/**
	 * Creates external car line id
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car line identifier
	 */
	public static BCcDataId createExternalCarLineId(Long aCarModelIdValue) {
		BCcDataId carLineId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY);
		return carLineId;
	}

	/**
	 * Creates car model set identifier
	 *
	 * @param aCarModelSetIdValue Value of the identifier
	 * @return car model set identifier
	 */
	public static BCcDataId createCarModelSetId(Long aCarModelSetIdValue) {
		BCcDataId carModelSetId = new BCcEntityDependentDataId(
				aCarModelSetIdValue,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY);
		return carModelSetId;
	}

}
