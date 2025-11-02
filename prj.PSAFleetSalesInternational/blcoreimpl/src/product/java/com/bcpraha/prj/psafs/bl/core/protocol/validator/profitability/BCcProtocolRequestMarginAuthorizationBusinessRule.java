package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolRequestBusinessRule;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestMarginAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Margin Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:29
 */
public class BCcProtocolRequestMarginAuthorizationBusinessRule
		extends BCcAbstractProtocolMarginAuthorizationBusinessRule<BCcProtocolRequestEO> implements BCiProtocolRequestBusinessRule {

	private final BCiDaoManager daoManager;
	private final BCiProtocolCoreService protocolCoreService;

	/**
	 * Constructs {@link BCcProtocolRequestMarginAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 * @param aDaoManager dao manager
	 * @param aProtocolCoreService protocol core service
	 */
	public BCcProtocolRequestMarginAuthorizationBusinessRule(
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
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedMarginMap(BCcProtocolRequestEO aProtocolRequestEO) {

		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<BCiCarModelEO, BigDecimal> carModelRequestedMarginMap = aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(aProtocolRequestCarModelEO -> aProtocolRequestCarModelEO.getProfitabilityStudyCarModel() != null
						&& aProtocolRequestCarModelEO.getProfitabilityStudyCarModel().getEstimatedRbcvPerCarPercentage() != null)
				.collect(Collectors.toMap(
						aProtocolRequestCarModelEO -> {
							BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelEO.getProtocolRequestCarModelId());
							BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
							return carModelEO;
						},
						(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) -> aProtocolRequestCarModelEO.getProfitabilityStudyCarModel().getEstimatedRbcvPerCarPercentage(),
						BinaryOperator.minBy(Comparator.naturalOrder())));

		return carModelRequestedMarginMap;
	}
}
