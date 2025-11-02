package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.HashMap;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSaleEvaluator;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSaleEvaluatorResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;

/**
 * <p>
 * Title: {@link BCcBonusSaleEvaluatorResolver}
 * </p>
 * <p>
 * Description: Bonus sale evaluator resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2022 16:01
 */
@Component
@Scope(value = "prototype")
public class BCcBonusSaleEvaluatorResolver implements BCiBonusSaleEvaluatorResolver {

	@Autowired
	private BCiDaoManager daoManager;

	private final Map<BCcDataId, BCiBonusSaleEvaluator> cache = new HashMap<>();

	@Override
	public BCiBonusSaleEvaluator getBonusSaleEvaluator(BCcDataId aBonusId) {
		BCiBonusSaleEvaluator bonusEvaluationProvider = cache.get(aBonusId);
		if (bonusEvaluationProvider != null) {
			return bonusEvaluationProvider;
		}

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		bonusEvaluationProvider = new BCcBonusSaleEvaluator(daoManager, bonusEO);
		cache.put(aBonusId, bonusEvaluationProvider);

		return bonusEvaluationProvider;
	}
}
