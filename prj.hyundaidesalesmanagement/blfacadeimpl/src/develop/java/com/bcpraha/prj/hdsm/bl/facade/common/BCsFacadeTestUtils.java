package com.bcpraha.prj.hdsm.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgMetadata;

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
	public static Long createUserId(Long aUserIdValue) {
//		Long userId = new BCcEntityDependentDataId(aUserIdValue, BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY);

		return aUserIdValue;
	}

	/**
	 * Creates haendler identifier
	 *
	 * @param aDealerIdValue Value of the identifier
	 * @return haendler identifier
	 */
	public static Long createDealerId(Long aDealerIdValue) {
//		Long dealerId = new BCcEntityDependentDataId(aDealerIdValue, BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY);
		return aDealerIdValue;
	}

	/**
	 * Creates haendler person identifier
	 *
	 * @param aDealerPersonIdValue Value of the identifier
	 * @return haendler person identifier
	 */
//	public static BCcDataId createDealerPersonId(Long aDealerPersonIdValue) {
//		BCcDataId dealerPersonId = new BCcEntityDependentDataId(
//				aDealerPersonIdValue,
//				BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_ROOT_PRIMARY_KEY);
//		return dealerPersonId;
//	}
//
//	/**
//	 * Creates salutation identifier
//	 *
//	 * @param aSalutationIdValue Value of the identifier
//	 * @return salutation identifier
//	 */
//	public static BCcDataId createSalutationId(Long aSalutationIdValue) {
//		BCcDataId salutationId = new BCcEntityDependentDataId(
//				aSalutationIdValue,
//				BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_ROOT_PRIMARY_KEY);
//		return salutationId;
//	}
//
//	/**
//	 * Creates sales area identifier
//	 *
//	 * @param aSalesAreaIdValue Value of the identifier
//	 * @return sales area identifier
//	 */
//	public static BCcDataId createSalesAreaId(Long aSalesAreaIdValue) {
//		BCcDataId salesAreaId = new BCcEntityDependentDataId(
//				aSalesAreaIdValue,
//				BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY);
//		return salesAreaId;
//	}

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

}
