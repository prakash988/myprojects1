package com.bcpraha.prj.psafs.bl.core.protocol.validator.discount;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolRequestBusinessRule;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestDiscountAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Discount Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:12
 */
public class BCcProtocolRequestDiscountAuthorizationBusinessRule
		extends BCcAbstractProtocolDiscountAuthorizationBusinessRule<BCcProtocolRequestEO> implements BCiProtocolRequestBusinessRule {

	private final BCiDaoManager daoManager;
	private final BCiProtocolCoreService protocolCoreService;

	/**
	 * Constructs {@link BCcAbstractProtocolDiscountAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 * @param aDaoManager dao manager
	 * @param aProtocolCoreService protocol core service
	 */
	public BCcProtocolRequestDiscountAuthorizationBusinessRule(
			BCiDaoManager aDaoManager,
			BCiProtocolCoreService aProtocolCoreService,
			BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {
		super(aProtocolAuthorizationHelper);
		daoManager = aDaoManager;
		protocolCoreService = aProtocolCoreService;
	}

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getProtocol();
	}

	@Override
	protected Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedDiscountMap(BCcProtocolRequestEO aProtocolRequestEO) {
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<BCiCarModelEO, BigDecimal> carModelRequestedDiscountMap = aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> BCnProtocolRequestCarModelState.ACCEPTED.equals(e.getState())
						&& !BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(e.getTransformType())
						&& e.getRequestedDiscount() != null)
				.collect(Collectors.toMap(
						e -> {
							BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(e.getProtocolRequestCarModelId());
							BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
							return carModelEO;
						},
						BCcProtocolRequestCarModelEO::getRequestedDiscount,
						BinaryOperator.maxBy(Comparator.naturalOrder())));

		return carModelRequestedDiscountMap;
	}
}
